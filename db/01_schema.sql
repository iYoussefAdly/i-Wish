-- i-Wish database schema. Target: MySQL 8.0.16+ (CHECK constraints are enforced from that version).
-- Run:  mysql -u root -p < db/01_schema.sql
CREATE DATABASE IF NOT EXISTS iwish CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE iwish;

CREATE TABLE avatar (
  avatar_id BIGINT       NOT NULL AUTO_INCREMENT,
  name      VARCHAR(50)  NOT NULL,
  image     VARCHAR(500) NOT NULL,
  PRIMARY KEY (avatar_id),
  UNIQUE KEY uq_avatar_name (name)
) ENGINE=InnoDB;

CREATE TABLE user_app (
  user_id      BIGINT       NOT NULL AUTO_INCREMENT,
  email        VARCHAR(190) NOT NULL,                   -- also the sign-in name
  password     CHAR(60)     NOT NULL,                   -- BCrypt hash, never the password itself
  display_name VARCHAR(80)  NOT NULL,
  created_at   DATETIME(3)  NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  birthdate    DATE         NULL,
  is_active    BOOLEAN      NOT NULL DEFAULT TRUE,
  avatar_id    BIGINT       NOT NULL,
  PRIMARY KEY (user_id),
  UNIQUE KEY uq_user_email (email),
  CONSTRAINT fk_user_avatar FOREIGN KEY (avatar_id) REFERENCES avatar (avatar_id)
) ENGINE=InnoDB;

