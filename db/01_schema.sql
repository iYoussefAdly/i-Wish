CREATE DATABASE IF NOT EXISTS iwish CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE iwish;
SET FOREIGN_KEY_CHECKS = 0;

CREATE TABLE IF NOT EXISTS `avatar` (
  `avatar_id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(60) NOT NULL,
  `image` varchar(500) NOT NULL,
  PRIMARY KEY (`avatar_id`),
  UNIQUE KEY `uq_avatar_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE IF NOT EXISTS `catalog_item` (
  `item_id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(150) NOT NULL,
  `description` varchar(1000) DEFAULT NULL,
  `category` varchar(60) DEFAULT NULL,
  `price` decimal(10,2) NOT NULL,
  `image` varchar(500) DEFAULT NULL,
  `is_hidden` tinyint(1) NOT NULL DEFAULT '0',
  PRIMARY KEY (`item_id`),
  KEY `ix_catalog_name` (`name`),
  CONSTRAINT `ck_catalog_price` CHECK ((`price` > 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE IF NOT EXISTS `catalog_picture` (
  `item_id` bigint NOT NULL,
  `data` mediumblob NOT NULL,
  PRIMARY KEY (`item_id`),
  CONSTRAINT `fk_catalog_picture_item` FOREIGN KEY (`item_id`) REFERENCES `catalog_item` (`item_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE IF NOT EXISTS `contribution` (
  `contribution_id` bigint NOT NULL AUTO_INCREMENT,
  `wish_item_id` bigint NOT NULL,
  `contributor_id` bigint NOT NULL,
  `amount` decimal(10,2) NOT NULL,
  `status` enum('ACTIVE','REFUNDED') NOT NULL DEFAULT 'ACTIVE',
  `request_key` char(36) NOT NULL,
  `created_at` datetime(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  PRIMARY KEY (`contribution_id`),
  UNIQUE KEY `uq_contribution_request` (`contributor_id`,`request_key`),
  KEY `ix_contribution_item` (`wish_item_id`,`status`),
  CONSTRAINT `fk_contribution_item` FOREIGN KEY (`wish_item_id`) REFERENCES `wish_item` (`wish_item_id`),
  CONSTRAINT `fk_contribution_user` FOREIGN KEY (`contributor_id`) REFERENCES `user_app` (`user_id`),
  CONSTRAINT `ck_contribution_amount` CHECK ((`amount` > 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE IF NOT EXISTS `conversation` (
  `conversation_id` bigint NOT NULL AUTO_INCREMENT,
  `type` enum('DIRECT','GIFT') NOT NULL,
  `user_low_id` bigint DEFAULT NULL,
  `user_high_id` bigint DEFAULT NULL,
  `wish_item_id` bigint DEFAULT NULL,
  `created_at` datetime(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  PRIMARY KEY (`conversation_id`),
  UNIQUE KEY `uq_conversation_pair` (`user_low_id`,`user_high_id`),
  UNIQUE KEY `uq_conversation_item` (`wish_item_id`),
  KEY `fk_conversation_high` (`user_high_id`),
  CONSTRAINT `fk_conversation_high` FOREIGN KEY (`user_high_id`) REFERENCES `user_app` (`user_id`),
  CONSTRAINT `fk_conversation_item` FOREIGN KEY (`wish_item_id`) REFERENCES `wish_item` (`wish_item_id`),
  CONSTRAINT `fk_conversation_low` FOREIGN KEY (`user_low_id`) REFERENCES `user_app` (`user_id`),
  CONSTRAINT `ck_conversation_shape` CHECK ((((`type` = _utf8mb4'DIRECT') and (`wish_item_id` is null) and (`user_low_id` is not null) and (`user_high_id` is not null) and (`user_low_id` < `user_high_id`)) or ((`type` = _utf8mb4'GIFT') and (`wish_item_id` is not null) and (`user_low_id` is null) and (`user_high_id` is null))))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE IF NOT EXISTS `conversation_member` (
  `conversation_id` bigint NOT NULL,
  `user_id` bigint NOT NULL,
  `joined_at` datetime(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  `last_read_message_id` bigint NOT NULL DEFAULT '0',
  PRIMARY KEY (`conversation_id`,`user_id`),
  KEY `ix_member_user` (`user_id`),
  CONSTRAINT `fk_member_conversation` FOREIGN KEY (`conversation_id`) REFERENCES `conversation` (`conversation_id`),
  CONSTRAINT `fk_member_user` FOREIGN KEY (`user_id`) REFERENCES `user_app` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE IF NOT EXISTS `friendship` (
  `user_low_id` bigint NOT NULL,
  `user_high_id` bigint NOT NULL,
  `requester_id` bigint NOT NULL,
  `status` enum('PENDING','ACCEPTED') NOT NULL DEFAULT 'PENDING',
  `created_at` datetime(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  `accepted_at` datetime(3) DEFAULT NULL,
  PRIMARY KEY (`user_low_id`,`user_high_id`),
  KEY `ix_friendship_high` (`user_high_id`,`status`),
  KEY `fk_friendship_req` (`requester_id`),
  CONSTRAINT `fk_friendship_high` FOREIGN KEY (`user_high_id`) REFERENCES `user_app` (`user_id`),
  CONSTRAINT `fk_friendship_low` FOREIGN KEY (`user_low_id`) REFERENCES `user_app` (`user_id`),
  CONSTRAINT `fk_friendship_req` FOREIGN KEY (`requester_id`) REFERENCES `user_app` (`user_id`),
  CONSTRAINT `ck_friendship_order` CHECK ((`user_low_id` < `user_high_id`)),
  CONSTRAINT `ck_friendship_req` CHECK ((`requester_id` in (`user_low_id`,`user_high_id`)))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE IF NOT EXISTS `message` (
  `message_id` bigint NOT NULL AUTO_INCREMENT,
  `conversation_id` bigint NOT NULL,
  `sender_id` bigint NOT NULL,
  `body` varchar(2000) NOT NULL,
  `sent_at` datetime(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  PRIMARY KEY (`message_id`),
  KEY `ix_message_conversation` (`conversation_id`,`message_id`),
  KEY `fk_message_sender` (`sender_id`),
  CONSTRAINT `fk_message_conversation` FOREIGN KEY (`conversation_id`) REFERENCES `conversation` (`conversation_id`),
  CONSTRAINT `fk_message_sender` FOREIGN KEY (`sender_id`) REFERENCES `user_app` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE IF NOT EXISTS `notification` (
  `notification_id` bigint NOT NULL AUTO_INCREMENT,
  `recipient_id` bigint NOT NULL,
  `type` varchar(30) NOT NULL,
  `actor_id` bigint DEFAULT NULL,
  `wish_item_id` bigint DEFAULT NULL,
  `body` varchar(500) NOT NULL,
  `is_read` tinyint(1) NOT NULL DEFAULT '0',
  `created_at` datetime(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  PRIMARY KEY (`notification_id`),
  KEY `ix_notification_recipient` (`recipient_id`,`is_read`,`notification_id`),
  KEY `fk_notification_actor` (`actor_id`),
  KEY `fk_notification_item` (`wish_item_id`),
  CONSTRAINT `fk_notification_actor` FOREIGN KEY (`actor_id`) REFERENCES `user_app` (`user_id`),
  CONSTRAINT `fk_notification_item` FOREIGN KEY (`wish_item_id`) REFERENCES `wish_item` (`wish_item_id`),
  CONSTRAINT `fk_notification_recipient` FOREIGN KEY (`recipient_id`) REFERENCES `user_app` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE IF NOT EXISTS `user_app` (
  `user_id` bigint NOT NULL AUTO_INCREMENT,
  `email` varchar(190) NOT NULL,
  `password` char(60) NOT NULL,
  `display_name` varchar(80) NOT NULL,
  `created_at` datetime(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  `birthdate` date DEFAULT NULL,
  `is_active` tinyint(1) NOT NULL DEFAULT '1',
  `avatar_id` bigint NOT NULL DEFAULT '1',
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `uq_user_email` (`email`),
  KEY `fk_user_avatar` (`avatar_id`),
  CONSTRAINT `fk_user_avatar` FOREIGN KEY (`avatar_id`) REFERENCES `avatar` (`avatar_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE IF NOT EXISTS `wish_item` (
  `wish_item_id` bigint NOT NULL AUTO_INCREMENT,
  `wish_list_id` bigint NOT NULL,
  `item_id` bigint NOT NULL,
  `target_price` decimal(10,2) NOT NULL,
  `status` enum('ACTIVE','COMPLETED','CANCELLED') NOT NULL DEFAULT 'ACTIVE',
  `added_at` datetime(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  `completed_at` datetime(3) DEFAULT NULL,
  PRIMARY KEY (`wish_item_id`),
  KEY `ix_wish_item_list` (`wish_list_id`,`status`),
  KEY `fk_wish_item_catalog` (`item_id`),
  CONSTRAINT `fk_wish_item_catalog` FOREIGN KEY (`item_id`) REFERENCES `catalog_item` (`item_id`),
  CONSTRAINT `fk_wish_item_list` FOREIGN KEY (`wish_list_id`) REFERENCES `wish_list` (`wish_list_id`),
  CONSTRAINT `ck_wish_item_price` CHECK ((`target_price` > 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
CREATE TABLE IF NOT EXISTS `wish_list` (
  `wish_list_id` bigint NOT NULL AUTO_INCREMENT,
  `owner_id` bigint NOT NULL,
  `title` varchar(80) NOT NULL,
  `is_active` tinyint(1) NOT NULL DEFAULT '1',
  `created_at` datetime(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
  PRIMARY KEY (`wish_list_id`),
  UNIQUE KEY `uq_wish_list_owner` (`owner_id`),
  CONSTRAINT `fk_wish_list_owner` FOREIGN KEY (`owner_id`) REFERENCES `user_app` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

SET FOREIGN_KEY_CHECKS = 1;

CREATE OR REPLACE SQL SECURITY INVOKER VIEW wish_item_progress AS
SELECT wi.wish_item_id,
       wi.target_price,
       COALESCE(SUM(c.amount), 0) AS raised,
       wi.target_price - COALESCE(SUM(c.amount), 0) AS remaining
FROM wish_item wi
LEFT JOIN contribution c
       ON c.wish_item_id = wi.wish_item_id AND c.status = 'ACTIVE'
GROUP BY wi.wish_item_id, wi.target_price;