-- One row per PAIR of users, smaller id first, so a pair can never have two requests or two friendships.
CREATE TABLE friendship (
  user_low_id  BIGINT      NOT NULL,
  user_high_id BIGINT      NOT NULL,
  requester_id BIGINT      NOT NULL,
  status       ENUM('PENDING','ACCEPTED') NOT NULL DEFAULT 'PENDING',
  created_at   DATETIME(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  accepted_at  DATETIME(3) NULL,
  PRIMARY KEY (user_low_id, user_high_id),
  KEY ix_friendship_high (user_high_id, status),
  CONSTRAINT fk_friendship_low  FOREIGN KEY (user_low_id)  REFERENCES user_app (user_id),
  CONSTRAINT fk_friendship_high FOREIGN KEY (user_high_id) REFERENCES user_app (user_id),
  CONSTRAINT fk_friendship_req  FOREIGN KEY (requester_id) REFERENCES user_app (user_id),
  CONSTRAINT ck_friendship_order CHECK (user_low_id < user_high_id),
  CONSTRAINT ck_friendship_req   CHECK (requester_id IN (user_low_id, user_high_id))
) ENGINE=InnoDB;

CREATE TABLE catalog_item (
  item_id     BIGINT        NOT NULL AUTO_INCREMENT,
  name        VARCHAR(150)  NOT NULL,
  description VARCHAR(1000) NULL,
  category    VARCHAR(60)   NULL,
  price       DECIMAL(10,2) NOT NULL,
  image       VARCHAR(500)  NULL,                       -- address of the picture, not the picture itself
  PRIMARY KEY (item_id),
  KEY ix_catalog_name (name),
  CONSTRAINT ck_catalog_price CHECK (price > 0)
) ENGINE=InnoDB;

-- One list per user. Deleting a list clears is_active; creating one again reuses the row,
-- so gifts already completed keep their parent.
CREATE TABLE wish_list (
  wish_list_id BIGINT      NOT NULL AUTO_INCREMENT,
  owner_id     BIGINT      NOT NULL,
  title        VARCHAR(80) NOT NULL,
  is_active    BOOLEAN     NOT NULL DEFAULT TRUE,
  created_at   DATETIME(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  PRIMARY KEY (wish_list_id),
  UNIQUE KEY uq_wish_list_owner (owner_id),
  CONSTRAINT fk_wish_list_owner FOREIGN KEY (owner_id) REFERENCES user_app (user_id)
) ENGINE=InnoDB;

CREATE TABLE wish_item (
  wish_item_id BIGINT        NOT NULL AUTO_INCREMENT,
  wish_list_id BIGINT        NOT NULL,
  item_id      BIGINT        NOT NULL,
  target_price DECIMAL(10,2) NOT NULL,                  -- catalog price copied when the wish was added
  status       ENUM('ACTIVE','COMPLETED','CANCELLED') NOT NULL DEFAULT 'ACTIVE',
  added_at     DATETIME(3)   NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  completed_at DATETIME(3)   NULL,
  PRIMARY KEY (wish_item_id),
  KEY ix_wish_item_list (wish_list_id, status),
  CONSTRAINT fk_wish_item_list    FOREIGN KEY (wish_list_id) REFERENCES wish_list (wish_list_id),
  CONSTRAINT fk_wish_item_catalog FOREIGN KEY (item_id)      REFERENCES catalog_item (item_id),
  CONSTRAINT ck_wish_item_price   CHECK (target_price > 0)
) ENGINE=InnoDB;

CREATE TABLE contribution (
  contribution_id BIGINT        NOT NULL AUTO_INCREMENT,
  wish_item_id    BIGINT        NOT NULL,
  contributor_id  BIGINT        NOT NULL,
  amount          DECIMAL(10,2) NOT NULL,
  status          ENUM('ACTIVE','REFUNDED') NOT NULL DEFAULT 'ACTIVE',
  request_key     CHAR(36)      NOT NULL,               -- UUID made by the client; a resend cannot pay twice
  created_at      DATETIME(3)   NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  PRIMARY KEY (contribution_id),
  UNIQUE KEY uq_contribution_request (contributor_id, request_key),
  KEY ix_contribution_item (wish_item_id, status),
  CONSTRAINT fk_contribution_item FOREIGN KEY (wish_item_id)   REFERENCES wish_item (wish_item_id),
  CONSTRAINT fk_contribution_user FOREIGN KEY (contributor_id) REFERENCES user_app (user_id),
  CONSTRAINT ck_contribution_amount CHECK (amount > 0)
) ENGINE=InnoDB;

-- DIRECT: the pair is set, smaller id first. GIFT: the wish item is set. Never both.
CREATE TABLE conversation (
  conversation_id BIGINT      NOT NULL AUTO_INCREMENT,
  type            ENUM('DIRECT','GIFT') NOT NULL,
  user_low_id     BIGINT      NULL,
  user_high_id    BIGINT      NULL,
  wish_item_id    BIGINT      NULL,
  created_at      DATETIME(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  PRIMARY KEY (conversation_id),
  UNIQUE KEY uq_conversation_pair (user_low_id, user_high_id),
  UNIQUE KEY uq_conversation_item (wish_item_id),
  CONSTRAINT fk_conversation_low  FOREIGN KEY (user_low_id)  REFERENCES user_app (user_id),
  CONSTRAINT fk_conversation_high FOREIGN KEY (user_high_id) REFERENCES user_app (user_id),
  CONSTRAINT fk_conversation_item FOREIGN KEY (wish_item_id) REFERENCES wish_item (wish_item_id),
  CONSTRAINT ck_conversation_shape CHECK (
    (type = 'DIRECT' AND wish_item_id IS NULL AND user_low_id IS NOT NULL
                     AND user_high_id IS NOT NULL AND user_low_id < user_high_id)
    OR (type = 'GIFT' AND wish_item_id IS NOT NULL AND user_low_id IS NULL AND user_high_id IS NULL))
) ENGINE=InnoDB;

CREATE TABLE conversation_member (
  conversation_id      BIGINT      NOT NULL,
  user_id              BIGINT      NOT NULL,
  joined_at            DATETIME(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  last_read_message_id BIGINT      NOT NULL DEFAULT 0,  -- unread count = messages with a larger id
  PRIMARY KEY (conversation_id, user_id),
  KEY ix_member_user (user_id),
  CONSTRAINT fk_member_conversation FOREIGN KEY (conversation_id) REFERENCES conversation (conversation_id),
  CONSTRAINT fk_member_user         FOREIGN KEY (user_id)         REFERENCES user_app (user_id)
) ENGINE=InnoDB;

CREATE TABLE message (
  message_id      BIGINT        NOT NULL AUTO_INCREMENT,
  conversation_id BIGINT        NOT NULL,
  sender_id       BIGINT        NOT NULL,
  body            VARCHAR(2000) NOT NULL,
  sent_at         DATETIME(3)   NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  PRIMARY KEY (message_id),
  KEY ix_message_conversation (conversation_id, message_id),
  CONSTRAINT fk_message_conversation FOREIGN KEY (conversation_id) REFERENCES conversation (conversation_id),
  CONSTRAINT fk_message_sender       FOREIGN KEY (sender_id)       REFERENCES user_app (user_id)
) ENGINE=InnoDB;

CREATE TABLE notification (
  notification_id BIGINT       NOT NULL AUTO_INCREMENT,
  recipient_id    BIGINT       NOT NULL,
  type            VARCHAR(30)  NOT NULL,                -- Java enum NotificationType
  actor_id        BIGINT       NULL,                    -- who caused it, when one person did
  wish_item_id    BIGINT       NULL,
  body            VARCHAR(500) NOT NULL,
  is_read         BOOLEAN      NOT NULL DEFAULT FALSE,
  created_at      DATETIME(3)  NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  PRIMARY KEY (notification_id),
  KEY ix_notification_recipient (recipient_id, is_read, notification_id),
  CONSTRAINT fk_notification_recipient FOREIGN KEY (recipient_id) REFERENCES user_app (user_id),
  CONSTRAINT fk_notification_actor     FOREIGN KEY (actor_id)     REFERENCES user_app (user_id),
  CONSTRAINT fk_notification_item      FOREIGN KEY (wish_item_id) REFERENCES wish_item (wish_item_id)
) ENGINE=InnoDB;

-- Read by the FRIEND's view of a list only. The owner's query must never use it: it reveals the surprise.
CREATE VIEW wish_item_progress AS
SELECT wi.wish_item_id, wi.target_price,
       COALESCE(SUM(c.amount), 0)                   AS raised,
       wi.target_price - COALESCE(SUM(c.amount), 0) AS remaining
FROM wish_item wi
LEFT JOIN contribution c ON c.wish_item_id = wi.wish_item_id AND c.status = 'ACTIVE'
GROUP BY wi.wish_item_id, wi.target_price;
