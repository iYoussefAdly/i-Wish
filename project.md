This file is a merged representation of a subset of the codebase, containing files not matching ignore patterns, combined into a single document by Repomix.

# File Summary

## Purpose
This file contains a packed representation of a subset of the repository's contents that is considered the most important context.
It is designed to be easily consumable by AI systems for analysis, code review,
or other automated processes.

## File Format
The content is organized as follows:
1. This summary section
2. Repository information
3. Directory structure
4. Repository files (if enabled)
5. Multiple file entries, each consisting of:
  a. A header with the file path (## File: path/to/file)
  b. The full contents of the file in a code block

## Usage Guidelines
- This file should be treated as read-only. Any changes should be made to the
  original repository files, not this packed version.
- When processing this file, use the file path to distinguish
  between different files in the repository.
- Be aware that this file may contain sensitive information. Handle it with
  the same level of security as you would the original repository.

## Notes
- Some files may have been excluded based on .gitignore rules and Repomix's configuration
- Binary files are not included in this packed representation. Please refer to the Repository Structure section for a complete list of file paths, including binary files
- Files matching these patterns are excluded: **/.env*, **/*.pem, **/*.key
- Files matching patterns in .gitignore are excluded
- Files matching default ignore patterns are excluded
- Files are sorted by Git change count (files with more changes are at the bottom)

# Directory Structure
````
Common/
  src/
    main/
      java/
        com/
          mycompany/
            common/
              model/
                Avatar.java
                CatalogItemDto.java
                Contribution.java
                ContributionStatus.java
                Friendship.java
                FriendshipStatus.java
                Notification.java
                NotificationType.java
                User.java
                WishItemDto.java
                WishItemStatus.java
                WishListDto.java
              ui/
                ConfirmDialog.java
        confirm/
          confirm.java
        ui/
          ConfirmDialog.java
      resources/
        com/
          mycompany/
            common/
              ui/
                confirm.css
  pom.xml
db/
  01_schema.sql
  02_seed_catalog.sql
IWishClient/
  src/
    main/
      java/
        com/
          mycompany/
            iwishclient/
              account/
                AccountController.java
                AccountService.java
              audio/
                Sound.java
              auth/
                AuthService.java
                CreateAccountController.java
                Session.java
                SignInController.java
                WelcomePanelController.java
              celebration/
                CelebrationService.java
                CelebrationVideoController.java
              chat/
                ChatController.java
                ChatService.java
                ChatTabsController.java
                GiftChatController.java
                GiftChatService.java
              contribution/
                ContributionResponse.java
                ContributionService.java
              feature/
                catalog/
                  CatalogClientService.java
                  CatalogController.java
                  WishCards.java
                wishlist/
                  MyWishListController.java
                  WishListService.java
              friend/
                FindFriendsController.java
                FriendEvents.java
                FriendService.java
                FriendWishListController.java
              layout/
                ConnectionBannerController.java
                MainController.java
                SidebarController.java
              navigation/
                SceneManager.java
              network/
                ServerConnection.java
              notification/
                NotificationsController.java
                NotificationService.java
              App.java
              Launcher.java
        module-info.java
      resources/
        com/
          mycompany/
            iwishclient/
              audio/
                chip-in.m4a
                wishlist-open.m4a
              css/
                style.css
              fonts/
                BalooBhaijaan2-Bold.ttf
                BalooBhaijaan2-ExtraBold.ttf
                BalooBhaijaan2-SemiBold.ttf
                Rubik-Medium.ttf
                Rubik-Regular.ttf
              fxml/
                auth/
                  create-account.fxml
                  sign-in.fxml
                  welcome-panel.fxml
                components/
                  .gitkeep
                features/
                  account/
                    account.fxml
                  catalog/
                    catalog.fxml
                  celebration/
                    celebration-video.fxml
                  chat/
                    chat-tabs.fxml
                    chat.fxml
                    gift-chat.fxml
                  friends/
                    friend-wishlist.fxml
                    friends.fxml
                  notification/
                    notifications.fxml
                  wishlist/
                    my-wish-list.fxml
                  .gitkeep
                layout/
                  connection-banner.fxml
                  main.fxml
                  sidebar.fxml
              images/
                avatars/
                  .gitkeep
                  avatar-cat.png
                  avatar-cat.svg
                  avatar-fox.png
                  avatar-fox.svg
                  avatar-gift.png
                  avatar-gift.svg
                  avatar-lion.png
                  avatar-lion.svg
                  avatar-owl.png
                  avatar-owl.svg
                  avatar-panda.png
                  avatar-panda.svg
                  avatar-penguin.png
                  avatar-penguin.svg
                  avatar-rabbit.png
                  avatar-rabbit.svg
                gifts/
                  backpack.png
                  book.png
                  camera.png
                  coffee.png
                  dice.png
                  headphones.png
                  keyboard.png
                  lamp.png
                  palette.png
                  watch.png
                bow.png
                bow.svg
                icon-bell.png
                icon-bell.svg
                icon-check.png
                icon-check.svg
                icon-heart.png
                icon-heart.svg
                icon-logout.png
                icon-logout.svg
                icon-pencil.png
                icon-pencil.svg
                icon-play.png
                icon-play.svg
                icon-retry.png
                icon-retry.svg
                icon-send.png
                icon-user-plus.png
                icon-user-plus.svg
                wrapped-gift.png
              videos/
                .gitkeep
                celebration_backup.mp4
                celebration.mp3
                celebration.mp4
  pom.xml
IWishServer/
  src/
    main/
      java/
        com/
          mycompany/
            iwishserver/
              auth/
                AuthActions.java
                AuthHandler.java
                AuthService.java
              catalog/
                CatalogActions.java
                CatalogHandler.java
                CatalogPictureService.java
                CatalogService.java
              chat/
                ChatActions.java
                ChatHandler.java
                ChatService.java
                GiftChatHandler.java
                GiftChatService.java
              contribution/
                CancelResult.java
                ContributionActions.java
                ContributionCheck.java
                ContributionHandler.java
                ContributionResult.java
                ContributionService.java
              db/
                Database.java
                DatabaseConfig.java
                DbConnectivityCheck.java
              friend/
                FriendActions.java
                FriendHandler.java
                FriendService.java
                FriendTest.java
              notification/
                NotificationActions.java
                NotificationHandler.java
                NotificationService.java
                NotificationTest.java
              profile/
                ProfileActions.java
                ProfileHandler.java
                ProfileService.java
              wishlist/
                WishListActions.java
                WishListHandler.java
                WishListService.java
              App.java
              ClientHandler.java
              Icons.java
              Launcher.java
              Notifier.java
              OnlineClients.java
              RequestHandler.java
              ServerController.java
              TcpServer.java
        module-info.java
      resources/
        com/
          mycompany/
            iwishserver/
              css/
                style.css
              fonts/
                BalooBhaijaan2-Bold.ttf
                BalooBhaijaan2-ExtraBold.ttf
                BalooBhaijaan2-SemiBold.ttf
                Rubik-Medium.ttf
                Rubik-Regular.ttf
              fxml/
                server.fxml
              images/
                avatars/
                  avatar-cat.svg
                  avatar-fox.svg
                  avatar-gift.svg
                  avatar-lion.svg
                  avatar-owl.svg
                  avatar-panda.svg
                  avatar-penguin.svg
                  avatar-rabbit.svg
                avatar-gift.png
                bow.png
                icon-retry.png
              db.properties.example
  pom.xml
.gitignore
pom.xml
README.md
````

# Files

## File: Common/src/main/java/com/mycompany/common/model/Avatar.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.common.model;

/**
 *
 * @author ranamustafa
 */
public record Avatar (long  id, String name, String image) {
}
````

## File: Common/src/main/java/com/mycompany/common/model/CatalogItemDto.java
````java
package com.mycompany.common.model;

import java.math.BigDecimal;

 public record CatalogItemDto(
        long itemId,           
        String name,           
        String description,    
        String category,       
        BigDecimal price,     
        String image           
) {}
````

## File: Common/src/main/java/com/mycompany/common/model/Contribution.java
````java
package com.mycompany.common.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;



public record Contribution(
        long contributionId,
        long wishItemId,
        long contributorId,
        BigDecimal amount,
        ContributionStatus status,
        UUID requestKey,
        LocalDateTime createdAt
) {


    public boolean isRefunded() {
        return status == ContributionStatus.REFUNDED;
    }


    public Contribution withStatus(ContributionStatus newStatus) {
        return new Contribution(contributionId, wishItemId, contributorId, amount,
                newStatus, requestKey, createdAt);
    }
}
````

## File: Common/src/main/java/com/mycompany/common/model/ContributionStatus.java
````java
package com.mycompany.common.model;


public enum ContributionStatus {
    ACTIVE,
    REFUNDED
}
````

## File: Common/src/main/java/com/mycompany/common/model/Friendship.java
````java
package com.mycompany.common.model;

import com.mycompany.common.model.FriendshipStatus;
import com.mycompany.common.model.User;
import java.time.Instant;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author ranamustafa
 */
public record Friendship(User friend, long requesterId, FriendshipStatus Status, Instant createdAt, Instant acceptedAt) {

}
````

## File: Common/src/main/java/com/mycompany/common/model/FriendshipStatus.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.common.model;

/**
 *
 * @author ranamustafa
 */
public enum FriendshipStatus {
    PENDING , ACCEPTED
}
````

## File: Common/src/main/java/com/mycompany/common/model/Notification.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.common.model;

import java.time.Instant;
import java.util.List;

/**
 *
 * @author ranamustafa
 */
public record Notification (long id, NotificationType type, String body, Long wishItemId, String itemName,
                            List<User> friends, boolean read, Instant createdAt) {
    
    public Notification asRead() {
        return new Notification(id, type, body, wishItemId, itemName, friends, true, createdAt);
    }
}
````

## File: Common/src/main/java/com/mycompany/common/model/NotificationType.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.common.model;

/**
 *
 * @author ranamustafa
 */
public enum NotificationType {
    FRIEND_REQUEST, FRIEND_ACCEPTED, GIFT_FUNDED, GIFT_RECEIVED, GIFT_CONTRIBUTED, CONTRIBUTION_REFUNDED
    
}
````

## File: Common/src/main/java/com/mycompany/common/model/User.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.common.model;

/**
 *
 * @author ranamustafa
 */
public record User (long id, String displayName, Avatar avatar) {
    
}
````

## File: Common/src/main/java/com/mycompany/common/model/WishItemDto.java
````java
package com.mycompany.common.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public record WishItemDto(
        long wishItemId,         
        long wishListId,         
        long itemId,            
        BigDecimal targetPrice, 
        WishItemStatus status,   
        LocalDateTime addedAt,
        LocalDateTime completedAt,  
        BigDecimal raised,       
        BigDecimal remaining     
) {

    public WishItemDto(long wishItemId, long wishListId, long itemId,
                       BigDecimal targetPrice, WishItemStatus status,
                       LocalDateTime addedAt, LocalDateTime completedAt) {
        this(wishItemId, wishListId, itemId, targetPrice, status,
             addedAt, completedAt, BigDecimal.ZERO, targetPrice);
    }
}
````

## File: Common/src/main/java/com/mycompany/common/model/WishItemStatus.java
````java
package com.mycompany.common.model;

public enum WishItemStatus {
    ACTIVE, COMPLETED, CANCELLED
}
````

## File: Common/src/main/java/com/mycompany/common/model/WishListDto.java
````java
package com.mycompany.common.model;

import java.time.LocalDateTime;

 public record WishListDto(
        long wishListId,        
        long ownerId,           
        String title,            
        boolean active,          
        LocalDateTime createdAt  
) {}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/auth/CreateAccountController.java
````java
package com.mycompany.iwishclient.auth;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Map;
import java.util.regex.Pattern;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.StackPane;

import com.mycompany.iwishclient.navigation.SceneManager;

public class CreateAccountController {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    private static final DateTimeFormatter SLASH_DATE_FORMAT =
            DateTimeFormatter.ofPattern("d/M/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter ISO_DATE_FORMAT =
            DateTimeFormatter.ISO_LOCAL_DATE;

    @FXML
    private WelcomePanelController welcomeController;

    @FXML
    private TextField displayNameField;

    @FXML
    private Label displayNameError;

    @FXML
    private TextField emailField;

    @FXML
    private Label emailError;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label passwordError;

    @FXML
    private TextField birthdateField;

    @FXML
    private Label birthdateError;

    @FXML
    private ToggleGroup avatars;

    private Map<Toggle, String> avatarNames;

    @FXML
    private ToggleButton giftButton;

    @FXML
    private ToggleButton catButton;

    @FXML
    private ToggleButton foxButton;

    @FXML
    private ToggleButton pandaButton;

    @FXML
    private ToggleButton rabbitButton;

    @FXML
    private ToggleButton owlButton;

    @FXML
    private ToggleButton penguinButton;

    @FXML
    private ToggleButton lionButton;

    @FXML
    private StackPane giftCheck;

    @FXML
    private StackPane catCheck;

    @FXML
    private StackPane foxCheck;

    @FXML
    private StackPane pandaCheck;

    @FXML
    private StackPane rabbitCheck;

    @FXML
    private StackPane owlCheck;

    @FXML
    private StackPane penguinCheck;

    @FXML
    private StackPane lionCheck;
    
    private final AuthService authService = new AuthService();
    @FXML
    private void initialize() {
        welcomeController.setSlogan("Let friends\nsurprise you");
        avatarNames = Map.of(
                giftButton, "gift",
                catButton, "cat",
                foxButton, "fox",
                pandaButton, "panda",
                rabbitButton, "rabbit",
                owlButton, "owl",
                penguinButton, "penguin",
                lionButton, "lion"
        );
        foxButton.setSelected(true);
        avatars.selectedToggleProperty().addListener((obs, previous, selected) -> showCheck(selected));
        showCheck(foxButton);

        clearOnEdit(displayNameField, displayNameError);
        clearOnEdit(emailField, emailError);
        clearOnEdit(passwordField, passwordError);
        clearOnEdit(birthdateField, birthdateError);
    }

    @FXML
    private void createAccount() {
        if (!validateForm()) {
            return;
        }
        String birthdateText = birthdateField.getText().trim();
        LocalDate birthdate = parseBirthdate(birthdateText);

        String response = authService.register(
                displayNameField.getText().trim(),
                emailField.getText().trim(),
                passwordField.getText(),
                birthdate,
                selectedAvatarName()
        );
        if (!"OK".equals(response)) {
            showFieldError(emailField, emailError, response);
            return;
        }
        open(SceneManager::showMain);
    }

    @FXML
    private void openSignIn() {
        open(SceneManager::showSignIn);
    }

    private void showCheck(Toggle selected) {
        giftCheck.setVisible(selected == giftButton);
        catCheck.setVisible(selected == catButton);
        foxCheck.setVisible(selected == foxButton);
        pandaCheck.setVisible(selected == pandaButton);
        rabbitCheck.setVisible(selected == rabbitButton);
        owlCheck.setVisible(selected == owlButton);
        penguinCheck.setVisible(selected == penguinButton);
        lionCheck.setVisible(selected == lionButton);
    }

    private boolean validateForm() {
        boolean valid = true;

        String displayName = displayNameField.getText().trim();
        if (displayName.isEmpty()) {
            showFieldError(displayNameField, displayNameError, "Name is required.");
            valid = false;
        } else if (displayName.length() > 80) {
            showFieldError(displayNameField, displayNameError, "Name must be 80 characters or fewer.");
            valid = false;
        } else {
            clearFieldError(displayNameField, displayNameError);
        }

        String email = emailField.getText().trim();
        if (email.isEmpty()) {
            showFieldError(emailField, emailError, "Email is required.");
            valid = false;
        } else if (email.length() > 190 || !EMAIL_PATTERN.matcher(email).matches()) {
            showFieldError(emailField, emailError, "Enter a valid email address.");
            valid = false;
        } else {
            clearFieldError(emailField, emailError);
        }

        String password = passwordField.getText();
        if (password.isEmpty()) {
            showFieldError(passwordField, passwordError, "Password is required.");
            valid = false;
        } else if (password.length() < 8) {
            showFieldError(passwordField, passwordError, "Password must be at least 8 characters.");
            valid = false;
        } else {
            clearFieldError(passwordField, passwordError);
        }

        String birthdateText = birthdateField.getText().trim();
        if (birthdateText.isEmpty()) {
            showFieldError(birthdateField, birthdateError, "Birthdate is required.");
            valid = false;
        } else if (parseBirthdate(birthdateText) == null) {
            showFieldError(birthdateField, birthdateError, "Use DD / MM / YYYY (e.g. 14 / 03 / 2003).");
            valid = false;
        } else {
            clearFieldError(birthdateField, birthdateError);
        }

        return valid;
    }

    private LocalDate parseBirthdate(String input) {
        String normalized = input.replaceAll("\\s+", "");
        LocalDate parsed;
        try {
            parsed = LocalDate.parse(normalized, SLASH_DATE_FORMAT);
        } catch (DateTimeParseException ignored) {
            try {
                parsed = LocalDate.parse(normalized, ISO_DATE_FORMAT);
            } catch (DateTimeParseException ignoredToo) {
                return null;
            }
        }
        return parsed.isAfter(LocalDate.now()) ? null : parsed;
    }

    private String selectedAvatarName() {
        return avatarNames.getOrDefault(avatars.getSelectedToggle(), "fox");
    }

    private void clearOnEdit(TextInputControl field, Label errorLabel) {
        field.textProperty().addListener((obs, oldVal, newVal) -> clearFieldError(field, errorLabel));
    }

    private void showFieldError(TextInputControl field, Label errorLabel, String message) {
        if (!field.getStyleClass().contains("field-error")) {
            field.getStyleClass().add("field-error");
        }
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        errorLabel.setManaged(true);
    }

    private void clearFieldError(TextInputControl field, Label errorLabel) {
        field.getStyleClass().remove("field-error");
        errorLabel.setVisible(false);
        errorLabel.setManaged(false);
    }

    private void open(Screen screen) {
        try {
            screen.show();
        } catch (IOException ex) {
            throw new IllegalStateException(ex);
        }
    }

    @FunctionalInterface
    private interface Screen {
        void show() throws IOException;
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/auth/WelcomePanelController.java
````java
package com.mycompany.iwishclient.auth;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class WelcomePanelController {

    @FXML
    private Label slogan;

    public void setSlogan(String text) {
        slogan.setText(text);
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/contribution/ContributionResponse.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishclient.contribution;

/**
 *
 * @author mbp
 */
import java.math.BigDecimal;

public record ContributionResponse(
        boolean ok,
        String errorCode,
        String message,
        BigDecimal raised,
        BigDecimal remaining,
        boolean completed
        ) {

    public static ContributionResponse success(BigDecimal raised, BigDecimal remaining, boolean completed) {
        return new ContributionResponse(true, null, null, raised, remaining, completed);
    }

    public static ContributionResponse failure(String errorCode, String message) {
        return new ContributionResponse(false, errorCode, message, null, null, false);
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/contribution/ContributionService.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishclient.contribution;

/**
 *
 * @author mbp
 */
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.UUID;

public class ContributionService {

    private final Gson gson = new Gson();

    public ContributionResponse contribute(long wishItemId, String amountText) {
        return contribute(wishItemId, amountText, UUID.randomUUID().toString());
    }

    public ContributionResponse contribute(long wishItemId, String amountText, String requestKey) {
        if (Session.getCurrentUser() == null) {
            return ContributionResponse.failure("UNAUTHENTICATED", "Sign in first.");
        }

        JsonObject payload = new JsonObject();
        payload.addProperty("wishItemId", wishItemId);
        payload.addProperty("amount", amountText);
        payload.addProperty("requestKey", requestKey);

        String line = "CONTRIBUTION_ADD|" + Session.getCurrentUser().id() + "|" + gson.toJson(payload);

        try (ServerConnection connection = new ServerConnection()) {
            connection.sendLine(line);
            String response = connection.readLine();
            if (response == null || response.isBlank()) {
                return ContributionResponse.failure("INTERNAL", "Empty response from server.");
            }
            return parseResponse(response);
        } catch (IOException ex) {
            return ContributionResponse.failure("INTERNAL", "Cannot reach the server.");
        }
    }

    private ContributionResponse parseResponse(String response) {
        try {
            JsonElement parsed = JsonParser.parseString(response);
            if (!parsed.isJsonObject()) {
                return ContributionResponse.failure("INTERNAL", "Invalid server response.");
            }

            JsonObject data = parsed.getAsJsonObject();
            boolean ok = data.has("ok") && data.get("ok").getAsBoolean();
            if (!ok) {
                String code = data.has("errorCode") && !data.get("errorCode").isJsonNull()
                        ? data.get("errorCode").getAsString()
                        : "INTERNAL";
                String message = data.has("message") && !data.get("message").isJsonNull()
                        ? data.get("message").getAsString()
                        : "";
                return ContributionResponse.failure(code, message);
            }

            BigDecimal raised = new BigDecimal(data.get("raised").getAsString());
            BigDecimal remaining = new BigDecimal(data.get("remaining").getAsString());
            boolean completed = data.get("completed").getAsBoolean();
            return ContributionResponse.success(raised, remaining, completed);
        } catch (RuntimeException ex) {
            return ContributionResponse.failure("INTERNAL", "Invalid server response.");
        }
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/friend/FriendService.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishclient.friend;

import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.IOException;

/**
 *
 * @author ranamustafa
 */
public class FriendService {

    public String listFriends() {
        return list("FRIEND_LIST", "");
    }

    public String listRequests() {
        return list("FRIEND_REQUEST_LIST", "");
    }

    public void sendRequest(long toId) {
        send("FRIEND_REQUEST_SEND", "{\"userId\":" + toId + "}");
    }

    public void respondToRequest(long requesterId, boolean accept) {
        send("FRIEND_REQUEST_RESPOND", "{\"userId\":" + requesterId + ",\"accept\":" + accept + "}");
    }

    public void removeFriend(long friendId) {
        send("FRIEND_REMOVE", "{\"userId\":" + friendId + "}");
    }

    public String userSearch(String query) {
        String safe = query.replace("\\", "\\\\").replace("\"", "\\\"");
        return list("FRIEND_SEARCH", "{\"query\":\"" + safe + "\"}");
    }

    private String list(String action, String payload) {
        String response = send(action, payload);
        return response.matches("\\d+:.*") ? response : "";
    }

    private String send(String action, String payload) {
        try (ServerConnection connection = new ServerConnection()) {
            connection.sendLine(action + "|" + Session.getCurrentUser().id() + "|" + payload);
            String response = connection.readLine();
            System.out.println(action + " -> " + response);
            return response == null ? "" : response;
        } catch (IOException e) {
            System.out.println("Cannot reach the server: " + e.getMessage());
            return "";
        }
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/App.java
````java
package com.mycompany.iwishclient;

import java.io.IOException;

import javafx.application.Application;
import javafx.stage.Stage;

import com.mycompany.iwishclient.navigation.SceneManager;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        SceneManager.init(stage);
        SceneManager.showSignIn();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/auth/create-account.fxml
````
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.PasswordField?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.control.ToggleButton?>
<?import javafx.scene.control.ToggleGroup?>
<?import javafx.scene.image.Image?>
<?import javafx.scene.image.ImageView?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.StackPane?>
<?import javafx.scene.layout.VBox?>

<HBox maxHeight="Infinity" maxWidth="Infinity" styleClass="auth-screen" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.mycompany.iwishclient.auth.CreateAccountController">
    <fx:define>
        <ToggleGroup fx:id="avatars" />
    </fx:define>
    <fx:include fx:id="welcome" source="welcome-panel.fxml" />
    <ScrollPane fitToHeight="true" fitToWidth="true" hbarPolicy="NEVER" styleClass="auth-scroll" HBox.hgrow="ALWAYS">
        <content>
            <VBox alignment="CENTER" styleClass="auth-form-area">
                <VBox styleClass="auth-form, auth-form-tight">
                    <HBox alignment="CENTER_LEFT" styleClass="logo">
                        <ImageView fitHeight="30.0" fitWidth="35.0" preserveRatio="true">
                            <image>
                                <Image url="@../../images/bow.png" />
                            </image>
                        </ImageView>
                        <Label styleClass="logo-word" text="i-Wish" />
                    </HBox>
                    <Label styleClass="heading" text="Create an account" />
                                        <VBox styleClass="field">
                        <Label styleClass="field-label" text="Name" />
                        <TextField fx:id="displayNameField" promptText="e.g. Omar Hassan" />
                        <Label fx:id="displayNameError" managed="false" styleClass="field-help, field-help-error" visible="false" wrapText="true" />
                    </VBox>
                    <VBox styleClass="field">
                        <Label styleClass="field-label" text="Email" />
                        <TextField fx:id="emailField" promptText="name@example.com" />
                        <Label fx:id="emailError" managed="false" styleClass="field-help, field-help-error" visible="false" wrapText="true" />
                    </VBox>
                    <VBox styleClass="field">
                        <Label styleClass="field-label" text="Password" />
                        <PasswordField fx:id="passwordField" promptText="At least 8 characters" />
                        <Label fx:id="passwordError" managed="false" styleClass="field-help, field-help-error" visible="false" wrapText="true" />
                    </VBox>
                    <VBox styleClass="field">
                        <Label styleClass="field-label" text="Birthdate" />
                        <TextField fx:id="birthdateField" promptText="DD / MM / YYYY" />
                        <Label fx:id="birthdateError" managed="false" styleClass="field-help, field-help-error" visible="false" wrapText="true" />
                    </VBox>
                    <VBox spacing="8.0">
                        <Label styleClass="field-label" text="Avatar" />
                        <HBox styleClass="avatar-row">
                            <StackPane>
                                <ToggleButton fx:id="giftButton" mnemonicParsing="false" styleClass="avatar-choice" toggleGroup="$avatars">
                                    <graphic>
                                        <ImageView fitHeight="36.0" fitWidth="36.0" mouseTransparent="true" preserveRatio="true">
                                            <image>
                                                <Image url="@../../images/avatars/avatar-gift.png" />
                                            </image>
                                        </ImageView>
                                    </graphic>
                                </ToggleButton>
                                <StackPane fx:id="giftCheck" managed="false" mouseTransparent="true" visible="false" StackPane.alignment="BOTTOM_RIGHT">
                                    <children>
                                        <StackPane styleClass="avatar-check-badge" />
                                        <ImageView fitHeight="11.0" fitWidth="11.0" preserveRatio="true">
                                            <image>
                                                <Image url="@../../images/icon-check.png" />
                                            </image>
                                        </ImageView>
                                    </children>
                                </StackPane>
                            </StackPane>
                            <StackPane>
                                <ToggleButton fx:id="catButton" mnemonicParsing="false" styleClass="avatar-choice" toggleGroup="$avatars">
                                    <graphic>
                                        <ImageView fitHeight="36.0" fitWidth="36.0" mouseTransparent="true" preserveRatio="true">
                                            <image>
                                                <Image url="@../../images/avatars/avatar-cat.png" />
                                            </image>
                                        </ImageView>
                                    </graphic>
                                </ToggleButton>
                                <StackPane fx:id="catCheck" managed="false" mouseTransparent="true" visible="false" StackPane.alignment="BOTTOM_RIGHT">
                                    <children>
                                        <StackPane styleClass="avatar-check-badge" />
                                        <ImageView fitHeight="11.0" fitWidth="11.0" preserveRatio="true">
                                            <image>
                                                <Image url="@../../images/icon-check.png" />
                                            </image>
                                        </ImageView>
                                    </children>
                                </StackPane>
                            </StackPane>
                            <StackPane>
                                <ToggleButton fx:id="foxButton" mnemonicParsing="false" styleClass="avatar-choice" toggleGroup="$avatars">
                                    <graphic>
                                        <ImageView fitHeight="36.0" fitWidth="36.0" mouseTransparent="true" preserveRatio="true">
                                            <image>
                                                <Image url="@../../images/avatars/avatar-fox.png" />
                                            </image>
                                        </ImageView>
                                    </graphic>
                                </ToggleButton>
                                <StackPane fx:id="foxCheck" managed="false" mouseTransparent="true" visible="false" StackPane.alignment="BOTTOM_RIGHT">
                                    <children>
                                        <StackPane styleClass="avatar-check-badge" />
                                        <ImageView fitHeight="11.0" fitWidth="11.0" preserveRatio="true">
                                            <image>
                                                <Image url="@../../images/icon-check.png" />
                                            </image>
                                        </ImageView>
                                    </children>
                                </StackPane>
                            </StackPane>
                            <StackPane>
                                <ToggleButton fx:id="pandaButton" mnemonicParsing="false" styleClass="avatar-choice" toggleGroup="$avatars">
                                    <graphic>
                                        <ImageView fitHeight="36.0" fitWidth="36.0" mouseTransparent="true" preserveRatio="true">
                                            <image>
                                                <Image url="@../../images/avatars/avatar-panda.png" />
                                            </image>
                                        </ImageView>
                                    </graphic>
                                </ToggleButton>
                                <StackPane fx:id="pandaCheck" managed="false" mouseTransparent="true" visible="false" StackPane.alignment="BOTTOM_RIGHT">
                                    <children>
                                        <StackPane styleClass="avatar-check-badge" />
                                        <ImageView fitHeight="11.0" fitWidth="11.0" preserveRatio="true">
                                            <image>
                                                <Image url="@../../images/icon-check.png" />
                                            </image>
                                        </ImageView>
                                    </children>
                                </StackPane>
                            </StackPane>
                            <StackPane>
                                <ToggleButton fx:id="rabbitButton" mnemonicParsing="false" styleClass="avatar-choice" toggleGroup="$avatars">
                                    <graphic>
                                        <ImageView fitHeight="36.0" fitWidth="36.0" mouseTransparent="true" preserveRatio="true">
                                            <image>
                                                <Image url="@../../images/avatars/avatar-rabbit.png" />
                                            </image>
                                        </ImageView>
                                    </graphic>
                                </ToggleButton>
                                <StackPane fx:id="rabbitCheck" managed="false" mouseTransparent="true" visible="false" StackPane.alignment="BOTTOM_RIGHT">
                                    <children>
                                        <StackPane styleClass="avatar-check-badge" />
                                        <ImageView fitHeight="11.0" fitWidth="11.0" preserveRatio="true">
                                            <image>
                                                <Image url="@../../images/icon-check.png" />
                                            </image>
                                        </ImageView>
                                    </children>
                                </StackPane>
                            </StackPane>
                            <StackPane>
                                <ToggleButton fx:id="owlButton" mnemonicParsing="false" styleClass="avatar-choice" toggleGroup="$avatars">
                                    <graphic>
                                        <ImageView fitHeight="36.0" fitWidth="36.0" mouseTransparent="true" preserveRatio="true">
                                            <image>
                                                <Image url="@../../images/avatars/avatar-owl.png" />
                                            </image>
                                        </ImageView>
                                    </graphic>
                                </ToggleButton>
                                <StackPane fx:id="owlCheck" managed="false" mouseTransparent="true" visible="false" StackPane.alignment="BOTTOM_RIGHT">
                                    <children>
                                        <StackPane styleClass="avatar-check-badge" />
                                        <ImageView fitHeight="11.0" fitWidth="11.0" preserveRatio="true">
                                            <image>
                                                <Image url="@../../images/icon-check.png" />
                                            </image>
                                        </ImageView>
                                    </children>
                                </StackPane>
                            </StackPane>
                            <StackPane>
                                <ToggleButton fx:id="penguinButton" mnemonicParsing="false" styleClass="avatar-choice" toggleGroup="$avatars">
                                    <graphic>
                                        <ImageView fitHeight="36.0" fitWidth="36.0" mouseTransparent="true" preserveRatio="true">
                                            <image>
                                                <Image url="@../../images/avatars/avatar-penguin.png" />
                                            </image>
                                        </ImageView>
                                    </graphic>
                                </ToggleButton>
                                <StackPane fx:id="penguinCheck" managed="false" mouseTransparent="true" visible="false" StackPane.alignment="BOTTOM_RIGHT">
                                    <children>
                                        <StackPane styleClass="avatar-check-badge" />
                                        <ImageView fitHeight="11.0" fitWidth="11.0" preserveRatio="true">
                                            <image>
                                                <Image url="@../../images/icon-check.png" />
                                            </image>
                                        </ImageView>
                                    </children>
                                </StackPane>
                            </StackPane>
                            <StackPane>
                                <ToggleButton fx:id="lionButton" mnemonicParsing="false" styleClass="avatar-choice" toggleGroup="$avatars">
                                    <graphic>
                                        <ImageView fitHeight="36.0" fitWidth="36.0" mouseTransparent="true" preserveRatio="true">
                                            <image>
                                                <Image url="@../../images/avatars/avatar-lion.png" />
                                            </image>
                                        </ImageView>
                                    </graphic>
                                </ToggleButton>
                                <StackPane fx:id="lionCheck" managed="false" mouseTransparent="true" visible="false" StackPane.alignment="BOTTOM_RIGHT">
                                    <children>
                                        <StackPane styleClass="avatar-check-badge" />
                                        <ImageView fitHeight="11.0" fitWidth="11.0" preserveRatio="true">
                                            <image>
                                                <Image url="@../../images/icon-check.png" />
                                            </image>
                                        </ImageView>
                                    </children>
                                </StackPane>
                            </StackPane>
                        </HBox>
                    </VBox>
                    <Button maxWidth="Infinity" mnemonicParsing="false" onAction="#createAccount" styleClass="button-primary" text="Create account">
                        <VBox.margin>
                            <Insets top="6.0" />
                        </VBox.margin>
                    </Button>
                    <HBox styleClass="link-row">
                        <Label styleClass="link-muted" text="Already have an account?" />
                        <Label onMouseClicked="#openSignIn" styleClass="link-action" text="Sign in" />
                    </HBox>
                </VBox>
            </VBox>
        </content>
    </ScrollPane>
</HBox>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/auth/welcome-panel.fxml
````
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.Label?>
<?import javafx.scene.image.Image?>
<?import javafx.scene.image.ImageView?>
<?import javafx.scene.layout.AnchorPane?>
<?import javafx.scene.layout.Region?>
<?import javafx.scene.layout.VBox?>

<VBox alignment="CENTER" maxHeight="Infinity" maxWidth="520.0" minWidth="520.0" prefWidth="520.0" spacing="40.0" styleClass="welcome-panel" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.mycompany.iwishclient.auth.WelcomePanelController">
    <AnchorPane styleClass="gift">
        <Region styleClass="gift-box" AnchorPane.leftAnchor="20.0" AnchorPane.topAnchor="140.0" />
        <Region styleClass="gift-ribbon" AnchorPane.leftAnchor="130.0" AnchorPane.topAnchor="140.0" />
        <Region styleClass="gift-lid" AnchorPane.leftAnchor="0.0" AnchorPane.topAnchor="100.0" />
        <Region styleClass="gift-lid-ribbon" AnchorPane.leftAnchor="130.0" AnchorPane.topAnchor="100.0" />
        <ImageView fitHeight="128.0" fitWidth="150.0" pickOnBounds="false" preserveRatio="true" AnchorPane.leftAnchor="75.0" AnchorPane.topAnchor="0.0">
            <image>
                <Image url="@../../images/bow.png" />
            </image>
        </ImageView>
    </AnchorPane>
    <Label fx:id="slogan" alignment="CENTER" maxWidth="400.0" prefWidth="400.0" styleClass="display" textAlignment="CENTER" wrapText="true" />
</VBox>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/components/.gitkeep
````

````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/features/catalog/catalog.fxml
````
<?xml version="1.0" encoding="UTF-8"?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>
<VBox xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.mycompany.iwishclient.feature.catalog.CatalogController" spacing="16" style="-fx-padding: 8 40 24 40;">
  <HBox alignment="CENTER_LEFT" spacing="12">
    <Label styleClass="muted" text="The price is fixed when you add a gift." maxWidth="Infinity" HBox.hgrow="ALWAYS"/>
    <Button styleClass="button-secondary" text="Back to my list" onAction="#back"/>
  </HBox>
  <HBox spacing="12">
    <TextField fx:id="searchField" promptText='Try "lamp" or "games"' onAction="#search" HBox.hgrow="ALWAYS"/>
    <Button styleClass="button-primary" text="Search" onAction="#search"/>
  </HBox>
   <Label fx:id="messageLabel" visible="false" managed="false" style="-fx-text-fill: #d32f2f;"/>
  <ScrollPane fitToWidth="true" VBox.vgrow="ALWAYS" styleClass="hidden-scroll" style="-fx-background-color: transparent; -fx-background: #eef5f1;">
    <FlowPane fx:id="cards" hgap="24" vgap="24"/>
  </ScrollPane>
</VBox>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/features/friends/friends.fxml
````
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.Button?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.control.Tab?>
<?import javafx.scene.control.TabPane?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>

<TabPane styleClass="friend-tabs" tabClosingPolicy="UNAVAILABLE" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.mycompany.iwishclient.friend.FindFriendsController">
    <Tab fx:id="friendsTab" text="Friends">
        <VBox spacing="14" styleClass="friend-page">
            <TextField fx:id="friendFilter" promptText="Filter your friends by name" />
            <ScrollPane fitToWidth="true" hbarPolicy="NEVER" styleClass="page-scroll" VBox.vgrow="ALWAYS">
                <VBox fx:id="friendBox" spacing="8" />
            </ScrollPane>
        </VBox>
    </Tab>
    <Tab fx:id="requestsTab" text="Requests">
        <VBox styleClass="friend-page">
            <ScrollPane fitToWidth="true" hbarPolicy="NEVER" styleClass="page-scroll" VBox.vgrow="ALWAYS">
                <VBox fx:id="requestBox" spacing="8" />
            </ScrollPane>
        </VBox>
    </Tab>
    <Tab fx:id="peopleTab" text="Find people">
        <VBox spacing="14" styleClass="friend-page">
            <HBox spacing="12">
                <TextField fx:id="searchField" onAction="#search" promptText="Name or email" HBox.hgrow="ALWAYS" />
                <Button minWidth="-Infinity" onAction="#search" styleClass="button-primary" text="Search" />
            </HBox>
            <ScrollPane fitToWidth="true" hbarPolicy="NEVER" styleClass="page-scroll" VBox.vgrow="ALWAYS">
                <VBox fx:id="peopleBox" spacing="8" />
            </ScrollPane>
        </VBox>
    </Tab>
</TabPane>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/features/notification/notifications.fxml
````
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.Label?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.layout.VBox?>

<VBox  xmlns="http://javafx.com/javafx/27.0.1.1" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.mycompany.iwishclient.notification.NotificationsController">
   <children>
      <Label fx:id="emptyHint" styleClass="muted-body" text="Nothing yet. Friend requests and gifts will show up here." />
      <ScrollPane fitToWidth="true" hbarPolicy="NEVER" styleClass="page-scroll" VBox.vgrow="ALWAYS">
         <content>
            <VBox fx:id="list" spacing="12"/>
         </content>
      </ScrollPane>
   </children>
</VBox>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/features/.gitkeep
````

````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/avatars/.gitkeep
````

````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/avatars/avatar-cat.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="36" height="36" viewBox="0 0 36 36" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="Picture">
<rect width="36" height="36" rx="18" fill="#FAC9D6"/>
<path id="Vector" d="M8.4 18L9 7.2L16.2 12L8.4 18Z" fill="#6B6F86"/>
<path id="Vector_2" d="M27.6 18L27 7.2L19.8 12L27.6 18Z" fill="#6B6F86"/>
<path id="Vector_3" d="M10.2 13.8L10.5 9.9L13.8 12.3L10.2 13.8Z" fill="#FAC9D6"/>
<path id="Vector_4" d="M25.8 13.8L25.5 9.9L22.2 12.3L25.8 13.8Z" fill="#FAC9D6"/>
<path id="Vector_5" d="M18 29.1C23.799 29.1 28.5 24.9362 28.5 19.8C28.5 14.6638 23.799 10.5 18 10.5C12.201 10.5 7.5 14.6638 7.5 19.8C7.5 24.9362 12.201 29.1 18 29.1Z" fill="#6B6F86"/>
<path id="Vector_6" d="M18 27C20.8167 27 23.1 25.3882 23.1 23.4C23.1 21.4118 20.8167 19.8 18 19.8C15.1833 19.8 12.9 21.4118 12.9 23.4C12.9 25.3882 15.1833 27 18 27Z" fill="white"/>
<path id="Vector_7" d="M13.5 20.1C14.3284 20.1 15 19.4284 15 18.6C15 17.7716 14.3284 17.1 13.5 17.1C12.6716 17.1 12 17.7716 12 18.6C12 19.4284 12.6716 20.1 13.5 20.1Z" fill="#17302B"/>
<path id="Vector_8" d="M22.5 20.1C23.3284 20.1 24 19.4284 24 18.6C24 17.7716 23.3284 17.1 22.5 17.1C21.6716 17.1 21 17.7716 21 18.6C21 19.4284 21.6716 20.1 22.5 20.1Z" fill="#17302B"/>
<path id="Vector_9" d="M16.5 21.3H19.5L18 23.1L16.5 21.3Z" fill="#E8718D"/>
<path id="Vector_10" d="M15.9 23.7C16.95 24.9 19.05 24.9 20.1 23.7C20.55 24.15 20.4 24.6 20.1 24.75C19.05 26.1 16.95 26.1 15.9 24.75C15.6 24.6 15.45 24.15 15.9 23.7Z" fill="#17302B"/>
</g>
</svg>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/avatars/avatar-fox.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="36" height="36" viewBox="0 0 36 36" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="Picture">
<rect width="36" height="36" rx="18" fill="#C4E3F7"/>
<path id="Vector" d="M7.8 18L8.1 6.6L16.2 12.6L7.8 18Z" fill="#E9762B"/>
<path id="Vector_2" d="M28.2 18L27.9 6.6L19.8 12.6L28.2 18Z" fill="#E9762B"/>
<path id="Vector_3" d="M9.9 13.8V9.9L13.2 12.6L9.9 13.8Z" fill="#17302B"/>
<path id="Vector_4" d="M26.1 13.8V9.9L22.8 12.6L26.1 13.8Z" fill="#17302B"/>
<path id="Vector_5" d="M7.2 17.4C7.2 13.2 12.6 11.4 18 11.4C23.4 11.4 28.8 13.2 28.8 17.4C28.8 22.2 21.6 29.4 18 29.4C14.4 29.4 7.2 22.2 7.2 17.4Z" fill="#E9762B"/>
<path id="Vector_6" d="M7.8 19.8C12 18.6 16.2 20.4 18 24.6C19.8 20.4 24 18.6 28.2 19.8C26.4 24 21 29.4 18 29.4C15 29.4 9.6 24 7.8 19.8Z" fill="white"/>
<path id="Vector_7" d="M13.2 19.44C13.9953 19.44 14.64 18.7953 14.64 18C14.64 17.2047 13.9953 16.56 13.2 16.56C12.4047 16.56 11.76 17.2047 11.76 18C11.76 18.7953 12.4047 19.44 13.2 19.44Z" fill="#17302B"/>
<path id="Vector_8" d="M22.8 19.44C23.5953 19.44 24.24 18.7953 24.24 18C24.24 17.2047 23.5953 16.56 22.8 16.56C22.0047 16.56 21.36 17.2047 21.36 18C21.36 18.7953 22.0047 19.44 22.8 19.44Z" fill="#17302B"/>
<path id="Vector_9" d="M18 27.9C18.9941 27.9 19.8 27.2284 19.8 26.4C19.8 25.5716 18.9941 24.9 18 24.9C17.0059 24.9 16.2 25.5716 16.2 26.4C16.2 27.2284 17.0059 27.9 18 27.9Z" fill="#17302B"/>
</g>
</svg>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/avatars/avatar-gift.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="120" height="120" viewBox="0 0 120 120" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="avatar/gift">
<rect width="120" height="120" rx="60" fill="#BFE6D3"/>
<path id="Vector" d="M83 60H37C34.2386 60 32 62.2386 32 65V91C32 93.7614 34.2386 96 37 96H83C85.7614 96 88 93.7614 88 91V65C88 62.2386 85.7614 60 83 60Z" fill="#0E6B57"/>
<path id="Vector_2" d="M89 46H31C28.2386 46 26 48.2386 26 51V59C26 61.7614 28.2386 64 31 64H89C91.7614 64 94 61.7614 94 59V51C94 48.2386 91.7614 46 89 46Z" fill="#148A70"/>
<path id="Vector_3" d="M67 46H53V96H67V46Z" fill="#FFC53D"/>
<path id="Vector_4" d="M60 46C52 24 30 22 32 36C33 45 48 47 60 46Z" fill="#FFC53D"/>
<path id="Vector_5" d="M60 46C68 24 90 22 88 36C87 45 72 47 60 46Z" fill="#FFC53D"/>
<path id="Vector_6" d="M60 51C63.3137 51 66 48.3137 66 45C66 41.6863 63.3137 39 60 39C56.6863 39 54 41.6863 54 45C54 48.3137 56.6863 51 60 51Z" fill="#E5A51E"/>
</g>
</svg>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/avatars/avatar-lion.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="36" height="36" viewBox="0 0 36 36" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="Picture">
<rect width="36" height="36" rx="18" fill="#FFE08A"/>
<path id="Vector" d="M27.3 23.4C29.6196 23.4 31.5 21.5196 31.5 19.2C31.5 16.8804 29.6196 15 27.3 15C24.9804 15 23.1 16.8804 23.1 19.2C23.1 21.5196 24.9804 23.4 27.3 23.4Z" fill="#B85A1C"/>
<path id="Vector_2" d="M25.53 28.86C27.8496 28.86 29.73 26.9796 29.73 24.66C29.73 22.3404 27.8496 20.46 25.53 20.46C23.2104 20.46 21.33 22.3404 21.33 24.66C21.33 26.9796 23.2104 28.86 25.53 28.86Z" fill="#B85A1C"/>
<path id="Vector_3" d="M20.88 32.25C23.1996 32.25 25.08 30.3696 25.08 28.05C25.08 25.7304 23.1996 23.85 20.88 23.85C18.5604 23.85 16.68 25.7304 16.68 28.05C16.68 30.3696 18.5604 32.25 20.88 32.25Z" fill="#B85A1C"/>
<path id="Vector_4" d="M15.12 32.25C17.4396 32.25 19.32 30.3696 19.32 28.05C19.32 25.7304 17.4396 23.85 15.12 23.85C12.8004 23.85 10.92 25.7304 10.92 28.05C10.92 30.3696 12.8004 32.25 15.12 32.25Z" fill="#B85A1C"/>
<path id="Vector_5" d="M10.47 28.86C12.7896 28.86 14.67 26.9796 14.67 24.66C14.67 22.3404 12.7896 20.46 10.47 20.46C8.1504 20.46 6.27 22.3404 6.27 24.66C6.27 26.9796 8.1504 28.86 10.47 28.86Z" fill="#B85A1C"/>
<path id="Vector_6" d="M8.7 23.4C11.0196 23.4 12.9 21.5196 12.9 19.2C12.9 16.8804 11.0196 15 8.7 15C6.3804 15 4.5 16.8804 4.5 19.2C4.5 21.5196 6.3804 23.4 8.7 23.4Z" fill="#B85A1C"/>
<path id="Vector_7" d="M10.47 17.94C12.7896 17.94 14.67 16.0596 14.67 13.74C14.67 11.4204 12.7896 9.54 10.47 9.54C8.1504 9.54 6.27 11.4204 6.27 13.74C6.27 16.0596 8.1504 17.94 10.47 17.94Z" fill="#B85A1C"/>
<path id="Vector_8" d="M15.12 14.55C17.4396 14.55 19.32 12.6696 19.32 10.35C19.32 8.0304 17.4396 6.15 15.12 6.15C12.8004 6.15 10.92 8.0304 10.92 10.35C10.92 12.6696 12.8004 14.55 15.12 14.55Z" fill="#B85A1C"/>
<path id="Vector_9" d="M20.88 14.55C23.1996 14.55 25.08 12.6696 25.08 10.35C25.08 8.0304 23.1996 6.15 20.88 6.15C18.5604 6.15 16.68 8.0304 16.68 10.35C16.68 12.6696 18.5604 14.55 20.88 14.55Z" fill="#B85A1C"/>
<path id="Vector_10" d="M25.53 17.94C27.8496 17.94 29.73 16.0596 29.73 13.74C29.73 11.4204 27.8496 9.54 25.53 9.54C23.2104 9.54 21.33 11.4204 21.33 13.74C21.33 16.0596 23.2104 17.94 25.53 17.94Z" fill="#B85A1C"/>
<path id="Vector_11" d="M18 28.8C23.3019 28.8 27.6 24.5019 27.6 19.2C27.6 13.8981 23.3019 9.6 18 9.6C12.6981 9.6 8.4 13.8981 8.4 19.2C8.4 24.5019 12.6981 28.8 18 28.8Z" fill="#B85A1C"/>
<path id="Vector_12" d="M11.4 15C12.7255 15 13.8 13.9255 13.8 12.6C13.8 11.2745 12.7255 10.2 11.4 10.2C10.0745 10.2 9 11.2745 9 12.6C9 13.9255 10.0745 15 11.4 15Z" fill="#F4A63A"/>
<path id="Vector_13" d="M24.6 15C25.9255 15 27 13.9255 27 12.6C27 11.2745 25.9255 10.2 24.6 10.2C23.2745 10.2 22.2 11.2745 22.2 12.6C22.2 13.9255 23.2745 15 24.6 15Z" fill="#F4A63A"/>
<path id="Vector_14" d="M18 28.2C22.6392 28.2 26.4 24.4392 26.4 19.8C26.4 15.1608 22.6392 11.4 18 11.4C13.3608 11.4 9.6 15.1608 9.6 19.8C9.6 24.4392 13.3608 28.2 18 28.2Z" fill="#F4A63A"/>
<path id="Vector_15" d="M18 26.4C20.3196 26.4 22.2 25.0569 22.2 23.4C22.2 21.7431 20.3196 20.4 18 20.4C15.6804 20.4 13.8 21.7431 13.8 23.4C13.8 25.0569 15.6804 26.4 18 26.4Z" fill="#FFF1D6"/>
<path id="Vector_16" d="M14.4 19.98C15.1622 19.98 15.78 19.3622 15.78 18.6C15.78 17.8378 15.1622 17.22 14.4 17.22C13.6378 17.22 13.02 17.8378 13.02 18.6C13.02 19.3622 13.6378 19.98 14.4 19.98Z" fill="#17302B"/>
<path id="Vector_17" d="M21.6 19.98C22.3622 19.98 22.98 19.3622 22.98 18.6C22.98 17.8378 22.3622 17.22 21.6 17.22C20.8378 17.22 20.22 17.8378 20.22 18.6C20.22 19.3622 20.8378 19.98 21.6 19.98Z" fill="#17302B"/>
<path id="Vector_18" d="M16.2 21.3H19.8L18 23.4L16.2 21.3Z" fill="#17302B"/>
<path id="Vector_19" d="M16.2 24C17.1 25.2 18.9 25.2 19.8 24C20.25 24.45 20.1 24.9 19.8 25.05C18.9 26.4 17.1 26.4 16.2 25.05C15.9 24.9 15.75 24.45 16.2 24Z" fill="#17302B"/>
</g>
</svg>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/avatars/avatar-owl.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="36" height="36" viewBox="0 0 36 36" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="Picture">
<rect width="36" height="36" rx="18" fill="#BFE6D3"/>
<path id="Vector" d="M8.4 9L15 11.4L10.2 16.8L8.4 9Z" fill="#8A5A3C"/>
<path id="Vector_2" d="M27.6 9L21 11.4L25.8 16.8L27.6 9Z" fill="#8A5A3C"/>
<path id="Vector_3" d="M18 30.6C23.799 30.6 28.5 26.0333 28.5 20.4C28.5 14.7667 23.799 10.2 18 10.2C12.201 10.2 7.5 14.7667 7.5 20.4C7.5 26.0333 12.201 30.6 18 30.6Z" fill="#8A5A3C"/>
<path id="Vector_4" d="M18 30.3C21.3137 30.3 24 28.2853 24 25.8C24 23.3147 21.3137 21.3 18 21.3C14.6863 21.3 12 23.3147 12 25.8C12 28.2853 14.6863 30.3 18 30.3Z" fill="#E9CFA9"/>
<path id="Vector_5" d="M13.5 21.9C15.9853 21.9 18 19.8853 18 17.4C18 14.9147 15.9853 12.9 13.5 12.9C11.0147 12.9 9 14.9147 9 17.4C9 19.8853 11.0147 21.9 13.5 21.9Z" fill="#FFF6E5"/>
<path id="Vector_6" d="M22.5 21.9C24.9853 21.9 27 19.8853 27 17.4C27 14.9147 24.9853 12.9 22.5 12.9C20.0147 12.9 18 14.9147 18 17.4C18 19.8853 20.0147 21.9 22.5 21.9Z" fill="#FFF6E5"/>
<path id="Vector_7" d="M13.5 19.5C14.6598 19.5 15.6 18.5598 15.6 17.4C15.6 16.2402 14.6598 15.3 13.5 15.3C12.3402 15.3 11.4 16.2402 11.4 17.4C11.4 18.5598 12.3402 19.5 13.5 19.5Z" fill="#17302B"/>
<path id="Vector_8" d="M22.5 19.5C23.6598 19.5 24.6 18.5598 24.6 17.4C24.6 16.2402 23.6598 15.3 22.5 15.3C21.3402 15.3 20.4 16.2402 20.4 17.4C20.4 18.5598 21.3402 19.5 22.5 19.5Z" fill="#17302B"/>
<path id="Vector_9" d="M14.25 17.31C14.6145 17.31 14.91 17.0145 14.91 16.65C14.91 16.2855 14.6145 15.99 14.25 15.99C13.8855 15.99 13.59 16.2855 13.59 16.65C13.59 17.0145 13.8855 17.31 14.25 17.31Z" fill="white"/>
<path id="Vector_10" d="M23.25 17.31C23.6145 17.31 23.91 17.0145 23.91 16.65C23.91 16.2855 23.6145 15.99 23.25 15.99C22.8855 15.99 22.59 16.2855 22.59 16.65C22.59 17.0145 22.8855 17.31 23.25 17.31Z" fill="white"/>
<path id="Vector_11" d="M15.9 20.4H20.1L18 24L15.9 20.4Z" fill="#FFC53D"/>
</g>
</svg>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/avatars/avatar-panda.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="36" height="36" viewBox="0 0 36 36" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="Picture">
<rect width="36" height="36" rx="18" fill="#FFE08A"/>
<path id="Vector" d="M9.9 15.3C12.0539 15.3 13.8 13.5539 13.8 11.4C13.8 9.24609 12.0539 7.5 9.9 7.5C7.74609 7.5 6 9.24609 6 11.4C6 13.5539 7.74609 15.3 9.9 15.3Z" fill="#17302B"/>
<path id="Vector_2" d="M26.1 15.3C28.2539 15.3 30 13.5539 30 11.4C30 9.24609 28.2539 7.5 26.1 7.5C23.9461 7.5 22.2 9.24609 22.2 11.4C22.2 13.5539 23.9461 15.3 26.1 15.3Z" fill="#17302B"/>
<path id="Vector_3" d="M18 29.7C24.1304 29.7 29.1 25.2676 29.1 19.8C29.1 14.3324 24.1304 9.9 18 9.9C11.8696 9.9 6.9 14.3324 6.9 19.8C6.9 25.2676 11.8696 29.7 18 29.7Z" fill="white"/>
<path id="Vector_4" d="M11.4 16.8C13.8 15 16.2 17.4 15.3 20.1C14.4 22.8 10.8 23.4 10.2 20.7C9.9 19.2 10.2 17.7 11.4 16.8Z" fill="#17302B"/>
<path id="Vector_5" d="M24.6 16.8C22.2 15 19.8 17.4 20.7 20.1C21.6 22.8 25.2 23.4 25.8 20.7C26.1 19.2 25.8 17.7 24.6 16.8Z" fill="#17302B"/>
<path id="Vector_6" d="M13.2 20.4C13.8627 20.4 14.4 19.8627 14.4 19.2C14.4 18.5373 13.8627 18 13.2 18C12.5373 18 12 18.5373 12 19.2C12 19.8627 12.5373 20.4 13.2 20.4Z" fill="white"/>
<path id="Vector_7" d="M22.8 20.4C23.4627 20.4 24 19.8627 24 19.2C24 18.5373 23.4627 18 22.8 18C22.1373 18 21.6 18.5373 21.6 19.2C21.6 19.8627 22.1373 20.4 22.8 20.4Z" fill="white"/>
<path id="Vector_8" d="M18 24.15C18.9941 24.15 19.8 23.5456 19.8 22.8C19.8 22.0544 18.9941 21.45 18 21.45C17.0059 21.45 16.2 22.0544 16.2 22.8C16.2 23.5456 17.0059 24.15 18 24.15Z" fill="#17302B"/>
<path id="Vector_9" d="M16.2 24.9C17.1 26.1 18.9 26.1 19.8 24.9C20.25 25.35 20.1 25.8 19.8 25.95C18.9 27.3 17.1 27.3 16.2 25.95C15.9 25.8 15.75 25.35 16.2 24.9Z" fill="#17302B"/>
</g>
</svg>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/avatars/avatar-penguin.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="36" height="36" viewBox="0 0 36 36" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="Picture">
<rect width="36" height="36" rx="18" fill="#C4E3F7"/>
<path id="Vector" d="M18 30.6C23.799 30.6 28.5 25.7647 28.5 19.8C28.5 13.8353 23.799 9 18 9C12.201 9 7.5 13.8353 7.5 19.8C7.5 25.7647 12.201 30.6 18 30.6Z" fill="#26324F"/>
<path id="Vector_2" d="M18 15.6C15.6 12.6 10.2 13.8 10.2 19.2C10.2 25.2 13.8 28.8 18 28.8C22.2 28.8 25.8 25.2 25.8 19.2C25.8 13.8 20.4 12.6 18 15.6Z" fill="white"/>
<path id="Vector_3" d="M14.1 20.64C14.8953 20.64 15.54 19.9953 15.54 19.2C15.54 18.4047 14.8953 17.76 14.1 17.76C13.3047 17.76 12.66 18.4047 12.66 19.2C12.66 19.9953 13.3047 20.64 14.1 20.64Z" fill="#17302B"/>
<path id="Vector_4" d="M21.9 20.64C22.6953 20.64 23.34 19.9953 23.34 19.2C23.34 18.4047 22.6953 17.76 21.9 17.76C21.1047 17.76 20.46 18.4047 20.46 19.2C20.46 19.9953 21.1047 20.64 21.9 20.64Z" fill="#17302B"/>
<path id="Vector_5" d="M15 21.9C16.2 20.7 19.8 20.7 21 21.9C20.1 24 15.9 24 15 21.9Z" fill="#FFB020"/>
<path id="Vector_6" d="M12 24C12.8284 24 13.5 23.3284 13.5 22.5C13.5 21.6716 12.8284 21 12 21C11.1716 21 10.5 21.6716 10.5 22.5C10.5 23.3284 11.1716 24 12 24Z" fill="#FAC9D6"/>
<path id="Vector_7" d="M24 24C24.8284 24 25.5 23.3284 25.5 22.5C25.5 21.6716 24.8284 21 24 21C23.1716 21 22.5 21.6716 22.5 22.5C22.5 23.3284 23.1716 24 24 24Z" fill="#FAC9D6"/>
</g>
</svg>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/avatars/avatar-rabbit.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="36" height="36" viewBox="0 0 36 36" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="Picture">
<rect width="36" height="36" rx="18" fill="#DCCFF8"/>
<path id="Vector" d="M13.2 17.7C15.0225 17.7 16.5 14.3421 16.5 10.2C16.5 6.05786 15.0225 2.7 13.2 2.7C11.3775 2.7 9.9 6.05786 9.9 10.2C9.9 14.3421 11.3775 17.7 13.2 17.7Z" fill="white"/>
<path id="Vector_2" d="M22.8 17.7C24.6225 17.7 26.1 14.3421 26.1 10.2C26.1 6.05786 24.6225 2.7 22.8 2.7C20.9775 2.7 19.5 6.05786 19.5 10.2C19.5 14.3421 20.9775 17.7 22.8 17.7Z" fill="white"/>
<path id="Vector_3" d="M13.2 15.9C14.0284 15.9 14.7 13.6167 14.7 10.8C14.7 7.98335 14.0284 5.7 13.2 5.7C12.3716 5.7 11.7 7.98335 11.7 10.8C11.7 13.6167 12.3716 15.9 13.2 15.9Z" fill="#F7A9BE"/>
<path id="Vector_4" d="M22.8 15.9C23.6284 15.9 24.3 13.6167 24.3 10.8C24.3 7.98335 23.6284 5.7 22.8 5.7C21.9716 5.7 21.3 7.98335 21.3 10.8C21.3 13.6167 21.9716 15.9 22.8 15.9Z" fill="#F7A9BE"/>
<path id="Vector_5" d="M18 30.6C23.3019 30.6 27.6 26.8392 27.6 22.2C27.6 17.5608 23.3019 13.8 18 13.8C12.6981 13.8 8.4 17.5608 8.4 22.2C8.4 26.8392 12.6981 30.6 18 30.6Z" fill="white"/>
<path id="Vector_6" d="M13.8 22.44C14.5953 22.44 15.24 21.7953 15.24 21C15.24 20.2047 14.5953 19.56 13.8 19.56C13.0047 19.56 12.36 20.2047 12.36 21C12.36 21.7953 13.0047 22.44 13.8 22.44Z" fill="#17302B"/>
<path id="Vector_7" d="M22.2 22.44C22.9953 22.44 23.64 21.7953 23.64 21C23.64 20.2047 22.9953 19.56 22.2 19.56C21.4047 19.56 20.76 20.2047 20.76 21C20.76 21.7953 21.4047 22.44 22.2 22.44Z" fill="#17302B"/>
<path id="Vector_8" d="M11.4 25.65C12.3113 25.65 13.05 24.9113 13.05 24C13.05 23.0887 12.3113 22.35 11.4 22.35C10.4887 22.35 9.75 23.0887 9.75 24C9.75 24.9113 10.4887 25.65 11.4 25.65Z" fill="#FAC9D6"/>
<path id="Vector_9" d="M24.6 25.65C25.5113 25.65 26.25 24.9113 26.25 24C26.25 23.0887 25.5113 22.35 24.6 22.35C23.6887 22.35 22.95 23.0887 22.95 24C22.95 24.9113 23.6887 25.65 24.6 25.65Z" fill="#FAC9D6"/>
<path id="Vector_10" d="M16.65 23.1H19.35L18 24.6L16.65 23.1Z" fill="#E8718D"/>
<path id="Vector_11" d="M16.2 25.2C17.1 26.4 18.9 26.4 19.8 25.2C20.25 25.65 20.1 26.1 19.8 26.25C18.9 27.6 17.1 27.6 16.2 26.25C15.9 26.1 15.75 25.65 16.2 25.2Z" fill="#17302B"/>
</g>
</svg>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/bow.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="28" height="24" viewBox="0 0 28 24" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="Bow">
<path id="Vector" d="M13 11L7 22L11 21L13 23.5L15 12L13 11Z" fill="#D43A33"/>
<path id="Vector_2" d="M15 11L21 22L17 21L15 23.5L13 12L15 11Z" fill="#D43A33"/>
<path id="Vector_3" d="M14 10C10.5 2 1.5 0 1 6.5C0.5 13 9.5 16 14 10Z" fill="#D43A33"/>
<path id="Vector_4" d="M14 10C17.5 2 26.5 0 27 6.5C27.5 13 18.5 16 14 10Z" fill="#D43A33"/>
<path id="Vector_5" d="M11 9C11 8.17157 11.6716 7.5 12.5 7.5H15.5C16.3284 7.5 17 8.17157 17 9V11.5C17 12.3284 16.3284 13 15.5 13H12.5C11.6716 13 11 12.3284 11 11.5V9Z" fill="#A82A25"/>
</g>
</svg>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/icon-bell.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="20" height="20" viewBox="0 0 20 20" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="icon/bell">
<path id="Vector" d="M8.55667 17.5C8.70295 17.7533 8.91335 17.9637 9.1667 18.11C9.42006 18.2563 9.70745 18.3333 10 18.3333C10.2925 18.3333 10.5799 18.2563 10.8333 18.11C11.0867 17.9637 11.297 17.7533 11.4433 17.5" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" stroke="#16312C"/>
<path id="Vector_2" d="M2.71833 12.7717C2.60947 12.891 2.53763 13.0394 2.51155 13.1988C2.48546 13.3582 2.50627 13.5217 2.57142 13.6695C2.63658 13.8173 2.74328 13.943 2.87855 14.0312C3.01381 14.1195 3.17182 14.1665 3.33333 14.1667H16.6667C16.8282 14.1667 16.9862 14.1199 17.1216 14.0318C17.2569 13.9437 17.3637 13.8181 17.4291 13.6704C17.4944 13.5227 17.5154 13.3592 17.4895 13.1998C17.4637 13.0404 17.392 12.892 17.2833 12.7725C16.175 11.63 15 10.4158 15 6.66667C15 5.34058 14.4732 4.06881 13.5355 3.13113C12.5979 2.19345 11.3261 1.66667 10 1.66667C8.67392 1.66667 7.40215 2.19345 6.46447 3.13113C5.52678 4.06881 5 5.34058 5 6.66667C5 10.4158 3.82417 11.63 2.71833 12.7717Z" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" stroke="#16312C"/>
</g>
</svg>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/icon-check.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="11.16" height="11.16" viewBox="0 0 11.16 11.16" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="icon/check">
<path id="Vector" d="M9.3 2.79L4.185 7.905L1.86 5.58" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" stroke="white"/>
</g>
</svg>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/icon-heart.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="20" height="20" viewBox="0 0 20 20" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="icon/heart">
<path id="Vector" d="M15.8333 11.6667C17.075 10.45 18.3333 8.99167 18.3333 7.08333C18.3333 5.86776 17.8504 4.70197 16.9909 3.84243C16.1314 2.98289 14.9656 2.5 13.75 2.5C12.2833 2.5 11.25 2.91667 10 4.16667C8.75 2.91667 7.71667 2.5 6.25 2.5C5.03442 2.5 3.86864 2.98289 3.00909 3.84243C2.14955 4.70197 1.66667 5.86776 1.66667 7.08333C1.66667 9 2.91667 10.4583 4.16667 11.6667L10 17.5L15.8333 11.6667Z" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" stroke="#16312C"/>
</g>
</svg>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/icon-logout.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="18" height="18" viewBox="0 0 18 18" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="icon/logout">
<path id="Vector" d="M6.75 15.75H3.75C3.35218 15.75 2.97064 15.592 2.68934 15.3107C2.40804 15.0294 2.25 14.6478 2.25 14.25V3.75C2.25 3.35218 2.40804 2.97064 2.68934 2.68934C2.97064 2.40804 3.35218 2.25 3.75 2.25H6.75" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" stroke="#546B65"/>
<path id="Vector_2" d="M12 12.75L15.75 9L12 5.25" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" stroke="#546B65"/>
<path id="Vector_3" d="M15.75 9H6.75" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" stroke="#546B65"/>
</g>
</svg>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/icon-pencil.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="18" height="18" viewBox="0 0 18 18" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="Icon" clip-path="url(#clip0_0_75)">
<path id="Vector" d="M12.75 2.25C12.941 2.02428 13.1773 1.84054 13.4438 1.71051C13.7102 1.58048 14.0011 1.507 14.2977 1.49476C14.5944 1.48252 14.8904 1.53179 15.1668 1.63942C15.4432 1.74705 15.694 1.91068 15.9032 2.11989C16.1124 2.3291 16.2755 2.5793 16.3819 2.85453C16.4883 3.12977 16.5359 3.424 16.5215 3.71848C16.507 4.01297 16.431 4.30124 16.2982 4.56492C16.1653 4.82861 15.9787 5.06193 15.75 5.25L5.625 15.375L1.5 16.5L2.625 12.375L12.75 2.25Z" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" stroke="#16312C"/>
</g>
<defs>
<clipPath id="clip0_0_75">
<rect width="18" height="18" fill="white"/>
</clipPath>
</defs>
</svg>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/icon-play.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="34" height="34" viewBox="0 0 34 34" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="icon/play">
<path id="Vector" d="M8.5 4.25L28.3333 17L8.5 29.75V4.25Z" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" stroke="#0E6B57"/>
</g>
</svg>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/icon-retry.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="24" height="24" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="icon/retry">
<path id="Vector" d="M3 12C3 13.78 3.52784 15.5201 4.51677 17.0001C5.50571 18.4802 6.91131 19.6337 8.55585 20.3149C10.2004 20.9961 12.01 21.1743 13.7558 20.8271C15.5016 20.4798 17.1053 19.6226 18.364 18.364C19.6226 17.1053 20.4798 15.5016 20.8271 13.7558C21.1743 12.01 20.9961 10.2004 20.3149 8.55585C19.6337 6.91131 18.4802 5.50571 17.0001 4.51677C15.5201 3.52784 13.78 3 12 3C9.48395 3.00947 7.06897 3.99122 5.26 5.74L3 8" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" stroke="#16312C"/>
<path id="Vector_2" d="M3 3V8H8" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" stroke="#16312C"/>
</g>
</svg>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/images/icon-user-plus.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="20" height="20" viewBox="0 0 20 20" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="icon/user-plus">
<path id="Vector" d="M13.3333 17.5V15.8333C13.3333 14.9493 12.9821 14.1014 12.357 13.4763C11.7319 12.8512 10.8841 12.5 10 12.5H5C4.11595 12.5 3.2681 12.8512 2.64298 13.4763C2.01786 14.1014 1.66667 14.9493 1.66667 15.8333V17.5" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" stroke="#16312C"/>
<path id="Vector_2" d="M4.16667 5.83333C4.16667 6.71739 4.51786 7.56523 5.14298 8.19036C5.7681 8.81548 6.61594 9.16667 7.5 9.16667C8.38405 9.16667 9.2319 8.81548 9.85702 8.19036C10.4821 7.56523 10.8333 6.71739 10.8333 5.83333C10.8333 4.94928 10.4821 4.10143 9.85702 3.47631C9.2319 2.85119 8.38405 2.5 7.5 2.5C6.61594 2.5 5.7681 2.85119 5.14298 3.47631C4.51786 4.10143 4.16667 4.94928 4.16667 5.83333Z" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" stroke="#16312C"/>
<path id="Vector_3" d="M15.8333 6.66667V11.6667" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" stroke="#16312C"/>
<path id="Vector_4" d="M18.3333 9.16667H13.3333" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" stroke="#16312C"/>
</g>
</svg>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/videos/.gitkeep
````

````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/catalog/CatalogActions.java
````java
package com.mycompany.iwishserver.catalog;

public final class CatalogActions {
    public static final String CATALOG_LIST = "CATALOG_LIST";
    public static final String CATALOG_GET = "CATALOG_GET";
    public static final String CATALOG_ADD = "CATALOG_ADD";
    public static final String CATALOG_UPDATE = "CATALOG_UPDATE";
    public static final String CATALOG_DELETE = "CATALOG_DELETE";
    public static final String CATALOG_PICTURE = "CATALOG_PICTURE";

    private CatalogActions() {
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/catalog/CatalogPictureService.java
````java
package com.mycompany.iwishserver.catalog;

import com.mycompany.iwishserver.db.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author MARINA
 */
public class CatalogPictureService {

    public static void save(long itemId, byte[] data) {
        String sql = "INSERT INTO catalog_picture (item_id, data) VALUES (?, ?) "
                + "ON DUPLICATE KEY UPDATE data = VALUES(data)";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, itemId);
            ps.setBytes(2, data);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Could not save picture: " + e.getMessage(), e);
        }
    }

    public static byte[] get(long itemId) {
        String sql = "SELECT data FROM catalog_picture WHERE item_id = ?";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, itemId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getBytes("data") : null;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load picture: " + e.getMessage(), e);
        }
    }

    public static void delete(long itemId) {
        String sql = "DELETE FROM catalog_picture WHERE item_id = ?";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, itemId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Could not delete picture: " + e.getMessage(), e);
        }
    }
    
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/catalog/CatalogService.java
````java
package com.mycompany.iwishserver.catalog;

import com.mycompany.common.model.CatalogItemDto;
import com.mycompany.iwishserver.db.Database;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CatalogService {

    private static final String SELECT_COLUMNS
            = "SELECT item_id, name, description, category, price, image FROM catalog_item";

    private List<CatalogItemDto> query(String sql, Object... params) {
        List<CatalogItemDto> items = new ArrayList<>();
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    items.add(new CatalogItemDto(
                            rs.getLong("item_id"),
                            rs.getString("name"),
                            rs.getString("description"),
                            rs.getString("category"),
                            rs.getBigDecimal("price"),
                            rs.getString("image")));
                }
            }
            return items;
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load catalog: " + e.getMessage(), e);
        }
    }

    public List<CatalogItemDto> findAll() {
        return query(SELECT_COLUMNS + " ORDER BY item_id");
    }
    
        public List<CatalogItemDto> search(String text) {
        String like = "%" + (text == null ? "" : text.trim()) + "%";
        String sql = SELECT_COLUMNS
                + " WHERE name LIKE ? OR category LIKE ?"
                + " ORDER BY item_id";
        return query(sql, like, like);
    }

    public String list() {
        return "";
    }

    public String get(long itemId) {
        return "";
    }

        public CatalogItemDto add(String name, String description, String category, String price, String image) {
        String sql = "INSERT INTO catalog_item (name, description, category, price, image) VALUES (?, ?, ?, ?, ?)";
        BigDecimal amount = new BigDecimal(price.trim());
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }
        String cleanName = name.trim();
        String cleanDesc = description == null || description.isBlank() ? null : description.trim();
        String cleanCat = category == null || category.isBlank() ? null : category.trim();
        String cleanImage = image == null || image.isBlank() ? null : image.trim();

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, cleanName);
            ps.setString(2, cleanDesc);
            ps.setString(3, cleanCat);
            ps.setBigDecimal(4, amount);
            ps.setString(5, cleanImage);
            ps.executeUpdate();

            long id;
            try (ResultSet keys = ps.getGeneratedKeys()) {
                id = keys.next() ? keys.getLong(1) : 0L;
            }
            return new CatalogItemDto(id, cleanName, cleanDesc, cleanCat, amount, cleanImage);
        } catch (SQLException e) {
            throw new IllegalStateException("Could not add catalog item: " + e.getMessage(), e);
        }
    }

    public void update(long itemId, String name, String description, String category, String price, String image) {
    }

    public void setHidden(long itemId, boolean hidden) {
        String sql = "UPDATE catalog_item SET is_hidden = ? WHERE item_id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, hidden);
            ps.setLong(2, itemId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Could not change visibility: " + e.getMessage(), e);
        }
    }

    public Set<Long> hiddenIds() {
        Set<Long> ids = new HashSet<>();
        String sql = "SELECT item_id FROM catalog_item WHERE is_hidden = TRUE";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ids.add(rs.getLong("item_id"));
            }
            return ids;
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load hidden ids: " + e.getMessage(), e);
        }
    }

    public void delete(long itemId) {
        String sql = "DELETE FROM catalog_item WHERE item_id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, itemId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Could not delete catalog item: " + e.getMessage(), e);
        }
        
        
    }
    
        public List<CatalogItemDto> findVisible(String text) {
        String like = "%" + (text == null ? "" : text.trim()) + "%";
        String sql = SELECT_COLUMNS
                + " WHERE is_hidden = FALSE AND (name LIKE ? OR category LIKE ?)"
                + " ORDER BY item_id";
        return query(sql, like, like);
    }

}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/contribution/CancelResult.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.contribution;

import java.math.BigDecimal;

/**
 *
 * @author mbp
 */
public record CancelResult(
        boolean ok,
        String errorCode,
        String message,
        int refundedCount,
        BigDecimal refundedAmount
) {

    public static CancelResult success(int refundedCount, BigDecimal refundedAmount) {
        return new CancelResult(true, null, null, refundedCount, refundedAmount);
    }

    public static CancelResult failure(String errorCode, String message) {
        return new CancelResult(false, errorCode, message, 0, BigDecimal.ZERO.setScale(2));
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/contribution/ContributionActions.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.contribution;

/**
 *
 * @author mbp
 */
public final class ContributionActions {
    
    public static final String CONTRIBUTION_ADD = "CONTRIBUTION_ADD";
    
    private ContributionActions(){}

}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/contribution/ContributionCheck.java
````java
/*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.contribution;

import com.mycompany.iwishserver.db.Database;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.Callable;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/**
 *
 * @author mbp
 */
public class ContributionCheck {

    private static final String OWNER_EMAIL = "check-owner@iwish.test";
    private static final String USER_A_EMAIL = "check-a@iwish.test";
    private static final String USER_B_EMAIL = "check-b@iwish.test";
    private static final String USER_C_EMAIL = "check-c@iwish.test";
    private static final String CATALOG_ITEM_NAME = "Check item";

    private static int failures = 0;

    public static void main(String[] args) throws Exception {
        ContributionService service = new ContributionService();

        Database.start();
        try {
            cleanup();

            long ownerId = insertUser(OWNER_EMAIL, "check_owner");
            long userAId = insertUser(USER_A_EMAIL, "check_a");
            long userBId = insertUser(USER_B_EMAIL, "check_b");
            long userCId = insertUser(USER_C_EMAIL, "check_c");

            long catalogItemId = insertCatalogItem(CATALOG_ITEM_NAME, new BigDecimal("1000.00"));
            long wishListId = insertWishList(ownerId, "Check List");

            long wi1 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));
            long wi2 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));
            long wi3 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));
            long wi4 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));
            long wi5 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));
            long wi6 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));
            long wi7 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));

            String validKey = UUID.randomUUID().toString();
            checkError("contributorId=0", service.contribute(0, wi1, "10.00", validKey), "UNAUTHENTICATED");
            checkError("wishItemId=0", service.contribute(userAId, 0, "10.00", validKey), "VALIDATION");
            checkError("key empty", service.contribute(userAId, wi1, "10.00", ""), "VALIDATION");
            checkError("key null", service.contribute(userAId, wi1, "10.00", null), "VALIDATION");
            checkError("key invalid", service.contribute(userAId, wi1, "10.00", "1-1-1-1-1"), "VALIDATION");
            checkError("amount empty", service.contribute(userAId, wi1, "", validKey), "VALIDATION");
            checkError("amount 0", service.contribute(userAId, wi1, "0", validKey), "VALIDATION");
            checkError("amount -5", service.contribute(userAId, wi1, "-5", validKey), "VALIDATION");
            checkError("amount 1.234", service.contribute(userAId, wi1, "1.234", validKey), "VALIDATION");
            checkError("amount 1E+2", service.contribute(userAId, wi1, "1E+2", validKey), "VALIDATION");
            checkError("amount abc", service.contribute(userAId, wi1, "abc", validKey), "VALIDATION");

            checkError("wishItemId=999999999",
                    service.contribute(userAId, 999999999L, "10.00", UUID.randomUUID().toString()), "NOT_FOUND");

            checkError("owner contributes to WI1",
                    service.contribute(ownerId, wi1, "100.00", UUID.randomUUID().toString()), "CONFLICT");

            String k1 = UUID.randomUUID().toString();
            ContributionResult r4 = service.contribute(userAId, wi1, "200.00", k1);
            check("4. A 200 on WI1 ok & amounts",
                    r4.ok()
                    && eq(r4.raised(), "200.00")
                    && eq(r4.remaining(), "800.00")
                    && !r4.completed());
            check("4. DB has 1 ACTIVE row on WI1", countContributions(wi1, "ACTIVE") == 1);

            ContributionResult r5 = service.contribute(userAId, wi1, "200.00", k1);
            check("5. Replay K1 ok & same amounts",
                    r5.ok()
                    && eq(r5.raised(), "200.00")
                    && eq(r5.remaining(), "800.00")
                    && !r5.completed());
            check("5. DB still has 1 row on WI1", countContributions(wi1, "ACTIVE") == 1);

            String k2 = UUID.randomUUID().toString();
            checkError("6. B 900 exceeds remaining",
                    service.contribute(userBId, wi1, "900.00", k2), "AMOUNT_EXCEEDS_REMAINING");
            check("6. DB still has 1 row on WI1", countContributions(wi1, "ACTIVE") == 1);

            String k3 = UUID.randomUUID().toString();
            ContributionResult r7 = service.contribute(userBId, wi1, "800.00", k3);
            check("7. B 800 completes WI1",
                    r7.ok()
                    && eq(r7.raised(), "1000.00")
                    && eq(r7.remaining(), "0.00")
                    && r7.completed());
            check("7. DB WI1 status=COMPLETED & completed_at not null", isWishCompleted(wi1));
            check("7. DB WI1 GIFT_RECEIVED for owner = 1",
                    countNotifications(wi1, "GIFT_RECEIVED", ownerId) == 1);
            check("7. DB WI1 GIFT_FUNDED total = 2 (A and B)",
                    countNotifications(wi1, "GIFT_FUNDED", userAId) == 1
                    && countNotifications(wi1, "GIFT_FUNDED", userBId) == 1
                    && countNotifications(wi1, "GIFT_FUNDED", null) == 2);
            check("7. DB WI1 GIFT_CONTRIBUTED = 1 for A only (A paid before B)",
                    countNotifications(wi1, "GIFT_CONTRIBUTED", userAId) == 1
                    && countNotifications(wi1, "GIFT_CONTRIBUTED", userBId) == 0
                    && countNotifications(wi1, "GIFT_CONTRIBUTED", ownerId) == 0
                    && countNotifications(wi1, "GIFT_CONTRIBUTED", null) == 1);
            check("7. DB WI1 total notifications = 4",
                    countNotifications(wi1, null, null) == 4);

            checkError("8a. A 10 new key after completion",
                    service.contribute(userAId, wi1, "10.00", UUID.randomUUID().toString()), "CONFLICT");
            ContributionResult r8b = service.contribute(userBId, wi1, "800.00", k3);
            check("8b. Replay B K3 after completion ok & completed=true",
                    r8b.ok()
                    && eq(r8b.raised(), "1000.00")
                    && eq(r8b.remaining(), "0.00")
                    && r8b.completed());
            check("8b. DB WI1 notifications unchanged (no duplicates)",
                    countNotifications(wi1, "GIFT_RECEIVED", ownerId) == 1
                    && countNotifications(wi1, "GIFT_FUNDED", null) == 2
                    && countNotifications(wi1, "GIFT_CONTRIBUTED", null) == 1
                    && countNotifications(wi1, null, null) == 4);
            ContributionResult[] r9 = runConcurrent(
                    () -> service.contribute(userAId, wi2, "800.00", UUID.randomUUID().toString()),
                    () -> service.contribute(userBId, wi2, "800.00", UUID.randomUUID().toString())
            );
            int ok9 = (r9[0].ok() ? 1 : 0) + (r9[1].ok() ? 1 : 0);
            int exceeds9 = ("AMOUNT_EXCEEDS_REMAINING".equals(r9[0].errorCode()) ? 1 : 0)
                    + ("AMOUNT_EXCEEDS_REMAINING".equals(r9[1].errorCode()) ? 1 : 0);
            check("9. Concurrency WI2: 1 ok & 1 AMOUNT_EXCEEDS_REMAINING", ok9 == 1 && exceeds9 == 1);
            check("9. DB WI2 raised=800, 1 row, status=ACTIVE",
                    eq(sumActive(wi2), "800.00")
                    && countContributions(wi2, "ACTIVE") == 1
                    && "ACTIVE".equals(getWishStatus(wi2)));

            String k4 = UUID.randomUUID().toString();
            ContributionResult[] r10 = runConcurrent(
                    () -> service.contribute(userAId, wi3, "800.00", k4),
                    () -> service.contribute(userAId, wi3, "800.00", k4)
            );
            check("10. Concurrency WI3 same key: both ok, raised=800, remaining=200, completed=false",
                    r10[0].ok() && r10[1].ok()
                    && eq(r10[0].raised(), "800.00") && eq(r10[1].raised(), "800.00")
                    && eq(r10[0].remaining(), "200.00") && eq(r10[1].remaining(), "200.00")
                    && !r10[0].completed() && !r10[1].completed());
            check("10. DB WI3 has 1 row for K4", countContributions(wi3, "ACTIVE") == 1);

            ContributionResult[] r11 = runConcurrent(
                    () -> service.contribute(userAId, wi4, "500.00", UUID.randomUUID().toString()),
                    () -> service.contribute(userBId, wi4, "500.00", UUID.randomUUID().toString())
            );
            int completedTrue11 = (r11[0].completed() ? 1 : 0) + (r11[1].completed() ? 1 : 0);
            int completedFalse11 = (!r11[0].completed() ? 1 : 0) + (!r11[1].completed() ? 1 : 0);
            check("11. Concurrency WI4: both ok, one completed=false & one completed=true",
                    r11[0].ok() && r11[1].ok() && completedTrue11 == 1 && completedFalse11 == 1);
            check("11. DB WI4 status=COMPLETED & total=1000.00",
                    isWishCompleted(wi4) && eq(sumActive(wi4), "1000.00"));
            int received11 = countNotifications(wi4, "GIFT_RECEIVED", ownerId);
            int funded11 = countNotifications(wi4, "GIFT_FUNDED", null);
            check("11. DB WI4 GIFT_RECEIVED = 1 & GIFT_FUNDED = 2",
                    received11 == 1 && funded11 == 2);
            check("11. DB WI4 GIFT_CONTRIBUTED = 1 (to the contributor who paid first)",
                    countNotifications(wi4, "GIFT_CONTRIBUTED", null) == 1);
            checkError("12. cancel requesterId=0", service.cancelWishItem(0, wi5), "UNAUTHENTICATED");
            checkError("12. cancel wishItemId=0", service.cancelWishItem(ownerId, 0), "VALIDATION");
            checkError("12. cancel non-existent", service.cancelWishItem(ownerId, 999999999L), "NOT_FOUND");

            checkError("13. non-owner cannot cancel WI5", service.cancelWishItem(userAId, wi5), "CONFLICT");

            service.contribute(userAId, wi5, "200.00", UUID.randomUUID().toString());
            service.contribute(userBId, wi5, "300.00", UUID.randomUUID().toString());
            CancelResult r14 = service.cancelWishItem(ownerId, wi5);
            check("14. owner cancel WI5 ok & refunded 2 / 500.00",
                    r14.ok()
                    && r14.refundedCount() == 2
                    && eq(r14.refundedAmount(), "500.00"));
            check("14. DB WI5 status=CANCELLED, 0 ACTIVE, 2 REFUNDED, 2 CONTRIBUTION_REFUNDED",
                    "CANCELLED".equals(getWishStatus(wi5))
                    && countContributions(wi5, "ACTIVE") == 0
                    && countContributions(wi5, "REFUNDED") == 2
                    && countNotifications(wi5, "CONTRIBUTION_REFUNDED", userAId) == 1
                    && countNotifications(wi5, "CONTRIBUTION_REFUNDED", userBId) == 1);
            check("14. DB WI5 GIFT_CONTRIBUTED = 1 for A (from B)",
                    countNotifications(wi5, "GIFT_CONTRIBUTED", userAId) == 1
                    && countNotifications(wi5, "GIFT_CONTRIBUTED", userBId) == 0);

            checkError("15. cancel WI5 again (already cancelled)", service.cancelWishItem(ownerId, wi5), "CONFLICT");

            checkError("16. contribute to cancelled WI5",
                    service.contribute(userAId, wi5, "10.00", UUID.randomUUID().toString()), "CONFLICT");

            checkError("17. cancel completed WI1", service.cancelWishItem(ownerId, wi1), "CONFLICT");
            check("17. DB WI1 still COMPLETED", "COMPLETED".equals(getWishStatus(wi1)));

            Object[] r18 = runBoth(
                    () -> service.cancelWishItem(ownerId, wi7),
                    () -> service.contribute(userAId, wi7, "250.00", UUID.randomUUID().toString())
            );
            CancelResult c18 = (CancelResult) r18[0];
            ContributionResult add18 = (ContributionResult) r18[1];
            boolean dbConsistent18 = "CANCELLED".equals(getWishStatus(wi7))
                    && countContributions(wi7, "ACTIVE") == 0
                    && ((add18.ok()
                    && countContributions(wi7, "REFUNDED") == 1
                    && c18.refundedCount() == 1
                    && eq(c18.refundedAmount(), "250.00")
                    && countNotifications(wi7, "CONTRIBUTION_REFUNDED", userAId) == 1)
                    || (!add18.ok()
                    && "CONFLICT".equals(add18.errorCode())
                    && countContributions(wi7, "REFUNDED") == 0
                    && c18.refundedCount() == 0
                    && eq(c18.refundedAmount(), "0.00")
                    && countNotifications(wi7, "CONTRIBUTION_REFUNDED", userAId) == 0));
            check("18. Concurrency WI7 cancel vs contribute is consistent", c18.ok() && dbConsistent18);
            long wi8 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));
            ContributionHandler handler = new ContributionHandler();
            String key8a = UUID.randomUUID().toString();
            String key8b = UUID.randomUUID().toString();

            check("19. handler supports CONTRIBUTION_ADD only",
                    handler.supports("CONTRIBUTION_ADD") && !handler.supports("CONTRIBUTION_REMOVE"));
            check("19. handler unknown action",
                    "UNKNOWN_ACTION:NOPE".equals(handler.handle(userAId, "NOPE", "{}")));

            checkHandlerError("19. handler empty payload",
                    handler.handle(userAId, "CONTRIBUTION_ADD", ""), "VALIDATION");
            checkHandlerError("19. handler malformed JSON",
                    handler.handle(userAId, "CONTRIBUTION_ADD", "{bad"), "VALIDATION");
            checkHandlerError("19. handler JSON array",
                    handler.handle(userAId, "CONTRIBUTION_ADD", "[]"), "VALIDATION");
            checkHandlerError("19. handler empty object",
                    handler.handle(userAId, "CONTRIBUTION_ADD", "{}"), "VALIDATION");
            checkHandlerError("19. handler wishItemId text",
                    handler.handle(userAId, "CONTRIBUTION_ADD",
                            "{\"wishItemId\":\"abc\",\"amount\":\"10.00\",\"requestKey\":\"" + key8a + "\"}"),
                    "VALIDATION");
            checkHandlerError("19. handler wishItemId decimal",
                    handler.handle(userAId, "CONTRIBUTION_ADD",
                            "{\"wishItemId\":1.5,\"amount\":\"10.00\",\"requestKey\":\"" + key8a + "\"}"),
                    "VALIDATION");
            checkHandlerError("19. handler wishItemId boolean",
                    handler.handle(userAId, "CONTRIBUTION_ADD",
                            "{\"wishItemId\":true,\"amount\":\"10.00\",\"requestKey\":\"" + key8a + "\"}"),
                    "VALIDATION");
            checkHandlerError("19. handler amount invalid",
                    handler.handle(userAId, "CONTRIBUTION_ADD", contributionPayload(wi8, "abc", key8a)),
                    "VALIDATION");
            checkHandlerError("19. handler requestKey invalid",
                    handler.handle(userAId, "CONTRIBUTION_ADD", contributionPayload(wi8, "10.00", "bad")),
                    "VALIDATION");
            checkHandlerError("19. handler missing requestKey",
                    handler.handle(userAId, "CONTRIBUTION_ADD",
                            "{\"wishItemId\":" + wi8 + ",\"amount\":\"10.00\"}"),
                    "VALIDATION");
            checkHandlerError("19. handler unauthenticated",
                    handler.handle(0, "CONTRIBUTION_ADD", contributionPayload(wi8, "10.00", key8a)),
                    "UNAUTHENTICATED");
            checkHandlerError("19. handler missing wish item",
                    handler.handle(userAId, "CONTRIBUTION_ADD", contributionPayload(999999999L, "10.00", key8a)),
                    "NOT_FOUND");
            checkHandlerError("19. handler owner contributes",
                    handler.handle(ownerId, "CONTRIBUTION_ADD", contributionPayload(wi8, "10.00", key8a)),
                    "CONFLICT");
            checkHandlerError("19. handler exceeds remaining",
                    handler.handle(userAId, "CONTRIBUTION_ADD", contributionPayload(wi8, "1500.00", key8a)),
                    "AMOUNT_EXCEEDS_REMAINING");
            check("19. DB WI8 no contributions after invalid attempts",
                    countContributions(wi8, "ACTIVE") == 0);

            JsonObject h1 = parseJson(handler.handle(userAId, "CONTRIBUTION_ADD",
                    contributionPayload(wi8, "300.00", key8a)));
            check("19. handler A 300 on WI8 ok",
                    h1.get("ok").getAsBoolean()
                    && "300.00".equals(h1.get("raised").getAsString())
                    && "700.00".equals(h1.get("remaining").getAsString())
                    && !h1.get("completed").getAsBoolean());

            JsonObject h2 = parseJson(handler.handle(userAId, "CONTRIBUTION_ADD",
                    contributionPayload(wi8, "300.00", key8a)));
            check("19. handler replay K8a ok & same amounts",
                    h2.get("ok").getAsBoolean()
                    && "300.00".equals(h2.get("raised").getAsString())
                    && "700.00".equals(h2.get("remaining").getAsString())
                    && !h2.get("completed").getAsBoolean()
                    && countContributions(wi8, "ACTIVE") == 1);

            JsonObject h3 = parseJson(handler.handle(userBId, "CONTRIBUTION_ADD",
                    contributionPayload(wi8, "700.00", key8b)));
            check("19. handler B 700 completes WI8",
                    h3.get("ok").getAsBoolean()
                    && "1000.00".equals(h3.get("raised").getAsString())
                    && "0.00".equals(h3.get("remaining").getAsString())
                    && h3.get("completed").getAsBoolean()
                    && "COMPLETED".equals(getWishStatus(wi8)));

            checkHandlerError("19. handler new key after completion",
                    handler.handle(userAId, "CONTRIBUTION_ADD",
                            contributionPayload(wi8, "10.00", UUID.randomUUID().toString())),
                    "CONFLICT");

            JsonObject h4 = parseJson(handler.handle(userBId, "CONTRIBUTION_ADD",
                    contributionPayload(wi8, "700.00", key8b)));
            check("19. handler replay after completion ok & completed=true",
                    h4.get("ok").getAsBoolean()
                    && "1000.00".equals(h4.get("raised").getAsString())
                    && "0.00".equals(h4.get("remaining").getAsString())
                    && h4.get("completed").getAsBoolean());

            check("19. DB WI8 notifications GIFT_FUNDED=2 & GIFT_RECEIVED=1",
                    countNotifications(wi8, "GIFT_FUNDED", null) == 2
                    && countNotifications(wi8, "GIFT_RECEIVED", ownerId) == 1);
            check("19. DB WI8 GIFT_CONTRIBUTED = 1 for A (from B)",
                    countNotifications(wi8, "GIFT_CONTRIBUTED", userAId) == 1
                    && countNotifications(wi8, "GIFT_CONTRIBUTED", userBId) == 0);

            long wi9 = insertWishItem(wishListId, catalogItemId, new BigDecimal("1000.00"));
            String key9a = UUID.randomUUID().toString();
            String key9b = UUID.randomUUID().toString();
            String key9c = UUID.randomUUID().toString();
            ContributionResult r9a = service.contribute(userAId, wi9, "100.00", key9a);
            check("20. WI9 A 100 ok", r9a.ok() && !r9a.completed());
            check("20. WI9 first contributor gets no GIFT_CONTRIBUTED",
                    countNotifications(wi9, "GIFT_CONTRIBUTED", null) == 0);
            ContributionResult r9a2 = service.contribute(userAId, wi9, "100.00", UUID.randomUUID().toString());
            check("20. WI9 A contributes again: still no GIFT_CONTRIBUTED",
                    r9a2.ok() && countNotifications(wi9, "GIFT_CONTRIBUTED", null) == 0);
            ContributionResult r9b = service.contribute(userBId, wi9, "100.00", key9b);
            check("20. WI9 B 100 notifies only A",
                    r9b.ok()
                    && countNotifications(wi9, "GIFT_CONTRIBUTED", userAId) == 1
                    && countNotifications(wi9, "GIFT_CONTRIBUTED", userBId) == 0
                    && countNotifications(wi9, "GIFT_CONTRIBUTED", userCId) == 0);
            ContributionResult r9c = service.contribute(userCId, wi9, "100.00", key9c);
            check("20. WI9 C 100 notifies A and B (not C or owner)",
                    r9c.ok()
                    && countNotifications(wi9, "GIFT_CONTRIBUTED", userAId) == 2
                    && countNotifications(wi9, "GIFT_CONTRIBUTED", userBId) == 1
                    && countNotifications(wi9, "GIFT_CONTRIBUTED", userCId) == 0
                    && countNotifications(wi9, "GIFT_CONTRIBUTED", ownerId) == 0
                    && countNotifications(wi9, "GIFT_CONTRIBUTED", null) == 3);
            check("20. WI9 GIFT_CONTRIBUTED actors: A from B and C, B from C",
                    countDistinctActors(wi9, "GIFT_CONTRIBUTED", userAId) == 2
                    && countDistinctActors(wi9, "GIFT_CONTRIBUTED", userBId) == 1
                    && countNotificationsFromActor(wi9, "GIFT_CONTRIBUTED", userBId, userCId) == 1
                    && countNotificationsFromActor(wi9, "GIFT_CONTRIBUTED", userAId, userBId) == 1
                    && countNotificationsFromActor(wi9, "GIFT_CONTRIBUTED", userAId, userCId) == 1);
            ContributionResult r9cReplay = service.contribute(userCId, wi9, "100.00", key9c);
            check("20. WI9 replay C key adds no notifications",
                    r9cReplay.ok()
                    && countNotifications(wi9, "GIFT_CONTRIBUTED", null) == 3);

        } finally {
            cleanup();
            Database.stop();
        }

        if (failures > 0) {
            System.out.println("FAILED: " + failures + " check(s) failed.");
            System.exit(1);
        } else {
            System.out.println("ALL CHECKS PASSED!");
        }
    }

    @FunctionalInterface
    private interface Task {

        ContributionResult run();
    }

    private static ContributionResult[] runConcurrent(Task t1, Task t2) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        CountDownLatch ready = new CountDownLatch(2);
        CountDownLatch go = new CountDownLatch(1);
        try {
            Future<ContributionResult> f1 = pool.submit(() -> {
                ready.countDown();
                go.await();
                return t1.run();
            });
            Future<ContributionResult> f2 = pool.submit(() -> {
                ready.countDown();
                go.await();
                return t2.run();
            });
            ready.await();
            go.countDown();
            return new ContributionResult[]{f1.get(), f2.get()};
        } finally {
            pool.shutdown();
        }
    }

    private static void check(String name, boolean passed) {
        if (passed) {
            System.out.println("[PASS] " + name);
        } else {
            failures++;
            System.out.println("[FAIL] " + name);
        }
    }

    private static void checkError(String name, ContributionResult result, String expectedCode) {
        boolean passed = !result.ok() && expectedCode.equals(result.errorCode());
        if (!passed) {
            System.out.println("  -> got ok=" + result.ok() + ", errorCode=" + result.errorCode()
                    + ", message=" + result.message());
        }
        check(name, passed);
    }

    private static boolean eq(BigDecimal actual, String expected) {
        return actual != null && actual.compareTo(new BigDecimal(expected)) == 0;
    }

    private static void cleanup() {
        try (Connection conn = Database.getConnection()) {
            String userEmails = "'" + OWNER_EMAIL + "','" + USER_A_EMAIL + "','"
                    + USER_B_EMAIL + "','" + USER_C_EMAIL + "'";

            try (Statement st = conn.createStatement()) {
                st.executeUpdate(
                        "DELETE FROM notification "
                        + "WHERE wish_item_id IN (SELECT wi.wish_item_id FROM wish_item wi "
                        + "                       JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                        + "                       JOIN user_app u ON u.user_id = wl.owner_id "
                        + "                       WHERE u.email IN (" + userEmails + ")) "
                        + "   OR recipient_id IN (SELECT user_id FROM user_app WHERE email IN (" + userEmails + ")) "
                        + "   OR actor_id     IN (SELECT user_id FROM user_app WHERE email IN (" + userEmails + "))"
                );

                st.executeUpdate(
                        "DELETE FROM contribution WHERE wish_item_id IN ("
                        + "SELECT wi.wish_item_id FROM wish_item wi "
                        + "JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                        + "JOIN user_app u ON u.user_id = wl.owner_id "
                        + "WHERE u.email IN (" + userEmails + "))"
                        + " OR contributor_id IN (SELECT user_id FROM user_app WHERE email IN (" + userEmails + "))"
                );
                st.executeUpdate(
                        "DELETE FROM wish_item WHERE wish_list_id IN ("
                        + "SELECT wl.wish_list_id FROM wish_list wl "
                        + "JOIN user_app u ON u.user_id = wl.owner_id "
                        + "WHERE u.email IN (" + userEmails + "))"
                );
                st.executeUpdate(
                        "DELETE FROM wish_list WHERE owner_id IN ("
                        + "SELECT user_id FROM user_app WHERE email IN (" + userEmails + "))"
                );
                st.executeUpdate(
                        "DELETE FROM catalog_item WHERE name = '" + CATALOG_ITEM_NAME + "'"
                );
                st.executeUpdate(
                        "DELETE FROM user_app WHERE email IN (" + userEmails + ")"
                );
            }
        } catch (SQLException e) {
            System.err.println("Cleanup error: " + e.getMessage());
        }
    }

    private static long insertUser(String email, String displayName) throws SQLException {
        String sql = "INSERT INTO user_app (email, password, display_name) VALUES (?, ?, ?)";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, email);
            ps.setString(2, "0".repeat(60));
            ps.setString(3, displayName);
            ps.executeUpdate();
            return readGeneratedId(ps);
        }
    }

    private static long insertCatalogItem(String name, BigDecimal price) throws SQLException {
        String sql = "INSERT INTO catalog_item (name, price) VALUES (?, ?)";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setBigDecimal(2, price);
            ps.executeUpdate();
            return readGeneratedId(ps);
        }
    }

    private static long insertWishList(long ownerId, String title) throws SQLException {
        String sql = "INSERT INTO wish_list (owner_id, title) VALUES (?, ?)";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, ownerId);
            ps.setString(2, title);
            ps.executeUpdate();
            return readGeneratedId(ps);
        }
    }

    private static long insertWishItem(long wishListId, long itemId, BigDecimal targetPrice) throws SQLException {
        String sql = "INSERT INTO wish_item (wish_list_id, item_id, target_price, status) "
                + "VALUES (?, ?, ?, 'ACTIVE')";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, wishListId);
            ps.setLong(2, itemId);
            ps.setBigDecimal(3, targetPrice);
            ps.executeUpdate();
            return readGeneratedId(ps);
        }
    }

    private static long readGeneratedId(PreparedStatement ps) throws SQLException {
        try (ResultSet rs = ps.getGeneratedKeys()) {
            if (rs.next()) {
                return rs.getLong(1);
            }
            throw new SQLException("No generated key returned.");
        }
    }

    private static int countContributions(long wishItemId, String status) throws SQLException {
        String sql = "SELECT COUNT(*) FROM contribution WHERE wish_item_id = ? AND status = ?";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            ps.setString(2, status);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    private static BigDecimal sumActive(long wishItemId) throws SQLException {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM contribution WHERE wish_item_id = ? AND status = 'ACTIVE'";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getBigDecimal(1) : BigDecimal.ZERO;
            }
        }
    }

    private static String getWishStatus(long wishItemId) throws SQLException {
        String sql = "SELECT status FROM wish_item WHERE wish_item_id = ?";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString("status") : null;
            }
        }
    }

    private static boolean isWishCompleted(long wishItemId) throws SQLException {
        String sql = "SELECT status, completed_at FROM wish_item WHERE wish_item_id = ?";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next()
                        && "COMPLETED".equals(rs.getString("status"))
                        && rs.getTimestamp("completed_at") != null;
            }
        }
    }

    private static int countNotifications(long wishItemId, String type, Long recipientId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM notification WHERE wish_item_id = ? "
                + (type != null ? "AND type = ? " : "")
                + (recipientId != null ? "AND recipient_id = ?" : "");
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            int idx = 1;
            ps.setLong(idx++, wishItemId);
            if (type != null) {
                ps.setString(idx++, type);
            }
            if (recipientId != null) {
                ps.setLong(idx, recipientId);
            }
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    private static int countDistinctActors(long wishItemId, String type, long recipientId) throws SQLException {
        String sql = "SELECT COUNT(DISTINCT actor_id) FROM notification "
                + "WHERE wish_item_id = ? AND type = ? AND recipient_id = ?";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            ps.setString(2, type);
            ps.setLong(3, recipientId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    private static int countNotificationsFromActor(long wishItemId, String type,
            long recipientId, long actorId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM notification "
                + "WHERE wish_item_id = ? AND type = ? AND recipient_id = ? AND actor_id = ?";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            ps.setString(2, type);
            ps.setLong(3, recipientId);
            ps.setLong(4, actorId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    private static void checkError(String name, CancelResult result, String expectedCode) {
        boolean passed = !result.ok() && expectedCode.equals(result.errorCode());
        if (!passed) {
            System.out.println("  -> got ok=" + result.ok() + ", errorCode=" + result.errorCode()
                    + ", message=" + result.message());
        }
        check(name, passed);
    }

    private static <A, B> Object[] runBoth(Callable<A> t1, Callable<B> t2) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        CountDownLatch ready = new CountDownLatch(2);
        CountDownLatch go = new CountDownLatch(1);
        try {
            Future<A> f1 = pool.submit(() -> {
                ready.countDown();
                go.await();
                return t1.call();
            });
            Future<B> f2 = pool.submit(() -> {
                ready.countDown();
                go.await();
                return t2.call();
            });
            ready.await();
            go.countDown();
            return new Object[]{f1.get(), f2.get()};
        } finally {
            pool.shutdown();
        }
    }

    private static JsonObject parseJson(String response) {
        return JsonParser.parseString(response).getAsJsonObject();
    }

    private static String contributionPayload(long wishItemId, String amount, String requestKey) {
        JsonObject payload = new JsonObject();
        payload.addProperty("wishItemId", wishItemId);
        payload.addProperty("amount", amount);
        payload.addProperty("requestKey", requestKey);
        return payload.toString();
    }

    private static void checkHandlerError(String name, String response, String expectedCode) {
        JsonObject out = parseJson(response);
        boolean passed = out.has("ok") && !out.get("ok").getAsBoolean()
                && out.has("errorCode") && expectedCode.equals(out.get("errorCode").getAsString());
        if (!passed) {
            System.out.println("  -> got " + response);
        }
        check(name, passed);
    }

}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/contribution/ContributionHandler.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.contribution;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.mycompany.iwishserver.RequestHandler;

/**
 *
 * @author mbp
 */
public class ContributionHandler implements RequestHandler {

    private final ContributionService service = new ContributionService();
    private final Gson gson = new Gson();

    @Override
    public boolean supports(String action) {
        return ContributionActions.CONTRIBUTION_ADD.equals(action);
    }

    @Override
    public String handle(long userId, String action, String payload) {
        if (!ContributionActions.CONTRIBUTION_ADD.equals(action)) {
            return "UNKNOWN_ACTION:" + action;
        }

        JsonObject data;
        try {
            JsonElement parsed = JsonParser.parseString(payload == null ? "" : payload);
            if (!parsed.isJsonObject()) {
                return errorJson("VALIDATION", "Payload must be a JSON object.");
            }
            data = parsed.getAsJsonObject();
        } catch (RuntimeException ex) {
            return errorJson("VALIDATION", "Payload must be valid JSON.");
        }

        String wishItemIdText = readString(data, "wishItemId");
        long wishItemId;
        try {
            wishItemId = Long.parseLong(wishItemIdText == null ? "" : wishItemIdText.trim());
        } catch (NumberFormatException ex) {
            return errorJson("VALIDATION", "wishItemId must be a positive number.");
        }

        String amountText = readString(data, "amount");
        String requestKeyText = readString(data, "requestKey");

        ContributionResult result = service.contribute(userId, wishItemId, amountText, requestKeyText);
        if (result.ok()) {
            return successJson(result);
        }
        return errorJson(result.errorCode(), result.message());
    }

    private static String readString(JsonObject data, String field) {
        JsonElement element = data.get(field);
        if (element == null || element.isJsonNull() || !element.isJsonPrimitive()) {
            return null;
        }
        JsonPrimitive primitive = element.getAsJsonPrimitive();
        if (primitive.isBoolean()) {
            return null;
        }
        return primitive.getAsString();
    }

    private String successJson(ContributionResult result) {
        JsonObject out = new JsonObject();
        out.addProperty("ok", true);
        out.addProperty("raised", result.raised().toPlainString());
        out.addProperty("remaining", result.remaining().toPlainString());
        out.addProperty("completed", result.completed());
        return gson.toJson(out);
    }

    private String errorJson(String errorCode, String message) {
        JsonObject out = new JsonObject();
        out.addProperty("ok", false);
        out.addProperty("errorCode", errorCode);
        out.addProperty("message", message == null ? "" : message);
        return gson.toJson(out);
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/contribution/ContributionResult.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.contribution;

import java.math.BigDecimal;

/**
 *
 * @author mbp
 */
public record ContributionResult(
        boolean ok,
        String errorCode,
        String message,
        BigDecimal raised,
        BigDecimal remaining,
        boolean completed
) {

    public static ContributionResult success(BigDecimal raised, BigDecimal remaining, boolean completed) {

        return new ContributionResult(true,null,null,raised, remaining, completed);
    }

    public static ContributionResult failure(String errorCode, String message) {
        return new ContributionResult(false, errorCode, message, null, null, false);
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/db/Database.java
````java
package com.mycompany.iwishserver.db;

import java.sql.Connection;
import java.sql.SQLException;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

/**
 * Process-wide MySQL connection pool built on HikariCP.
 *
 * <p>Call {@link #start()} once when the server starts and {@link #stop()}
 * when it shuts down. Code that needs a JDBC connection calls
 * {@link #getConnection()} and closes the returned connection (try-with-resources);
 * closing a pooled connection returns it to the pool instead of closing the
 * physical MySQL socket.</p>
 */
public final class Database {

    private static final String POOL_NAME = "iwish-pool";

    private static HikariDataSource dataSource;

    private Database() {
    }

    /** Creates the pool and opens the initial connections (fails fast if the DB is unreachable). */
    public static synchronized void start() {
        if (dataSource != null && !dataSource.isClosed()) {
            return;
        }
        DatabaseConfig config = DatabaseConfig.load();

        HikariConfig hikari = new HikariConfig();
        hikari.setPoolName(POOL_NAME);
        hikari.setJdbcUrl(config.url());
        hikari.setUsername(config.username());
        hikari.setPassword(config.password());
        hikari.setMaximumPoolSize(config.maximumPoolSize());
        hikari.setMinimumIdle(config.minimumIdle());
        hikari.setConnectionTimeout(config.connectionTimeoutMs());
        hikari.setIdleTimeout(config.idleTimeoutMs());
        hikari.setMaxLifetime(config.maxLifetimeMs());

        dataSource = new HikariDataSource(hikari);
    }


    public static synchronized void stop() {
        if (dataSource != null) {
            dataSource.close();
            dataSource = null;
        }
    }


    public static synchronized HikariDataSource getDataSource() {
        if (dataSource == null || dataSource.isClosed()) {
            throw new IllegalStateException("Database is not started. Call Database.start() first.");
        }
        return dataSource;
    }


    public static Connection getConnection() throws SQLException {
        return getDataSource().getConnection();
    }

    public static synchronized boolean isStarted() {
        return dataSource != null && !dataSource.isClosed();
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/db/DbConnectivityCheck.java
````java
package com.mycompany.iwishserver.db;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.zaxxer.hikari.HikariDataSource;
import com.zaxxer.hikari.HikariPoolMXBean;


public final class DbConnectivityCheck {

    private DbConnectivityCheck() {
    }

    public static void main(String[] args) {
        System.out.println("i-Wish database connectivity check");
        DatabaseConfig config = DatabaseConfig.load();
        System.out.println("  JDBC URL : " + config.url());
        System.out.println("  Username : " + config.username());
        System.out.println("  Password : " + (config.password().isEmpty() ? "(empty)" : "******"));

        try {
            Database.start();

            try (Connection connection = Database.getConnection()) {
                DatabaseMetaData meta = connection.getMetaData();
                System.out.println("  Driver   : " + meta.getDriverName() + " " + meta.getDriverVersion());
                System.out.println("  Server   : " + meta.getDatabaseProductName() + " "
                        + meta.getDatabaseProductVersion());
                System.out.println("  Database : " + connection.getCatalog());
                System.out.println("  Valid    : " + connection.isValid(2));

                try (PreparedStatement statement = connection.prepareStatement("SELECT 1");
                     ResultSet result = statement.executeQuery()) {
                    result.next();
                    System.out.println("  SELECT 1 : " + result.getInt(1));
                }

                try (PreparedStatement statement = connection.prepareStatement(
                        "SELECT COUNT(*) FROM contribution");
                     ResultSet result = statement.executeQuery()) {
                    result.next();
                    System.out.println("  contribution rows : " + result.getLong(1));
                }
            }

            HikariDataSource dataSource = Database.getDataSource();
            HikariPoolMXBean pool = dataSource.getHikariPoolMXBean();
            if (pool != null) {
                System.out.println("  Pool     : " + dataSource.getPoolName()
                        + " (active=" + pool.getActiveConnections()
                        + ", idle=" + pool.getIdleConnections()
                        + ", total=" + pool.getTotalConnections() + ")");
            }
            System.out.println("DB connectivity OK");
        } catch (Exception e) {
            System.err.println("DB connectivity FAILED: " + rootMessage(e));
            System.exit(1);
        } finally {
            Database.stop();
        }
    }

    private static String rootMessage(Throwable error) {
        Throwable current = error;
        while (current.getCause() != null) {
            current = current.getCause();
        }
        return current.getMessage() != null ? current.getMessage() : current.toString();
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/friend/FriendActions.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.FriendActions to edit this template
 */
package com.mycompany.iwishserver.friend;

/**
 *
 * @author ranamustafa
 */
public final class FriendActions {

    public static final String FRIEND_LIST = "FRIEND_LIST";
    public static final String FRIEND_REQUEST_LIST = "FRIEND_REQUEST_LIST";
    public static final String FRIEND_REQUEST_SEND = "FRIEND_REQUEST_SEND";
    public static final String FRIEND_REQUEST_RESPOND = "FRIEND_REQUEST_RESPOND";
    public static final String FRIEND_REMOVE = "FRIEND_REMOVE";
    public static final String FRIEND_SEARCH = "FRIEND_SEARCH";

    private FriendActions() {
    }

}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/friend/FriendTest.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.friend;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishserver.db.Database;
import com.mycompany.iwishserver.notification.NotificationActions;
import com.mycompany.iwishserver.notification.NotificationHandler;

/**
 *
 * @author ranamustafa
 */
public class FriendTest {

    
    
    
    private static final FriendHandler friends = new FriendHandler();
    private static final NotificationHandler notifications = new NotificationHandler();
    private static int failed = 0;

    public static void main(String[] args) {
        Database.start();

        // start clean: no friendship and no pending request between 1 and 2
        friend(1, FriendActions.FRIEND_REMOVE, "{\"userId\":2}");
        friend(2, FriendActions.FRIEND_REQUEST_RESPOND, "{\"userId\":1,\"accept\":false}");
        friend(1, FriendActions.FRIEND_REQUEST_RESPOND, "{\"userId\":2,\"accept\":false}");

        check("send request", friend(1, FriendActions.FRIEND_REQUEST_SEND, "{\"userId\":2}"), "OK");
        check("send again", friend(1, FriendActions.FRIEND_REQUEST_SEND, "{\"userId\":2}"), "ALREADY_EXISTS");
        check("send to myself", friend(1, FriendActions.FRIEND_REQUEST_SEND, "{\"userId\":1}"), "INVALID_INPUT");
        has("2 sees the request", friend(2, FriendActions.FRIEND_REQUEST_LIST, null), "1:");
        has("search shows SENT", friend(1, FriendActions.FRIEND_SEARCH, "{\"query\":\"\"}"), ":SENT");
        has("search shows RECEIVED", friend(2, FriendActions.FRIEND_SEARCH, "{\"query\":\"\"}"), ":RECEIVED");

        JsonObject request = newest(2);
        check("notification type", text(request, "type"), "FRIEND_REQUEST");
        check("notification actor", text(request, "actorId"), "1");
        check("buttons shown", text(request, "canRespond"), "true");

        int before = unread(2);
        long id = request.has("notificationId") ? request.get("notificationId").getAsLong() : 0;
        String payload = "{\"notificationId\":" + id + "}";
        check("mark read", notification(2, NotificationActions.NOTIFICATION_MARK_READ, payload), "OK");
        check("unread goes down", String.valueOf(unread(2)), String.valueOf(before - 1));
        check("mark someone else's", notification(1, NotificationActions.NOTIFICATION_MARK_READ, payload), "NOT_FOUND");

        check("accept", friend(2, FriendActions.FRIEND_REQUEST_RESPOND, "{\"userId\":1,\"accept\":true}"), "OK");
        check("buttons hidden", text(newest(2), "canRespond"), "false");
        check("1 is told", text(newest(1), "type"), "FRIEND_ACCEPTED");
        has("1 has friend 2", friend(1, FriendActions.FRIEND_LIST, null), "2:");

        check("remove", friend(1, FriendActions.FRIEND_REMOVE, "{\"userId\":2}"), "OK");
        check("remove again", friend(1, FriendActions.FRIEND_REMOVE, "{\"userId\":2}"), "NOT_FOUND");
        check("bad payload", friend(1, FriendActions.FRIEND_REMOVE, "hello"), "INVALID_INPUT");

        System.out.println(failed == 0 ? "ALL PASSED" : failed + " FAILED");
        Database.stop();
    }

    private static String friend(long userId, String action, String payload) {
        return friends.handle(userId, action, payload);
    }

    private static String notification(long userId, String action, String payload) {
        return notifications.handle(userId, action, payload);
    }

    private static int unread(long userId) {
        return Integer.parseInt(notification(userId, NotificationActions.NOTIFICATION_UNREAD_COUNT, null));
    }

    /** The newest notification of a user, or an empty object when there is none. */
    private static JsonObject newest(long userId) {
        String json = notification(userId, NotificationActions.NOTIFICATION_LIST, null);
        try {
            JsonArray list = JsonParser.parseString(json).getAsJsonArray();
            return list.isEmpty() ? new JsonObject() : list.get(0).getAsJsonObject();
        } catch (RuntimeException ex) {
            return new JsonObject();
        }
    }

    private static String text(JsonObject item, String key) {
        return item.has(key) ? item.get(key).getAsString() : "(missing " + key + ")";
    }

    private static void check(String name, String actual, String expected) {
        report(name, expected.equals(actual), actual);
    }

    private static void has(String name, String actual, String part) {
        report(name, actual != null && actual.contains(part), actual);
    }

    private static void report(String name, boolean ok, String actual) {
        if (!ok) {
            failed++;
        }
        System.out.println((ok ? "PASS  " : "FAIL  ") + name + (ok ? "" : "   -> got: " + actual));
    }

//    public static void main(String[] args) {
//        Database.start();
//        FriendService service = new FriendService();
////      test send friend request
////      System.out.println(service.sendRequest(1, 2)); 
////      System.out.println(service.sendRequest(2, 1));
//
////      test list friend request 
////      System.out.println("requests of 2: " + service.listRequests(2));
////      System.out.println("requests of 1: " + service.listRequests(1));
////      test respond to friend request
////      System.out.println(service.respondToRequest(2, 1, true));   
////      System.out.println(service.respondToRequest(2, 1, true));   
////      System.out.println("requests of 1: " + service.listRequests(1));
////      test friend lis 
////      System.out.println("friends of 1: " + service.listFriends(1));
////      System.out.println("friends of 2: " + service.listFriends(2));
////      test remove friends
////      System.out.println("friends of 1: " + service.listFriends(1));
////      System.out.println(service.removeFriend(1, 2));
////      System.out.println(service.removeFriend(1, 2));
////      System.out.println("friends of 1: " + service.listFriends(1));
//        FriendHandler handler = new FriendHandler();
//        System.out.println(handler.handle(1, FriendActions.FRIEND_REQUEST_SEND, "{\"userId\":2}"));
//        System.out.println(handler.handle(2, FriendActions.FRIEND_REQUEST_LIST, null));
//        System.out.println(handler.handle(2, FriendActions.FRIEND_REQUEST_RESPOND, "{\"userId\":1,\"accept\":true}"));
//        System.out.println(handler.handle(1, FriendActions.FRIEND_LIST, null));
//        System.out.println(handler.handle(1, FriendActions.FRIEND_REMOVE, "{\"userId\":2}"));
//        Database.stop();
//    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/notification/NotificationTest.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.notification;

import com.mycompany.common.model.NotificationType;
import com.mycompany.iwishserver.db.Database;

/**
 *
 * @author ranamustafa
 */
public class NotificationTest {

    public static void main(String[] args) {
        Database.start();
//        NotificationService service = new NotificationService();
//        System.out.println(service.countUnreadNotifications(1));
//        service.create(1, NotificationType.FRIEND_REQUEST, "ahmed sent you a friend request");
//        System.out.println(service.countUnreadNotifications(1));

//System.out.println(service.listNotifications(1));

//System.out.println(service.countUnreadNotifications(1));
//System.out.println(service.markRead(1, 1));    
//System.out.println(service.markRead(2, 1));    
//System.out.println(service.countUnreadNotifications(1));

// System.out.println(handler.handle(1, NotificationActions.NOTIFICATION_UNREAD_COUNT, null));
//        System.out.println(handler.handle(1, NotificationActions.NOTIFICATION_MARK_READ, "{\"notificationId\":8}"));
//        System.out.println(handler.handle(1, NotificationActions.NOTIFICATION_UNREAD_COUNT, null));

   NotificationHandler handler = new NotificationHandler();
        System.out.println(handler.handle(1, NotificationActions.NOTIFICATION_UNREAD_COUNT, null));
        System.out.println(handler.handle(1, NotificationActions.NOTIFICATION_MARK_READ, "{\"notificationId\":8}"));
        System.out.println(handler.handle(1, NotificationActions.NOTIFICATION_UNREAD_COUNT, null));
        Database.stop();
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/App.java
````java
package com.mycompany.iwishserver;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/com/mycompany/iwishserver/fxml/server.fxml"));
        Parent root = fxmlLoader.load();
        ServerController controller = fxmlLoader.getController();

        scene = new Scene(root, 1100, 760);
        stage.setScene(scene);
        scene.getStylesheets().add(
                App.class.getResource(
                        "/com/mycompany/iwishserver/css/style.css"
                ).toExternalForm()
        );
        stage.setOnCloseRequest(event -> controller.shutdown());
        stage.show();

    }
    
 

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource( "/com/mycompany/iwishserver/fxml/" + fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/Icons.java
````java
package com.mycompany.iwishserver;

import java.util.Map;

import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.SVGPath;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;

/** Line icons drawn in code (24 x 24 grid). Same idea as the client's Icons class. */
final class Icons {

    private static final Map<String, String> PATHS = Map.of(
            "play", "M7 4l13 8-13 8z",
            "stop", "M6 6h12v12H6z",
            "plus", "M12 5v14 M5 12h14");

    private Icons() {
    }

    static Node of(String name, double size, String colour) {
        SVGPath path = new SVGPath();
        path.setContent(PATHS.get(name));
        path.setFill(null);
        path.setStroke(Color.web(colour));
        path.setStrokeWidth(1.8);
        path.setStrokeLineCap(StrokeLineCap.ROUND);
        path.setStrokeLineJoin(StrokeLineJoin.ROUND);
        Rectangle box = new Rectangle(24, 24);
        box.setFill(Color.TRANSPARENT);
        Group inner = new Group(box, path);
        inner.setScaleX(size / 24.0);
        inner.setScaleY(size / 24.0);
        Group outer = new Group(inner);
        outer.setMouseTransparent(true);
        return outer;
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/RequestHandler.java
````java
package com.mycompany.iwishserver;

/**
 *
 * @author ranamustafa
 */
 public interface RequestHandler {
    boolean supports(String action);
    String handle(long userId, String action, String payload);
}
````

## File: IWishServer/src/main/java/module-info.java
````java
module com.mycompany.iwishserver {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.swing;
    requires com.github.weisj.jsvg;
    requires Common;   
    requires java.sql;
    requires com.zaxxer.hikari;
    requires mysql.connector.j;
    requires org.slf4j;
    requires org.slf4j.simple;
    requires com.google.gson;
    
    opens com.mycompany.iwishserver to javafx.fxml;
    exports com.mycompany.iwishserver;
}
````

## File: IWishServer/src/main/resources/com/mycompany/iwishserver/images/avatars/avatar-cat.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="36" height="36" viewBox="0 0 36 36" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="Picture">
<rect width="36" height="36" rx="18" fill="#FAC9D6"/>
<path id="Vector" d="M8.4 18L9 7.2L16.2 12L8.4 18Z" fill="#6B6F86"/>
<path id="Vector_2" d="M27.6 18L27 7.2L19.8 12L27.6 18Z" fill="#6B6F86"/>
<path id="Vector_3" d="M10.2 13.8L10.5 9.9L13.8 12.3L10.2 13.8Z" fill="#FAC9D6"/>
<path id="Vector_4" d="M25.8 13.8L25.5 9.9L22.2 12.3L25.8 13.8Z" fill="#FAC9D6"/>
<path id="Vector_5" d="M18 29.1C23.799 29.1 28.5 24.9362 28.5 19.8C28.5 14.6638 23.799 10.5 18 10.5C12.201 10.5 7.5 14.6638 7.5 19.8C7.5 24.9362 12.201 29.1 18 29.1Z" fill="#6B6F86"/>
<path id="Vector_6" d="M18 27C20.8167 27 23.1 25.3882 23.1 23.4C23.1 21.4118 20.8167 19.8 18 19.8C15.1833 19.8 12.9 21.4118 12.9 23.4C12.9 25.3882 15.1833 27 18 27Z" fill="white"/>
<path id="Vector_7" d="M13.5 20.1C14.3284 20.1 15 19.4284 15 18.6C15 17.7716 14.3284 17.1 13.5 17.1C12.6716 17.1 12 17.7716 12 18.6C12 19.4284 12.6716 20.1 13.5 20.1Z" fill="#17302B"/>
<path id="Vector_8" d="M22.5 20.1C23.3284 20.1 24 19.4284 24 18.6C24 17.7716 23.3284 17.1 22.5 17.1C21.6716 17.1 21 17.7716 21 18.6C21 19.4284 21.6716 20.1 22.5 20.1Z" fill="#17302B"/>
<path id="Vector_9" d="M16.5 21.3H19.5L18 23.1L16.5 21.3Z" fill="#E8718D"/>
<path id="Vector_10" d="M15.9 23.7C16.95 24.9 19.05 24.9 20.1 23.7C20.55 24.15 20.4 24.6 20.1 24.75C19.05 26.1 16.95 26.1 15.9 24.75C15.6 24.6 15.45 24.15 15.9 23.7Z" fill="#17302B"/>
</g>
</svg>
````

## File: IWishServer/src/main/resources/com/mycompany/iwishserver/images/avatars/avatar-fox.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="36" height="36" viewBox="0 0 36 36" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="Picture">
<rect width="36" height="36" rx="18" fill="#C4E3F7"/>
<path id="Vector" d="M7.8 18L8.1 6.6L16.2 12.6L7.8 18Z" fill="#E9762B"/>
<path id="Vector_2" d="M28.2 18L27.9 6.6L19.8 12.6L28.2 18Z" fill="#E9762B"/>
<path id="Vector_3" d="M9.9 13.8V9.9L13.2 12.6L9.9 13.8Z" fill="#17302B"/>
<path id="Vector_4" d="M26.1 13.8V9.9L22.8 12.6L26.1 13.8Z" fill="#17302B"/>
<path id="Vector_5" d="M7.2 17.4C7.2 13.2 12.6 11.4 18 11.4C23.4 11.4 28.8 13.2 28.8 17.4C28.8 22.2 21.6 29.4 18 29.4C14.4 29.4 7.2 22.2 7.2 17.4Z" fill="#E9762B"/>
<path id="Vector_6" d="M7.8 19.8C12 18.6 16.2 20.4 18 24.6C19.8 20.4 24 18.6 28.2 19.8C26.4 24 21 29.4 18 29.4C15 29.4 9.6 24 7.8 19.8Z" fill="white"/>
<path id="Vector_7" d="M13.2 19.44C13.9953 19.44 14.64 18.7953 14.64 18C14.64 17.2047 13.9953 16.56 13.2 16.56C12.4047 16.56 11.76 17.2047 11.76 18C11.76 18.7953 12.4047 19.44 13.2 19.44Z" fill="#17302B"/>
<path id="Vector_8" d="M22.8 19.44C23.5953 19.44 24.24 18.7953 24.24 18C24.24 17.2047 23.5953 16.56 22.8 16.56C22.0047 16.56 21.36 17.2047 21.36 18C21.36 18.7953 22.0047 19.44 22.8 19.44Z" fill="#17302B"/>
<path id="Vector_9" d="M18 27.9C18.9941 27.9 19.8 27.2284 19.8 26.4C19.8 25.5716 18.9941 24.9 18 24.9C17.0059 24.9 16.2 25.5716 16.2 26.4C16.2 27.2284 17.0059 27.9 18 27.9Z" fill="#17302B"/>
</g>
</svg>
````

## File: IWishServer/src/main/resources/com/mycompany/iwishserver/images/avatars/avatar-gift.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="120" height="120" viewBox="0 0 120 120" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="avatar/gift">
<rect width="120" height="120" rx="60" fill="#BFE6D3"/>
<path id="Vector" d="M83 60H37C34.2386 60 32 62.2386 32 65V91C32 93.7614 34.2386 96 37 96H83C85.7614 96 88 93.7614 88 91V65C88 62.2386 85.7614 60 83 60Z" fill="#0E6B57"/>
<path id="Vector_2" d="M89 46H31C28.2386 46 26 48.2386 26 51V59C26 61.7614 28.2386 64 31 64H89C91.7614 64 94 61.7614 94 59V51C94 48.2386 91.7614 46 89 46Z" fill="#148A70"/>
<path id="Vector_3" d="M67 46H53V96H67V46Z" fill="#FFC53D"/>
<path id="Vector_4" d="M60 46C52 24 30 22 32 36C33 45 48 47 60 46Z" fill="#FFC53D"/>
<path id="Vector_5" d="M60 46C68 24 90 22 88 36C87 45 72 47 60 46Z" fill="#FFC53D"/>
<path id="Vector_6" d="M60 51C63.3137 51 66 48.3137 66 45C66 41.6863 63.3137 39 60 39C56.6863 39 54 41.6863 54 45C54 48.3137 56.6863 51 60 51Z" fill="#E5A51E"/>
</g>
</svg>
````

## File: IWishServer/src/main/resources/com/mycompany/iwishserver/images/avatars/avatar-lion.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="36" height="36" viewBox="0 0 36 36" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="Picture">
<rect width="36" height="36" rx="18" fill="#FFE08A"/>
<path id="Vector" d="M27.3 23.4C29.6196 23.4 31.5 21.5196 31.5 19.2C31.5 16.8804 29.6196 15 27.3 15C24.9804 15 23.1 16.8804 23.1 19.2C23.1 21.5196 24.9804 23.4 27.3 23.4Z" fill="#B85A1C"/>
<path id="Vector_2" d="M25.53 28.86C27.8496 28.86 29.73 26.9796 29.73 24.66C29.73 22.3404 27.8496 20.46 25.53 20.46C23.2104 20.46 21.33 22.3404 21.33 24.66C21.33 26.9796 23.2104 28.86 25.53 28.86Z" fill="#B85A1C"/>
<path id="Vector_3" d="M20.88 32.25C23.1996 32.25 25.08 30.3696 25.08 28.05C25.08 25.7304 23.1996 23.85 20.88 23.85C18.5604 23.85 16.68 25.7304 16.68 28.05C16.68 30.3696 18.5604 32.25 20.88 32.25Z" fill="#B85A1C"/>
<path id="Vector_4" d="M15.12 32.25C17.4396 32.25 19.32 30.3696 19.32 28.05C19.32 25.7304 17.4396 23.85 15.12 23.85C12.8004 23.85 10.92 25.7304 10.92 28.05C10.92 30.3696 12.8004 32.25 15.12 32.25Z" fill="#B85A1C"/>
<path id="Vector_5" d="M10.47 28.86C12.7896 28.86 14.67 26.9796 14.67 24.66C14.67 22.3404 12.7896 20.46 10.47 20.46C8.1504 20.46 6.27 22.3404 6.27 24.66C6.27 26.9796 8.1504 28.86 10.47 28.86Z" fill="#B85A1C"/>
<path id="Vector_6" d="M8.7 23.4C11.0196 23.4 12.9 21.5196 12.9 19.2C12.9 16.8804 11.0196 15 8.7 15C6.3804 15 4.5 16.8804 4.5 19.2C4.5 21.5196 6.3804 23.4 8.7 23.4Z" fill="#B85A1C"/>
<path id="Vector_7" d="M10.47 17.94C12.7896 17.94 14.67 16.0596 14.67 13.74C14.67 11.4204 12.7896 9.54 10.47 9.54C8.1504 9.54 6.27 11.4204 6.27 13.74C6.27 16.0596 8.1504 17.94 10.47 17.94Z" fill="#B85A1C"/>
<path id="Vector_8" d="M15.12 14.55C17.4396 14.55 19.32 12.6696 19.32 10.35C19.32 8.0304 17.4396 6.15 15.12 6.15C12.8004 6.15 10.92 8.0304 10.92 10.35C10.92 12.6696 12.8004 14.55 15.12 14.55Z" fill="#B85A1C"/>
<path id="Vector_9" d="M20.88 14.55C23.1996 14.55 25.08 12.6696 25.08 10.35C25.08 8.0304 23.1996 6.15 20.88 6.15C18.5604 6.15 16.68 8.0304 16.68 10.35C16.68 12.6696 18.5604 14.55 20.88 14.55Z" fill="#B85A1C"/>
<path id="Vector_10" d="M25.53 17.94C27.8496 17.94 29.73 16.0596 29.73 13.74C29.73 11.4204 27.8496 9.54 25.53 9.54C23.2104 9.54 21.33 11.4204 21.33 13.74C21.33 16.0596 23.2104 17.94 25.53 17.94Z" fill="#B85A1C"/>
<path id="Vector_11" d="M18 28.8C23.3019 28.8 27.6 24.5019 27.6 19.2C27.6 13.8981 23.3019 9.6 18 9.6C12.6981 9.6 8.4 13.8981 8.4 19.2C8.4 24.5019 12.6981 28.8 18 28.8Z" fill="#B85A1C"/>
<path id="Vector_12" d="M11.4 15C12.7255 15 13.8 13.9255 13.8 12.6C13.8 11.2745 12.7255 10.2 11.4 10.2C10.0745 10.2 9 11.2745 9 12.6C9 13.9255 10.0745 15 11.4 15Z" fill="#F4A63A"/>
<path id="Vector_13" d="M24.6 15C25.9255 15 27 13.9255 27 12.6C27 11.2745 25.9255 10.2 24.6 10.2C23.2745 10.2 22.2 11.2745 22.2 12.6C22.2 13.9255 23.2745 15 24.6 15Z" fill="#F4A63A"/>
<path id="Vector_14" d="M18 28.2C22.6392 28.2 26.4 24.4392 26.4 19.8C26.4 15.1608 22.6392 11.4 18 11.4C13.3608 11.4 9.6 15.1608 9.6 19.8C9.6 24.4392 13.3608 28.2 18 28.2Z" fill="#F4A63A"/>
<path id="Vector_15" d="M18 26.4C20.3196 26.4 22.2 25.0569 22.2 23.4C22.2 21.7431 20.3196 20.4 18 20.4C15.6804 20.4 13.8 21.7431 13.8 23.4C13.8 25.0569 15.6804 26.4 18 26.4Z" fill="#FFF1D6"/>
<path id="Vector_16" d="M14.4 19.98C15.1622 19.98 15.78 19.3622 15.78 18.6C15.78 17.8378 15.1622 17.22 14.4 17.22C13.6378 17.22 13.02 17.8378 13.02 18.6C13.02 19.3622 13.6378 19.98 14.4 19.98Z" fill="#17302B"/>
<path id="Vector_17" d="M21.6 19.98C22.3622 19.98 22.98 19.3622 22.98 18.6C22.98 17.8378 22.3622 17.22 21.6 17.22C20.8378 17.22 20.22 17.8378 20.22 18.6C20.22 19.3622 20.8378 19.98 21.6 19.98Z" fill="#17302B"/>
<path id="Vector_18" d="M16.2 21.3H19.8L18 23.4L16.2 21.3Z" fill="#17302B"/>
<path id="Vector_19" d="M16.2 24C17.1 25.2 18.9 25.2 19.8 24C20.25 24.45 20.1 24.9 19.8 25.05C18.9 26.4 17.1 26.4 16.2 25.05C15.9 24.9 15.75 24.45 16.2 24Z" fill="#17302B"/>
</g>
</svg>
````

## File: IWishServer/src/main/resources/com/mycompany/iwishserver/images/avatars/avatar-owl.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="36" height="36" viewBox="0 0 36 36" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="Picture">
<rect width="36" height="36" rx="18" fill="#BFE6D3"/>
<path id="Vector" d="M8.4 9L15 11.4L10.2 16.8L8.4 9Z" fill="#8A5A3C"/>
<path id="Vector_2" d="M27.6 9L21 11.4L25.8 16.8L27.6 9Z" fill="#8A5A3C"/>
<path id="Vector_3" d="M18 30.6C23.799 30.6 28.5 26.0333 28.5 20.4C28.5 14.7667 23.799 10.2 18 10.2C12.201 10.2 7.5 14.7667 7.5 20.4C7.5 26.0333 12.201 30.6 18 30.6Z" fill="#8A5A3C"/>
<path id="Vector_4" d="M18 30.3C21.3137 30.3 24 28.2853 24 25.8C24 23.3147 21.3137 21.3 18 21.3C14.6863 21.3 12 23.3147 12 25.8C12 28.2853 14.6863 30.3 18 30.3Z" fill="#E9CFA9"/>
<path id="Vector_5" d="M13.5 21.9C15.9853 21.9 18 19.8853 18 17.4C18 14.9147 15.9853 12.9 13.5 12.9C11.0147 12.9 9 14.9147 9 17.4C9 19.8853 11.0147 21.9 13.5 21.9Z" fill="#FFF6E5"/>
<path id="Vector_6" d="M22.5 21.9C24.9853 21.9 27 19.8853 27 17.4C27 14.9147 24.9853 12.9 22.5 12.9C20.0147 12.9 18 14.9147 18 17.4C18 19.8853 20.0147 21.9 22.5 21.9Z" fill="#FFF6E5"/>
<path id="Vector_7" d="M13.5 19.5C14.6598 19.5 15.6 18.5598 15.6 17.4C15.6 16.2402 14.6598 15.3 13.5 15.3C12.3402 15.3 11.4 16.2402 11.4 17.4C11.4 18.5598 12.3402 19.5 13.5 19.5Z" fill="#17302B"/>
<path id="Vector_8" d="M22.5 19.5C23.6598 19.5 24.6 18.5598 24.6 17.4C24.6 16.2402 23.6598 15.3 22.5 15.3C21.3402 15.3 20.4 16.2402 20.4 17.4C20.4 18.5598 21.3402 19.5 22.5 19.5Z" fill="#17302B"/>
<path id="Vector_9" d="M14.25 17.31C14.6145 17.31 14.91 17.0145 14.91 16.65C14.91 16.2855 14.6145 15.99 14.25 15.99C13.8855 15.99 13.59 16.2855 13.59 16.65C13.59 17.0145 13.8855 17.31 14.25 17.31Z" fill="white"/>
<path id="Vector_10" d="M23.25 17.31C23.6145 17.31 23.91 17.0145 23.91 16.65C23.91 16.2855 23.6145 15.99 23.25 15.99C22.8855 15.99 22.59 16.2855 22.59 16.65C22.59 17.0145 22.8855 17.31 23.25 17.31Z" fill="white"/>
<path id="Vector_11" d="M15.9 20.4H20.1L18 24L15.9 20.4Z" fill="#FFC53D"/>
</g>
</svg>
````

## File: IWishServer/src/main/resources/com/mycompany/iwishserver/images/avatars/avatar-panda.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="36" height="36" viewBox="0 0 36 36" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="Picture">
<rect width="36" height="36" rx="18" fill="#FFE08A"/>
<path id="Vector" d="M9.9 15.3C12.0539 15.3 13.8 13.5539 13.8 11.4C13.8 9.24609 12.0539 7.5 9.9 7.5C7.74609 7.5 6 9.24609 6 11.4C6 13.5539 7.74609 15.3 9.9 15.3Z" fill="#17302B"/>
<path id="Vector_2" d="M26.1 15.3C28.2539 15.3 30 13.5539 30 11.4C30 9.24609 28.2539 7.5 26.1 7.5C23.9461 7.5 22.2 9.24609 22.2 11.4C22.2 13.5539 23.9461 15.3 26.1 15.3Z" fill="#17302B"/>
<path id="Vector_3" d="M18 29.7C24.1304 29.7 29.1 25.2676 29.1 19.8C29.1 14.3324 24.1304 9.9 18 9.9C11.8696 9.9 6.9 14.3324 6.9 19.8C6.9 25.2676 11.8696 29.7 18 29.7Z" fill="white"/>
<path id="Vector_4" d="M11.4 16.8C13.8 15 16.2 17.4 15.3 20.1C14.4 22.8 10.8 23.4 10.2 20.7C9.9 19.2 10.2 17.7 11.4 16.8Z" fill="#17302B"/>
<path id="Vector_5" d="M24.6 16.8C22.2 15 19.8 17.4 20.7 20.1C21.6 22.8 25.2 23.4 25.8 20.7C26.1 19.2 25.8 17.7 24.6 16.8Z" fill="#17302B"/>
<path id="Vector_6" d="M13.2 20.4C13.8627 20.4 14.4 19.8627 14.4 19.2C14.4 18.5373 13.8627 18 13.2 18C12.5373 18 12 18.5373 12 19.2C12 19.8627 12.5373 20.4 13.2 20.4Z" fill="white"/>
<path id="Vector_7" d="M22.8 20.4C23.4627 20.4 24 19.8627 24 19.2C24 18.5373 23.4627 18 22.8 18C22.1373 18 21.6 18.5373 21.6 19.2C21.6 19.8627 22.1373 20.4 22.8 20.4Z" fill="white"/>
<path id="Vector_8" d="M18 24.15C18.9941 24.15 19.8 23.5456 19.8 22.8C19.8 22.0544 18.9941 21.45 18 21.45C17.0059 21.45 16.2 22.0544 16.2 22.8C16.2 23.5456 17.0059 24.15 18 24.15Z" fill="#17302B"/>
<path id="Vector_9" d="M16.2 24.9C17.1 26.1 18.9 26.1 19.8 24.9C20.25 25.35 20.1 25.8 19.8 25.95C18.9 27.3 17.1 27.3 16.2 25.95C15.9 25.8 15.75 25.35 16.2 24.9Z" fill="#17302B"/>
</g>
</svg>
````

## File: IWishServer/src/main/resources/com/mycompany/iwishserver/images/avatars/avatar-penguin.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="36" height="36" viewBox="0 0 36 36" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="Picture">
<rect width="36" height="36" rx="18" fill="#C4E3F7"/>
<path id="Vector" d="M18 30.6C23.799 30.6 28.5 25.7647 28.5 19.8C28.5 13.8353 23.799 9 18 9C12.201 9 7.5 13.8353 7.5 19.8C7.5 25.7647 12.201 30.6 18 30.6Z" fill="#26324F"/>
<path id="Vector_2" d="M18 15.6C15.6 12.6 10.2 13.8 10.2 19.2C10.2 25.2 13.8 28.8 18 28.8C22.2 28.8 25.8 25.2 25.8 19.2C25.8 13.8 20.4 12.6 18 15.6Z" fill="white"/>
<path id="Vector_3" d="M14.1 20.64C14.8953 20.64 15.54 19.9953 15.54 19.2C15.54 18.4047 14.8953 17.76 14.1 17.76C13.3047 17.76 12.66 18.4047 12.66 19.2C12.66 19.9953 13.3047 20.64 14.1 20.64Z" fill="#17302B"/>
<path id="Vector_4" d="M21.9 20.64C22.6953 20.64 23.34 19.9953 23.34 19.2C23.34 18.4047 22.6953 17.76 21.9 17.76C21.1047 17.76 20.46 18.4047 20.46 19.2C20.46 19.9953 21.1047 20.64 21.9 20.64Z" fill="#17302B"/>
<path id="Vector_5" d="M15 21.9C16.2 20.7 19.8 20.7 21 21.9C20.1 24 15.9 24 15 21.9Z" fill="#FFB020"/>
<path id="Vector_6" d="M12 24C12.8284 24 13.5 23.3284 13.5 22.5C13.5 21.6716 12.8284 21 12 21C11.1716 21 10.5 21.6716 10.5 22.5C10.5 23.3284 11.1716 24 12 24Z" fill="#FAC9D6"/>
<path id="Vector_7" d="M24 24C24.8284 24 25.5 23.3284 25.5 22.5C25.5 21.6716 24.8284 21 24 21C23.1716 21 22.5 21.6716 22.5 22.5C22.5 23.3284 23.1716 24 24 24Z" fill="#FAC9D6"/>
</g>
</svg>
````

## File: IWishServer/src/main/resources/com/mycompany/iwishserver/images/avatars/avatar-rabbit.svg
````xml
<svg preserveAspectRatio="none" overflow="visible" style="display: block;" width="36" height="36" viewBox="0 0 36 36" fill="none" xmlns="http://www.w3.org/2000/svg">
<g id="Picture">
<rect width="36" height="36" rx="18" fill="#DCCFF8"/>
<path id="Vector" d="M13.2 17.7C15.0225 17.7 16.5 14.3421 16.5 10.2C16.5 6.05786 15.0225 2.7 13.2 2.7C11.3775 2.7 9.9 6.05786 9.9 10.2C9.9 14.3421 11.3775 17.7 13.2 17.7Z" fill="white"/>
<path id="Vector_2" d="M22.8 17.7C24.6225 17.7 26.1 14.3421 26.1 10.2C26.1 6.05786 24.6225 2.7 22.8 2.7C20.9775 2.7 19.5 6.05786 19.5 10.2C19.5 14.3421 20.9775 17.7 22.8 17.7Z" fill="white"/>
<path id="Vector_3" d="M13.2 15.9C14.0284 15.9 14.7 13.6167 14.7 10.8C14.7 7.98335 14.0284 5.7 13.2 5.7C12.3716 5.7 11.7 7.98335 11.7 10.8C11.7 13.6167 12.3716 15.9 13.2 15.9Z" fill="#F7A9BE"/>
<path id="Vector_4" d="M22.8 15.9C23.6284 15.9 24.3 13.6167 24.3 10.8C24.3 7.98335 23.6284 5.7 22.8 5.7C21.9716 5.7 21.3 7.98335 21.3 10.8C21.3 13.6167 21.9716 15.9 22.8 15.9Z" fill="#F7A9BE"/>
<path id="Vector_5" d="M18 30.6C23.3019 30.6 27.6 26.8392 27.6 22.2C27.6 17.5608 23.3019 13.8 18 13.8C12.6981 13.8 8.4 17.5608 8.4 22.2C8.4 26.8392 12.6981 30.6 18 30.6Z" fill="white"/>
<path id="Vector_6" d="M13.8 22.44C14.5953 22.44 15.24 21.7953 15.24 21C15.24 20.2047 14.5953 19.56 13.8 19.56C13.0047 19.56 12.36 20.2047 12.36 21C12.36 21.7953 13.0047 22.44 13.8 22.44Z" fill="#17302B"/>
<path id="Vector_7" d="M22.2 22.44C22.9953 22.44 23.64 21.7953 23.64 21C23.64 20.2047 22.9953 19.56 22.2 19.56C21.4047 19.56 20.76 20.2047 20.76 21C20.76 21.7953 21.4047 22.44 22.2 22.44Z" fill="#17302B"/>
<path id="Vector_8" d="M11.4 25.65C12.3113 25.65 13.05 24.9113 13.05 24C13.05 23.0887 12.3113 22.35 11.4 22.35C10.4887 22.35 9.75 23.0887 9.75 24C9.75 24.9113 10.4887 25.65 11.4 25.65Z" fill="#FAC9D6"/>
<path id="Vector_9" d="M24.6 25.65C25.5113 25.65 26.25 24.9113 26.25 24C26.25 23.0887 25.5113 22.35 24.6 22.35C23.6887 22.35 22.95 23.0887 22.95 24C22.95 24.9113 23.6887 25.65 24.6 25.65Z" fill="#FAC9D6"/>
<path id="Vector_10" d="M16.65 23.1H19.35L18 24.6L16.65 23.1Z" fill="#E8718D"/>
<path id="Vector_11" d="M16.2 25.2C17.1 26.4 18.9 26.4 19.8 25.2C20.25 25.65 20.1 26.1 19.8 26.25C18.9 27.6 17.1 27.6 16.2 26.25C15.9 26.1 15.75 25.65 16.2 25.2Z" fill="#17302B"/>
</g>
</svg>
````

## File: Common/src/main/java/com/mycompany/common/ui/ConfirmDialog.java
````java
package com.mycompany.common.ui;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.Window;

/** Confirmation dialog shared by the client and the server. */
public final class ConfirmDialog {

    private ConfirmDialog() {
    }

    /** Returns true only if the user presses the action button. */
    public static boolean show(Window owner, String title, String message, String actionText) {
        return open(owner, title, message, actionText, "confirm-action", true);
    }

    /** Message with a single OK button, for success and error results. */
    public static void info(Window owner, String title, String message) {
        open(owner, title, message, "OK", "confirm-ok", false);
    }

    private static boolean open(Window owner, String title, String message, String actionText,
            String actionStyle, boolean cancellable) {
        Stage dialog = new Stage(StageStyle.TRANSPARENT);
        dialog.initOwner(owner);
        dialog.initModality(Modality.WINDOW_MODAL);

        Label heading = new Label(title);
        heading.getStyleClass().add("confirm-title");
        heading.setWrapText(true);
        Label body = new Label(message);
        body.getStyleClass().add("confirm-message");
        body.setWrapText(true);

        boolean[] confirmed = {false};
        Button cancel = new Button("Cancel");
        cancel.getStyleClass().add("confirm-cancel");
        cancel.setCancelButton(true);
        cancel.setOnAction(e -> dialog.close());
        Button action = new Button(actionText);
        action.getStyleClass().add(actionStyle);
        action.setDefaultButton(!cancellable);
        action.setOnAction(e -> {
            confirmed[0] = true;
            dialog.close();
        });

        HBox buttons = cancellable ? new HBox(10, cancel, action) : new HBox(action);
        buttons.setAlignment(Pos.CENTER_RIGHT);
        VBox card = new VBox(14, heading, body, buttons);
        card.getStyleClass().add("confirm-card");
        card.setPrefWidth(360);
        card.setMaxWidth(360);

        StackPane root = new StackPane(card);
        root.setStyle("-fx-background-color: transparent; -fx-padding: 32;");
        Scene scene = new Scene(root, Color.TRANSPARENT);
        scene.getStylesheets().add(ConfirmDialog.class.getResource("confirm.css").toExternalForm());
        dialog.setScene(scene);
        dialog.showAndWait();
        return confirmed[0];
    }
}
````

## File: Common/src/main/java/confirm/confirm.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confirm;

/**
 *
 * @author MARINA
 */
public class confirm {
    
}
````

## File: Common/src/main/java/ui/ConfirmDialog.java
````java
package ui;

/**
 *
 * @author MARINA
 */
public class ConfirmDialog {
    
}
````

## File: Common/src/main/resources/com/mycompany/common/ui/confirm.css
````css
.confirm-card {
    -fx-background-color: white;
    -fx-background-radius: 16;
    -fx-border-color: #d3e1db;
    -fx-border-radius: 16;
    -fx-padding: 24;
    -fx-effect: dropshadow(gaussian, rgba(22, 49, 44, 0.20), 24, 0, 0, 8);
}
.confirm-title {
    -fx-font-family: "Baloo Bhaijaan 2 SemiBold";
    -fx-font-size: 18px;
    -fx-text-fill: #16312c;
}
.confirm-message {
    -fx-font-family: "Rubik";
    -fx-font-size: 15px;
    -fx-text-fill: #546b65;
}
.confirm-cancel {
    -fx-background-color: white;
    -fx-border-color: #d3e1db;
    -fx-text-fill: #16312c;
    -fx-background-insets: 0;
    -fx-background-radius: 10;
    -fx-border-radius: 10;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 15px;
    -fx-min-height: 44;
    -fx-padding: 11 20 11 20;
    -fx-focus-color: transparent;
    -fx-faint-focus-color: transparent;
    -fx-cursor: hand;
}
.confirm-cancel:hover { -fx-background-color: #eef5f1; }
.confirm-action {
    -fx-background-color: #d43a33;
    -fx-text-fill: white;
    -fx-background-insets: 0;
    -fx-background-radius: 10;
    -fx-border-radius: 10;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 15px;
    -fx-min-height: 44;
    -fx-padding: 11 20 11 20;
    -fx-focus-color: transparent;
    -fx-faint-focus-color: transparent;
    -fx-cursor: hand;
}
.confirm-action:hover { -fx-background-color: #a82a25; }
.confirm-ok {
    -fx-background-color: #1f6f5c;
    -fx-text-fill: white;
    -fx-background-insets: 0;
    -fx-background-radius: 10;
    -fx-border-radius: 10;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 15px;
    -fx-min-height: 44;
    -fx-padding: 11 20 11 20;
    -fx-focus-color: transparent;
    -fx-faint-focus-color: transparent;
    -fx-cursor: hand;
}
.confirm-ok:hover { -fx-background-color: #175545; }
````

## File: Common/pom.xml
````xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>com.mycompany</groupId>
        <artifactId>i-Wish</artifactId>
        <version>1.0-SNAPSHOT</version>
    </parent>
    <artifactId>Common</artifactId>
    <packaging>jar</packaging>
     <dependencies>
     <dependency>
            <groupId>org.openjfx</groupId>
            <artifactId>javafx-fxml</artifactId>
            <version>21.0.9</version>
        </dependency>
     </dependencies>
</project>
````

## File: db/01_schema.sql
````sql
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
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/auth/AuthService.java
````java
package com.mycompany.iwishclient.auth;

import java.io.IOException;
import java.time.LocalDate;

import com.mycompany.common.model.User;
import com.mycompany.iwishclient.network.ServerConnection;

public class AuthService {

    public String register(String displayName, String email, String password, LocalDate birthdate, String avatar) {
        String birthdateText = birthdate == null ? "" : birthdate.toString();
        String avatarText = (avatar == null || avatar.isBlank()) ? "fox" : avatar.trim();
        String request = "AUTH_REGISTER|" + displayName + "|" + email + "|" + password + "|" + birthdateText + "|" + avatarText;
        ServerConnection connection = null;
        try {
            connection = new ServerConnection();
            connection.sendLine(request);
            String response = connection.readLine();
            if (response != null && response.startsWith("OK|")) {
                storeUserFromResponse(response);
                Session.setServerConnection(connection);
                connection = null; // keep open for the logged-in session
                return "OK";
            }
            if ("EMAIL_EXISTS".equals(response)) {
                return "This email already has an account. Sign in instead.";
            }
            if ("INVALID_INPUT".equals(response)) {
                return "Please check your registration details.";
            }
            return "Server error. Please try again.";
        } catch (IOException ex) {
            return "Cannot connect to server. Please try again.";
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

    public String login(String email, String password) {
        String request = "AUTH_LOGIN|" + email + "|" + password;
        ServerConnection connection = null;
        try {
            connection = new ServerConnection();
            connection.sendLine(request);
            String response = connection.readLine();
            if (response != null && response.startsWith("OK|")) {
                storeUserFromResponse(response);
                Session.setServerConnection(connection);
                connection = null; // keep open for the logged-in session
                return "OK";
            }
            if ("INVALID_CREDENTIALS".equals(response)) {
                return "Incorrect email or password.";
            }
            if ("INVALID_INPUT".equals(response)) {
                return "Please enter your email and password.";
            }
            if ("ACCOUNT_DISABLED".equals(response)) {
                return "This account is disabled.";
            }
            return "Server error. Please try again.";
        } catch (IOException ex) {
            return "Cannot connect to server. Please try again.";
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

    private void storeUserFromResponse(String response) {
        String[] parts = response.split("\\|", -1);
        long userId = Long.parseLong(parts[1]);
        String displayName = parts[2];
        long avatarId = parts.length > 3 && !parts[3].isBlank() ? Long.parseLong(parts[3]) : 0L;
        String avatarName = parts.length > 4 ? parts[4] : "fox";
        String avatarImage = parts.length > 5 ? parts[5] : "";
        Session.setCurrentUser(new User(userId, displayName, Session.avatarFor(avatarId, avatarName, avatarImage)));
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/auth/Session.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishclient.auth;
import com.mycompany.common.model.Avatar;
import com.mycompany.common.model.User;
import com.mycompany.iwishclient.App;
import com.mycompany.iwishclient.network.ServerConnection;
import java.util.Locale;

/**
 *
 * @author youssef adly
 */
public class Session {
    private static ServerConnection serverConnection;
    private static User currentUser;

    private Session() {
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static void setCurrentUser(User user) {
        currentUser = user;
    }
    
      public static ServerConnection getServerConnection() {
        return serverConnection;
    }
      
       public static void setServerConnection(ServerConnection connection) {
        if (serverConnection != null && serverConnection != connection) {
            try {
                serverConnection.close();
            } catch (Exception ignored) {
            }
        }
        serverConnection = connection;
    }

    public static void clear() {
        currentUser = null;
         if (serverConnection != null) {
            try {
                serverConnection.close();
            } catch (Exception ignored) {
            }
            serverConnection = null;
        }
    }

    public static Avatar avatarFor(long avatarId, String avatarName, String avatarImage) {
        String name = (avatarName == null || avatarName.isBlank())
                ? "fox"
                : avatarName.trim().toLowerCase(Locale.ROOT);
        String imagePath = resolveAvatarPath(name, avatarImage);
        return new Avatar(avatarId, name, imagePath);
    }

    private static String resolveAvatarPath(String normalizedName, String avatarImage) {
        if (avatarImage != null && !avatarImage.isBlank()) {
            String trimmed = avatarImage.trim();
            String[] candidates = trimmed.startsWith("/")
                    ? new String[] { trimmed, "/com/mycompany/iwishclient" + trimmed }
                    : new String[] {
                        "/com/mycompany/iwishclient/images/avatars/" + trimmed,
                        "/com/mycompany/iwishclient/" + trimmed
                    };
            for (String candidate : candidates) {
                if (!candidate.toLowerCase(Locale.ROOT).endsWith(".svg")
                        && App.class.getResource(candidate) != null) {
                    return candidate;
                }
            }
        }
        String byName = "/com/mycompany/iwishclient/images/avatars/avatar-" + normalizedName + ".png";
        if (App.class.getResource(byName) != null) {
            return byName;
        }
        return "/com/mycompany/iwishclient/images/avatars/avatar-gift.png";
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/celebration/CelebrationService.java
````java
package com.mycompany.iwishclient.celebration;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.common.model.User;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/** Loads the owner-only celebration details for a fully funded wish item. */
public class CelebrationService {

    public record CelebrationDetails(boolean ok, String errorCode, String message,
            String itemName, List<String> givers) {

        public static CelebrationDetails success(String itemName, List<String> givers) {
            return new CelebrationDetails(true, null, null,
                    itemName == null ? "" : itemName, givers == null ? List.of() : givers);
        }

        public static CelebrationDetails failure(String errorCode, String message) {
            return new CelebrationDetails(false, errorCode, message, "", List.of());
        }
    }

    public CelebrationDetails load(long wishItemId) {
        User user = Session.getCurrentUser();
        if (user == null) {
            return CelebrationDetails.failure("UNAUTHENTICATED", "Sign in first.");
        }
        try (ServerConnection connection = new ServerConnection()) {
            connection.sendLine("WISH_CELEBRATION_GET|" + user.id() + "|" + wishItemId);
            String response = connection.readLine();
            if (response == null || response.isBlank()) {
                return CelebrationDetails.failure("INTERNAL", "Empty response from server.");
            }
            return parseResponse(response);
        } catch (IOException ex) {
            return CelebrationDetails.failure("INTERNAL", "Cannot reach the server.");
        }
    }

    private CelebrationDetails parseResponse(String response) {
        try {
            JsonElement parsed = JsonParser.parseString(response);
            if (!parsed.isJsonObject()) {
                return CelebrationDetails.failure("INTERNAL", "Invalid server response.");
            }
            JsonObject data = parsed.getAsJsonObject();
            boolean ok = data.has("ok") && !data.get("ok").isJsonNull() && data.get("ok").getAsBoolean();
            if (!ok) {
                String code = data.has("errorCode") && !data.get("errorCode").isJsonNull()
                        ? data.get("errorCode").getAsString() : "INTERNAL";
                String message = data.has("message") && !data.get("message").isJsonNull()
                        ? data.get("message").getAsString() : "";
                return CelebrationDetails.failure(code, message);
            }
            String itemName = data.has("itemName") && !data.get("itemName").isJsonNull()
                    ? data.get("itemName").getAsString() : "";
            List<String> givers = new ArrayList<>();
            if (data.has("givers") && data.get("givers").isJsonArray()) {
                JsonArray array = data.getAsJsonArray("givers");
                for (JsonElement element : array) {
                    if (element != null && !element.isJsonNull()) {
                        givers.add(element.getAsString());
                    }
                }
            }
            return CelebrationDetails.success(itemName, givers);
        } catch (RuntimeException ex) {
            return CelebrationDetails.failure("INTERNAL", "Invalid server response.");
        }
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/chat/ChatService.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishclient.chat;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.IOException;

/**
 *
 * @author ranamustafa
 */
public class ChatService {

    public static final int PAGE_SIZE = 30;

    public JsonArray history(long friendId, long beforeMessageId) {
        JsonObject data = new JsonObject();
        data.addProperty("friendId", friendId);
        data.addProperty("beforeMessageId", beforeMessageId);
        data.addProperty("limit", PAGE_SIZE);
        String response = send("CHAT_HISTORY", data.toString());
        return response.startsWith("[")
                ? JsonParser.parseString(response).getAsJsonArray()
                : new JsonArray();
    }

    public JsonObject sendMessage(long friendId, String body) {
        JsonObject data = new JsonObject();
        data.addProperty("recipientId", friendId);
        data.addProperty("body", body);
        String response = send("CHAT_SEND", data.toString());
        return response.startsWith("{") ? JsonParser.parseString(response).getAsJsonObject() : null;
    }

    public JsonArray summary() {
        String response = send("CHAT_SUMMARY", "");
        return response.startsWith("[")
                ? JsonParser.parseString(response).getAsJsonArray()
                : new JsonArray();
    }

    public int unreadTotal() {
        int total = 0;
        for (var item : summary()) {
            total += item.getAsJsonObject().get("unread").getAsInt();
        }
        return total;
    }

    public void markRead(long friendId) {
        send("CHAT_MARK_READ", "{\"friendId\":" + friendId + "}");
    }

    private String send(String action, String payload) {
        try (ServerConnection connection = new ServerConnection()) {
            connection.sendLine(action + "|" + Session.getCurrentUser().id() + "|" + payload);
            String response = connection.readLine();
            return response == null ? "" : response;
        } catch (IOException e) {
            System.out.println("Cannot reach the server: " + e.getMessage());
            return "";
        }
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/chat/GiftChatController.java
````java
package com.mycompany.iwishclient.chat;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.friend.FriendEvents;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/**
 *
 * @author youssef adly
 */
public class GiftChatController implements Initializable {

    @FXML
    private TextField giftSearch;
    @FXML
    private ListView<GiftChat> giftList;
    @FXML
    private HBox chatHeader;
    @FXML
    private Label chatTitle;
    @FXML
    private Label chatSubtitle;
    @FXML
    private Button olderButton;
    @FXML
    private ScrollPane scroll;
    @FXML
    private VBox messageBox;
    @FXML
    private Label emptyHint;
    @FXML
    private HBox composer;
    @FXML
    private TextField input;
    @FXML
    private Button sendButton;

    private final GiftChatService service = new GiftChatService();

    private record GiftChat(long wishItemId, String itemName, String ownerName,
            long lastMessageId, String preview, String sentAt, int unread) {
    }

    private final ObservableList<GiftChat> gifts = FXCollections.observableArrayList();
    private final FilteredList<GiftChat> shownGifts = new FilteredList<>(gifts);

    private long wishItemId;
    private long oldestMessageId;

    private final ChangeListener<String> onGiftMessage = (obs, old, json) -> receive(json);
    private final ChangeListener<Number> onListChanged = (obs, old, value) -> loadGifts();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        show(olderButton, false);
        giftList.setItems(shownGifts);
        giftList.setCellFactory(list -> giftCell());
        giftList.setPlaceholder(new Label("No friends' wish items yet."));
        giftSearch.textProperty().addListener((obs, old, text) -> {
            String wanted = text.trim().toLowerCase();
            shownGifts.setPredicate(gift -> gift.itemName().toLowerCase().contains(wanted)
                    || gift.ownerName().toLowerCase().contains(wanted));
        });
        loadGifts();
        FriendEvents.GIFT_MESSAGE.addListener(new WeakChangeListener<>(onGiftMessage));
        FriendEvents.CHANGES.addListener(new WeakChangeListener<>(onListChanged));
        FriendEvents.WISHLIST_CHANGES.addListener(new WeakChangeListener<>(onListChanged));
    }

    private void loadGifts() {
        List<GiftChat> loaded = new ArrayList<>();
        long currentUserId = Session.getCurrentUser().id();

        for (var entry : service.list()) {
            JsonObject item = entry.getAsJsonObject();
            long id = item.get("wishItemId").getAsLong();
            String itemName = item.get("itemName").getAsString();
            String ownerName = item.get("ownerName").getAsString();
            long messageId = item.get("messageId").getAsLong();
            String body = item.get("body").isJsonNull() ? "" : item.get("body").getAsString();
            String sentAt = item.get("sentAt").isJsonNull() ? "" : item.get("sentAt").getAsString();
            boolean mine = item.get("senderId").getAsLong() == currentUserId;
            String preview = body.isEmpty() ? "" : (mine ? "You: " : "") + body;
            int unread = item.get("unread").getAsInt();
            loaded.add(new GiftChat(id, itemName, ownerName, messageId, preview, sentAt, unread));
        }

        gifts.setAll(loaded);

        if (gifts.stream().noneMatch(g -> g.wishItemId() == wishItemId)) {
            wishItemId = 0;
            chatTitle.setText("");
            chatSubtitle.setText("");
            messageBox.getChildren().clear();
            show(olderButton, false);
            show(composer, false);
            show(chatHeader, false);
            show(scroll, false);
            hint(gifts.isEmpty()
                    ? "Add friends with wish items to plan a secret gift."
                    : "Choose a friend's wish item to plan a secret surprise.\nThe person you are buying for can't see it.");
        }
    }

    private ListCell<GiftChat> giftCell() {
        return new ListCell<>() {
            {
                setOnMouseClicked(e -> {
                    if (getItem() != null) {
                        open(getItem().wishItemId());
                    }
                });
            }

            @Override
            protected void updateItem(GiftChat gift, boolean empty) {
                super.updateItem(gift, empty);
                setPrefWidth(0);
                if (empty || gift == null) {
                    setGraphic(null);
                    return;
                }

                Label itemLabel = new Label("🎁 " + gift.itemName());
                itemLabel.getStyleClass().addAll("chat-friend", "gift-chat-item");

                Label ownerLabel = new Label("For " + gift.ownerName());
                ownerLabel.getStyleClass().add("chat-preview");

                VBox text = new VBox(2, itemLabel, ownerLabel);
                text.setMinWidth(0);
                HBox.setHgrow(text, Priority.ALWAYS);
                if (!gift.preview().isEmpty()) {
                    Label preview = new Label(gift.preview());
                    preview.getStyleClass().add("chat-preview");
                    text.getChildren().add(preview);
                }

                VBox side = new VBox(4);
                side.setAlignment(Pos.TOP_RIGHT);
                side.setMinWidth(Region.USE_PREF_SIZE);
                if (!gift.sentAt().isEmpty()) {
                    Label time = new Label(shortTime(gift.sentAt()));
                    time.getStyleClass().add("chat-time");
                    side.getChildren().add(time);
                }
                if (gift.unread() > 0) {
                    Label count = new Label(gift.unread() > 99 ? "99+" : String.valueOf(gift.unread()));
                    count.getStyleClass().add("chat-count");
                    side.getChildren().add(count);
                }

                HBox row = new HBox(10, text, side);
                row.setAlignment(Pos.CENTER_LEFT);
                if (gift.wishItemId() == wishItemId) {
                    row.getStyleClass().add("gift-row-selected");
                } else {
                    row.getStyleClass().add("gift-row");
                }
                setGraphic(row);
            }
        };
    }

    private String shortTime(String sentAt) {
        if (sentAt.length() < 16) {
            return sentAt;
        }
        return sentAt.startsWith(LocalDate.now().toString()) ? sentAt.substring(11, 16) : sentAt.substring(5, 10);
    }

    private void markRead() {
        service.markRead(wishItemId);
        FriendEvents.READS.set(FriendEvents.READS.get() + 1);
        loadGifts();
    }

    private void open(long id) {
        wishItemId = id;
        oldestMessageId = 0;
        show(composer, true);
        gifts.stream().filter(g -> g.wishItemId() == id).findFirst()
                .ifPresent(gift -> {
                    chatTitle.setText(gift.itemName());
                    chatSubtitle.setText("Secret chat for " + gift.ownerName() + "'s gift (hidden from " + gift.ownerName() + ")");
                });
        show(chatHeader, true);
        show(scroll, true);
        messageBox.getChildren().clear();
        addOlderPage();
        hint(messageBox.getChildren().isEmpty() ? "No messages yet. Start planning the surprise!" : "");
        markRead();
        scrollToBottom();
    }

    private void addDayLabels() {
        messageBox.getChildren().removeIf(node -> node.getUserData() == null);
        String previous = "";
        for (int i = 0; i < messageBox.getChildren().size(); i++) {
            String day = (String) messageBox.getChildren().get(i).getUserData();
            if (!day.equals(previous)) {
                Label label = new Label(day.equals(LocalDate.now().toString()) ? "Today" : day);
                label.getStyleClass().add("chat-day");
                HBox line = new HBox(label);
                line.setAlignment(Pos.CENTER);
                messageBox.getChildren().add(i++, line);
                previous = day;
            }
        }
    }

    private void addOlderPage() {
        JsonArray page = service.history(wishItemId, oldestMessageId);
        for (int i = 0; i < page.size(); i++) {
            messageBox.getChildren().add(i, bubble(page.get(i).getAsJsonObject()));
        }
        if (!page.isEmpty()) {
            oldestMessageId = page.get(0).getAsJsonObject().get("messageId").getAsLong();
        }
        show(olderButton, page.size() == GiftChatService.PAGE_SIZE);
        addDayLabels();
    }

    @FXML
    private void loadOlder(ActionEvent event) {
        addOlderPage();
    }

    @FXML
    private void send(ActionEvent event) {
        String body = input.getText().trim();
        if (body.isEmpty() || wishItemId == 0) {
            return;
        }
        JsonObject message = service.sendMessage(wishItemId, body);
        if (message == null) {
            hint("Your message was not sent.");
            return;
        }
        input.clear();
        append(message);
        loadGifts();
    }

    private void receive(String json) {
        if (giftList.getScene() == null || json == null || json.isEmpty()) {
            return;
        }
        JsonObject message = JsonParser.parseString(json).getAsJsonObject();
        if (message.get("wishItemId").getAsLong() == wishItemId) {
            append(message);
            markRead();
        } else {
            loadGifts();
        }
    }

    private void append(JsonObject message) {
        hint("");
        messageBox.getChildren().add(bubble(message));
        scrollToBottom();
        addDayLabels();
    }

    private HBox bubble(JsonObject message) {
        boolean mine = message.get("senderId").getAsLong() == Session.getCurrentUser().id();

        VBox box = new VBox(4);
        if (!mine && message.has("senderName") && !message.get("senderName").isJsonNull()) {
            Label author = new Label(message.get("senderName").getAsString());
            author.getStyleClass().add("bubble-author");
            box.getChildren().add(author);
        }

        Label text = new Label(message.get("body").getAsString());
        text.getStyleClass().add("bubble-text");
        text.setWrapText(true);

        String sentAt = message.get("sentAt").getAsString();
        Label time = new Label(sentAt.length() < 16 ? sentAt : sentAt.substring(11, 16));
        time.getStyleClass().add("bubble-time");

        box.getChildren().addAll(text, time);
        box.getStyleClass().add("bubble");
        if (mine) {
            box.getStyleClass().add("bubble-mine");
        }
        box.setMaxWidth(420);
        box.setMinHeight(Region.USE_PREF_SIZE);

        HBox row = new HBox(box);
        row.setUserData(sentAt.substring(0, Math.min(10, sentAt.length())));
        row.setAlignment(mine ? Pos.CENTER_RIGHT : Pos.CENTER_LEFT);
        row.setMinHeight(Region.USE_PREF_SIZE);
        return row;
    }

    private void scrollToBottom() {
        Platform.runLater(() -> {
            scroll.applyCss();
            scroll.layout();
            scroll.setVvalue(1);
        });
    }

    private void hint(String text) {
        emptyHint.setText(text);
        show(emptyHint, !text.isEmpty());
    }

    private void show(Node node, boolean visible) {
        node.setVisible(visible);
        node.setManaged(visible);
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/chat/GiftChatService.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishclient.chat;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.IOException;

/**
 *
 * @author youssef adly
 */
public class GiftChatService {

    public static final int PAGE_SIZE = 30;

    public JsonArray list() {
        String response = send("GIFT_LIST", "");
        return response.startsWith("[")
                ? JsonParser.parseString(response).getAsJsonArray()
                : new JsonArray();
    }

    public JsonArray history(long wishItemId, long beforeMessageId) {
        JsonObject data = new JsonObject();
        data.addProperty("wishItemId", wishItemId);
        data.addProperty("beforeMessageId", beforeMessageId);
        data.addProperty("limit", PAGE_SIZE);
        String response = send("GIFT_HISTORY", data.toString());
        return response.startsWith("[")
                ? JsonParser.parseString(response).getAsJsonArray()
                : new JsonArray();
    }

    public JsonObject sendMessage(long wishItemId, String body) {
        JsonObject data = new JsonObject();
        data.addProperty("wishItemId", wishItemId);
        data.addProperty("body", body);
        String response = send("GIFT_SEND", data.toString());
        return response.startsWith("{")
                ? JsonParser.parseString(response).getAsJsonObject()
                : null;
    }

    public void markRead(long wishItemId) {
        send("GIFT_MARK_READ", "{\"wishItemId\":" + wishItemId + "}");
    }

    public int unreadTotal() {
        int total = 0;
        for (var item : list()) {
            total += item.getAsJsonObject().get("unread").getAsInt();
        }
        return total;
    }

    private String send(String action, String payload) {
        try (ServerConnection connection = new ServerConnection()) {
            connection.sendLine(action + "|" + Session.getCurrentUser().id() + "|" + payload);
            String response = connection.readLine();
            return response == null ? "" : response;
        } catch (IOException e) {
            System.out.println("Cannot reach the server: " + e.getMessage());
            return "";
        }
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/feature/catalog/CatalogClientService.java
````java
package com.mycompany.iwishclient.feature.catalog;

import com.mycompany.common.model.CatalogItemDto;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.scene.image.Image;

public class CatalogClientService {

    public record CatalogEntry(CatalogItemDto item, boolean hasPicture) { }

    private final Map<Long, CatalogItemDto> cache = new HashMap<>();
    private final Map<Long, Image> pictures = new HashMap<>();

    private String request(String line) {
        ServerConnection connection = Session.getServerConnection();
        if (connection == null || !connection.isConnected()) {
            return "OFFLINE";
        }
        try {
            synchronized (connection) {
                connection.sendLine(line);
                String response = connection.readLine();
                return response == null ? "OFFLINE" : response.trim();
            }
        } catch (IOException ex) {
            return "OFFLINE";
        }
    }

    private long userId() {
        return Session.getCurrentUser() == null ? 0L : Session.getCurrentUser().id();
    }

    public List<CatalogEntry> list(String search) {
        List<CatalogEntry> result = new ArrayList<>();
        String safe = search == null ? "" : search.replace("|", " ").replace(";", " ").trim();
        String response = request("CATALOG_LIST|" + userId() + "|" + safe);
        if (!response.startsWith("OK|")) {
            return result;
        }
        for (String row : response.substring(3).split(";", -1)) {
            String[] f = row.split("\\|", -1);
            if (f.length < 6) {
                continue;
            }
            String image = f.length > 6 && !f[6].isBlank() ? f[6] : null;
            CatalogItemDto item = new CatalogItemDto(
                    Long.parseLong(f[0]), f[1], f[2], f[3], new BigDecimal(f[4]), image);
            cache.put(item.itemId(), item);
            result.add(new CatalogEntry(item, "1".equals(f[5])));
        }
        return result;
    }

    public Image picture(long itemId) {
        if (pictures.containsKey(itemId)) {
            return pictures.get(itemId);
        }
        String response = request("CATALOG_PICTURE|" + userId() + "|" + itemId);
        if (!response.startsWith("OK|") || response.length() <= 3) {
            return null;
        }
        try {
            byte[] bytes = Base64.getDecoder().decode(response.substring(3));
            Image image = new Image(new ByteArrayInputStream(bytes));
            pictures.put(itemId, image);
            return image;
        } catch (IllegalArgumentException ex) {
            return null;
        }
    }

    public CatalogItemDto find(long itemId) {
        if (!cache.containsKey(itemId)) {
            list("");
        }
        return cache.get(itemId);
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/friend/FindFriendsController.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.iwishclient.friend;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Tab;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import com.mycompany.iwishclient.friend.FriendEvents;

/**
 * FXML Controller class
 *
 * @author ranamustafa
 */
public class FindFriendsController implements Initializable {

    public static final String[] AVATARS = {"gift", "cat", "fox", "panda", "rabbit", "owl", "penguin", "lion"};
    ;

    @FXML
    private Tab friendsTab;
    @FXML
    private Tab requestsTab;
    @FXML
    private TextField friendFilter;
    @FXML
    private TextField searchField;
    @FXML
    private VBox peopleBox;
    @FXML
    private Tab peopleTab;
    @FXML
    private VBox requestBox;
    @FXML
    private VBox friendBox;

    private final FriendService service = new FriendService();

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

        showRequests();
        showFriends();
        search(null);
        friendsTab.selectedProperty().addListener((obs, old, selected) -> {
            if (selected) {
                showFriends();
            }
        });
        requestsTab.selectedProperty().addListener((obs, old, selected) -> {
            if (selected) {
                showRequests();
            }
        });
        peopleTab.selectedProperty().addListener((obs, old, selected) -> {
            if (selected) {
                search(null);
            }
        });
        friendFilter.textProperty().addListener((obs, old, text) -> filterFriends(text));

        FriendEvents.CHANGES.addListener(new WeakChangeListener<>(onFriendsChanged));
    }

    @FXML
    private void search(ActionEvent event) {

        peopleBox.getChildren().clear();

        String response = service.userSearch(searchField.getText().trim());
        if (response.isEmpty()) {
            peopleBox.getChildren().add(new Label("Nobody found."));
            return;
        }

        for (String person : response.split(",")) {
            String[] parts = person.split(":");
            long id = Long.parseLong(parts[0]);
            Button button = new Button();
            button.getStyleClass().add("button-secondary");

            switch (parts[3]) {
                case "NONE" -> {
                    button.setText("Add friend");
                    button.getStyleClass().setAll("button", "button-primary");
                    button.setOnAction(e -> {
                        service.sendRequest(id);
                        button.setText("pending");
                        button.setDisable(true);
                    });
                }

                case "RECEIVED" -> {
                    button.setText("Accept");
                    button.setOnAction(e -> {
                        service.respondToRequest(id, true);
                        button.setText("Friends");
                        button.setDisable(true);
                    });
                }

                case "SENT" -> {
                    button.setText("Pending");
                    button.setDisable(true);
                }
                default ->
                    showRemove(button, id, parts[1]);

            }
            peopleBox.getChildren().add(personRow(parts[1], Integer.parseInt(parts[2]), button));
        }

    }

    private void showFriends() {
        friendBox.getChildren().clear();
        String response = service.listFriends();
        if (response.isEmpty()) {
            friendBox.getChildren().add(new Label("No friends yet."));
            updateTitles();
            return;
        }

        for (String friend : response.split(",")) {
            String[] parts = friend.split(":");
            long id = Long.parseLong(parts[0]);
            Button remove = new Button("Remove");
            remove.getStyleClass().add("button-danger");
            HBox row = personRow(parts[1], Integer.parseInt(parts[2]), remove);
            row.setId("friend-" + id);
            boolean online = parts.length > 3 && parts[3].equals("1");
            ImageView avatar = (ImageView) row.getChildren().remove(0);
            row.getChildren().add(0, withStatus(avatar, online));
            remove.setOnAction(e -> {
                if (confirmRemove(parts[1])) {
                    removeFriend(id);
                }
            });
            row.setUserData(parts[1].toLowerCase());
            friendBox.getChildren().add(row);
        }
        updateTitles();
        filterFriends(friendFilter.getText());
    }

    private void showRequests() {
        requestBox.getChildren().clear();
        String response = service.listRequests();
        if (!response.isEmpty()) {
            for (String request : response.split(",")) {
                String[] parts = request.split(":");
                long id = Long.parseLong(parts[0]);
                Button accept = new Button("Accept");
                accept.getStyleClass().addAll("button", "button-secondary");
                Button decline = new Button("Decline");
                decline.getStyleClass().addAll("button", "button-secondary");

                HBox row = personRow(parts[1], Integer.parseInt(parts[2]), accept, decline);

                accept.setOnAction(e -> answer(id, row, true));
                decline.setOnAction(e -> answer(id, row, false));

                requestBox.getChildren().add(row);

            }
        }
        updateRequestSection();

    }

    private void answer(long id, HBox row, boolean accept) {
        service.respondToRequest(id, accept);
        requestBox.getChildren().remove(row);
        updateRequestSection();
        if (accept) {
            showFriends();
        }

    }

    private void updateRequestSection() {
        if (requestBox.getChildren().isEmpty()) {
            requestBox.getChildren().add(new Label("No requests right now."));
        }
        updateTitles();
    }

    private void updateTitles() {
        friendsTab.setText(title("Friends", friendBox));
        requestsTab.setText(title("Requests", requestBox));
    }

    private String title(String name, VBox box) {
        long count = box.getChildren().stream().filter(node -> node instanceof HBox).count();
        return count == 0 ? name : name + " (" + count + ")";
    }

    private void filterFriends(String text) {
        String wanted = text.trim().toLowerCase();
        for (var row : friendBox.getChildren()) {
            boolean match = row.getUserData() == null || row.getUserData().toString().contains(wanted);
            row.setVisible(match);
            row.setManaged(match);
        }
    }

    public static StackPane withStatus(ImageView avatar, boolean online) {
        Region dot = new Region();
        dot.getStyleClass().addAll("status-dot", online ? "status-online" : "status-offline");
        StackPane stack = new StackPane(avatar, dot);
        stack.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        StackPane.setAlignment(dot, Pos.BOTTOM_RIGHT);
        return stack;
    }

    private HBox personRow(String name, int avatartId, Button... buttons) {
        String path = "/com/mycompany/iwishclient/images/avatars/avatar-" + AVATARS[avatartId - 1] + ".png";
        ImageView avatar = new ImageView(new Image(getClass().getResource(path).toExternalForm()));
        avatar.setFitHeight(40);
        avatar.setFitWidth(40);

        Label nameLabel = new Label(name);
        nameLabel.getStyleClass().add("person-name");
        Region space = new Region();
        HBox.setHgrow(space, Priority.ALWAYS);

        HBox row = new HBox(12, avatar, nameLabel, space);
        row.getChildren().addAll(buttons);
        row.setAlignment(Pos.CENTER_LEFT);
        row.getStyleClass().add("person-card");
        return row;

    }

    private void showRemove(Button button, long id, String name) {
        button.setText("Remove");
        button.getStyleClass().setAll("button", "button-danger");
        button.setOnAction(e -> {
            if (confirmRemove(name)) {
                removeFriend(id);
                showAdd(button, id);
            }
        });
    }

    private void showAdd(Button button, long id) {
        button.setText("Add friend");
        button.getStyleClass().setAll("button", "button-primary");
        button.setOnAction(e -> {
            service.sendRequest(id);
            button.setText("Pending");
            button.setDisable(true);
        });
    }

    private void removeFriend(long id) {
        service.removeFriend(id);
        friendBox.getChildren().removeIf(row -> ("friend-" + id).equals(row.getId()));
        updateTitles();
    }

    private boolean confirmRemove(String name) {
        Stage dialog = new Stage(StageStyle.TRANSPARENT);
        dialog.initOwner(friendBox.getScene().getWindow());
        dialog.initModality(Modality.WINDOW_MODAL);

        Label title = new Label("Remove " + name + "?");
        title.getStyleClass().add("chip-dialog-title");
        Label message = new Label("You will not be friends any more.");
        message.getStyleClass().add("muted-body");

        boolean[] confirmed = {false};
        Button cancel = new Button("Cancel");
        cancel.getStyleClass().add("button-secondary");
        cancel.setCancelButton(true);
        cancel.setOnAction(e -> dialog.close());
        Button remove = new Button("Remove");
        remove.getStyleClass().add("button-accent");
        remove.setOnAction(e -> {
            confirmed[0] = true;
            dialog.close();
        });

        HBox buttons = new HBox(10, cancel, remove);
        buttons.setAlignment(Pos.CENTER_RIGHT);
        VBox card = new VBox(14, title, message, buttons);
        card.getStyleClass().addAll("dialog", "chip-dialog");
        card.setPrefWidth(360);

        StackPane root = new StackPane(card);
        root.setStyle("-fx-background-color: transparent; -fx-padding: 32;");
        Scene scene = new Scene(root, Color.TRANSPARENT);
        scene.getStylesheets().addAll(friendBox.getScene().getStylesheets());
        dialog.setScene(scene);
        dialog.showAndWait();
        return confirmed[0];
    }
    private final ChangeListener<Number> onFriendsChanged = (obs, old, value) -> {
        showFriends();
        showRequests();
        search(null);
    };

}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/layout/ConnectionBannerController.java
````java
package com.mycompany.iwishclient.layout;

import com.mycompany.iwishclient.friend.FriendEvents;
import javafx.animation.PauseTransition;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

/** Covers the whole window while the server cannot be reached. */
public class ConnectionBannerController {

    @FXML
    private StackPane banner;
    @FXML
    private Button retryButton;
    @FXML
    private Label status;

    // Keeps "Connecting..." on screen long enough to be seen, even when the attempt fails at once.
    private final PauseTransition showResult = new PauseTransition(Duration.seconds(1));
    private final ChangeListener<Number> onFailedAttempt = (obs, old, value) -> showResult.playFromStart();

    @FXML
    private void initialize() {
        showResult.setOnFinished(e -> {
            ready();
            status.setText("Still can't reach the server. We keep trying.");
        });
        FriendEvents.ATTEMPTS.addListener(new WeakChangeListener<>(onFailedAttempt));
        hide();
    }

    public void show() {
        showResult.stop();
        ready();
        status.setText("We also keep trying automatically.");
        banner.setVisible(true);
        retryButton.requestFocus();
    }

    public void hide() {
        showResult.stop();
        banner.setVisible(false);
    }

    private void ready() {
        retryButton.setDisable(false);
        retryButton.setText("Try again");
    }

    @FXML
    private void retry() {
        retryButton.setDisable(true);
        retryButton.setText("Connecting...");
        FriendEvents.retryNow();
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/notification/NotificationService.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishclient.notification;

import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.IOException;

/**
 *
 * @author ranamustafa
 */
public class NotificationService {

    public JsonArray listNotifications() {
        String response = send("NOTIFICATION_LIST", "");
        return response.startsWith("[")
                ? JsonParser.parseString(response).getAsJsonArray()
                : new JsonArray();
    }

    public void markRead(long notificationId) {
        send("NOTIFICATION_MARK_READ", "{\"notificationId\":" + notificationId + "}");
    }

    public int countUnreadNotifications() {
        String response = send("NOTIFICATION_UNREAD_COUNT", "");
        return response.matches("\\d+") ? Integer.parseInt(response) : 0;
    }

    private String send(String action, String payload) {
        try (ServerConnection connection = new ServerConnection()) {
            connection.sendLine(action + "|" + Session.getCurrentUser().id() + "|" + payload);
            String response = connection.readLine();
            System.out.println(action + " -> " + response);
            return response == null ? "" : response;
        } catch (IOException e) {
            System.out.println("Cannot reach the server: " + e.getMessage());
            return "";
        }
    }

    public void delete(long notificationId) {
        send("NOTIFICATION_DELETE", "{\"notificationId\":" + notificationId + "}");
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/Launcher.java
````java
package com.mycompany.iwishclient;

import javafx.application.Application;

/**
 * Plain entry point for the packaged client jar. Launching a class that does
 * not extend {@link Application} avoids the "JavaFX runtime components are
 * missing" error when the jar is started with {@code java -jar}.
 */
public final class Launcher {

    private Launcher() {
    }

    public static void main(String[] args) {
        Application.launch(App.class, args);
    }
}
````

## File: IWishClient/src/main/java/module-info.java
````java
module com.mycompany.iwishclient {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires java.base;
    requires Common;
    requires com.google.gson;
    opens com.mycompany.iwishclient to javafx.fxml;
    opens com.mycompany.iwishclient.layout to javafx.fxml;
    opens com.mycompany.iwishclient.auth to javafx.fxml;
    opens com.mycompany.iwishclient.celebration to javafx.fxml;
    opens com.mycompany.iwishclient.friend to javafx.fxml;
    opens com.mycompany.iwishclient.chat to javafx.fxml;
    opens com.mycompany.iwishclient.feature.wishlist to javafx.fxml;
    opens com.mycompany.iwishclient.feature.catalog to javafx.fxml;
    opens com.mycompany.iwishclient.notification to javafx.fxml;
    exports com.mycompany.iwishclient;
}
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/features/wishlist/my-wish-list.fxml
````
<?xml version="1.0" encoding="UTF-8"?>
<?import javafx.scene.control.*?>
<?import javafx.scene.image.Image?>
<?import javafx.scene.image.ImageView?>
<?import javafx.scene.layout.*?>
<StackPane xmlns:fx="http://javafx.com/fxml/1"
           fx:controller="com.mycompany.iwishclient.feature.wishlist.MyWishListController"
           style="-fx-padding: 8 40 24 40;">  
    <VBox fx:id="createPane" alignment="CENTER" spacing="14" maxWidth="480" maxHeight="-Infinity" styleClass="card">
        <ImageView fitWidth="110" preserveRatio="true">
            <image>
                <Image url="@../../../images/wrapped-gift.png" />
            </image>
        </ImageView>
        <Label styleClass="heading" text="What are you wishing for?"/>
        <Label styleClass="muted" text="Give your list a name, then pick gifts from the catalog."/>
        <TextField fx:id="titleField" promptText="List name" onAction="#save"/>
        <Label fx:id="errorLabel" visible="false" managed="false"
               style="-fx-text-fill: #d32f2f;"/>
        <Button fx:id="saveButton" styleClass="button-primary" maxWidth="Infinity" onAction="#save"/>
    </VBox>
    <VBox fx:id="listPane" spacing="20">
        <HBox alignment="CENTER_LEFT" spacing="12">
            <VBox HBox.hgrow="ALWAYS">
                <Label fx:id="title" styleClass="heading-small"/>
                <Label fx:id="subtitle" styleClass="muted"/>
            </VBox>
            <Button styleClass="button-secondary" text="Rename" onAction="#rename"/>
            <Button fx:id="deleteButton" styleClass="button-danger" onAction="#delete"/>
            <Button styleClass="button-primary" text="Add a wish" onAction="#addWish"/>
        </HBox>
        <Label fx:id="feedbackLabel" managed="false" visible="false" wrapText="true"/>
        <ScrollPane fitToWidth="true" VBox.vgrow="ALWAYS" styleClass="hidden-scroll" style="-fx-background-color: transparent; -fx-background: #eef5f1;">
            <FlowPane fx:id="cards" hgap="24" vgap="24"/>
        </ScrollPane>
    </VBox>
</StackPane>
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/auth/AuthActions.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.auth;

/**
 *
 * @author youssef adly
 */
public class AuthActions {
    public static final String AUTH_REGISTER = "AUTH_REGISTER";
    public static final String AUTH_LOGIN = "AUTH_LOGIN";
    private AuthActions() {
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/auth/AuthHandler.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.auth;

import com.mycompany.iwishserver.RequestHandler;
import java.time.LocalDate;

/**
 *
 * @author youssef adly
 */
public class AuthHandler implements RequestHandler {
    private final AuthService service = new AuthService();
    @Override
    public boolean supports(String action) {
        return AuthActions.AUTH_REGISTER.equals(action)
                || AuthActions.AUTH_LOGIN.equals(action);
    }
    @Override
    public String handle(long userId, String action, String payload) {
        String[] parts = payload == null ? new String[0] : payload.split("\\|", -1);
        if (AuthActions.AUTH_REGISTER.equals(action)) {
            if (parts.length < 3) {
                return "INVALID_INPUT";
            }
            String displayName = parts[0];
            String email = parts[1];
            String password = parts[2];
            LocalDate birthdate = (parts.length > 3 && !parts[3].isBlank())
                    ? LocalDate.parse(parts[3].trim())
                    : null;
            String avatar = (parts.length > 4 && !parts[4].isBlank()) ? parts[4].trim() : "fox";
            return service.register(displayName, email, password, birthdate, avatar);
        }
        if (AuthActions.AUTH_LOGIN.equals(action)) {
            if (parts.length < 2) {
                return "INVALID_INPUT";
            }
            return service.login(parts[0], parts[1]);
        }
        return "UNKNOWN_ACTION:" + action;
    }
    
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/auth/AuthService.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.auth;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.util.Locale;
import com.mycompany.iwishserver.db.Database;

/**
 *
 * @author youssef adly
 */
public class AuthService {

    private static final String CHECK_EMAIL_SQL
            = "SELECT 1 FROM user_app WHERE email = ? LIMIT 1";
    private static final String FIND_AVATAR_BY_NAME_SQL
            = "SELECT avatar_id, name, image FROM avatar WHERE LOWER(name) = ? LIMIT 1";
    private static final String FIND_DEFAULT_AVATAR_SQL
            = "SELECT avatar_id, name, image FROM avatar ORDER BY avatar_id LIMIT 1";
    private static final String INSERT_USER_SQL
            = "INSERT INTO user_app (email, password, display_name, birthdate, avatar_id) VALUES (?, ?, ?, ?, ?)";
    private static final String LOGIN_SQL
            = "SELECT u.user_id, u.password, u.display_name, u.is_active, "
            + "a.avatar_id, a.name AS avatar_name, a.image AS avatar_image "
            + "FROM user_app u LEFT JOIN avatar a ON u.avatar_id = a.avatar_id "
            + "WHERE u.email = ? LIMIT 1";

    public String register(String displayName, String email, String password, LocalDate birthdate, String avatar) {
        String normalizedEmail = email == null ? "" : email.trim().toLowerCase(Locale.ROOT);
        String normalizedName = displayName == null ? "" : displayName.trim();
        String normalizedAvatar = (avatar == null || avatar.isBlank()) ? "fox" : avatar.trim().toLowerCase(Locale.ROOT);
        if (normalizedName.isEmpty() || normalizedEmail.isEmpty() || password == null || password.isEmpty()) {
            return "INVALID_INPUT";
        }
        try (Connection conn = Database.getConnection()) {
            if (emailExists(conn, normalizedEmail)) {
                return "EMAIL_EXISTS";
            }
            AvatarRow avatarRow = findAvatar(conn, normalizedAvatar);
            long userId = insertUser(conn, normalizedEmail, password, normalizedName, birthdate, avatarRow.id());
            return formatOkResponse(userId, normalizedName, avatarRow);
        } catch (SQLException ex) {
            return "DB_ERROR";
        }
    }

    public String login(String email, String password) {
        String normalizedEmail = email == null ? "" : email.trim().toLowerCase(Locale.ROOT);
        if (normalizedEmail.isEmpty() || password == null || password.isEmpty()) {
            return "INVALID_INPUT";
        }
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(LOGIN_SQL)) {
            ps.setString(1, normalizedEmail);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return "INVALID_CREDENTIALS";
                }
                String storedPassword = rs.getString("password");
                if (!password.equals(storedPassword)) {
                    return "INVALID_CREDENTIALS";
                }
                if (!rs.getBoolean("is_active")) {
                    return "ACCOUNT_DISABLED";
                }
                long userId = rs.getLong("user_id");
                String displayName = rs.getString("display_name");
                long avatarId = rs.getLong("avatar_id");
                String avatarName = rs.getString("avatar_name");
                String avatarImage = rs.getString("avatar_image");
                if (avatarName == null || avatarName.isBlank()) {
                    avatarName = "fox";
                }
                if (avatarImage == null) {
                    avatarImage = "";
                }
                return formatOkResponse(userId, displayName, new AvatarRow(avatarId, avatarName, avatarImage));
            }
        } catch (SQLException ex) {
            return "DB_ERROR";
        }
    }

    private boolean emailExists(Connection conn, String email) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(CHECK_EMAIL_SQL)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private AvatarRow findAvatar(Connection conn, String avatarName) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(FIND_AVATAR_BY_NAME_SQL)) {
            ps.setString(1, avatarName);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new AvatarRow(rs.getLong("avatar_id"), rs.getString("name"), rs.getString("image"));
                }
            }
        }
        try (PreparedStatement ps = conn.prepareStatement(FIND_DEFAULT_AVATAR_SQL);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return new AvatarRow(rs.getLong("avatar_id"), rs.getString("name"), rs.getString("image"));
            }
        }
        throw new SQLException("No avatars found in avatar table.");
    }

    private long insertUser(Connection conn, String email, String password, String displayName, LocalDate birthdate, long avatarId)
            throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(INSERT_USER_SQL, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, email);
            ps.setString(2, password);
            ps.setString(3, displayName);
            if (birthdate != null) {
                ps.setDate(4, Date.valueOf(birthdate));
            } else {
                ps.setNull(4, Types.DATE);
            }
            ps.setLong(5, avatarId);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getLong(1);
                }
            }
            throw new SQLException("Creating user failed, no ID obtained.");
        }
    }

    private String formatOkResponse(long userId, String displayName, AvatarRow avatar) {
        return "OK|" + userId + "|" + displayName + "|" + avatar.id() + "|" + avatar.name() + "|" + avatar.image();
    }

    private record AvatarRow(long id, String name, String image) {
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/catalog/CatalogHandler.java
````java
package com.mycompany.iwishserver.catalog;

import com.mycompany.common.model.CatalogItemDto;
import com.mycompany.iwishserver.RequestHandler;
import java.util.Base64;
import java.util.List;

public class CatalogHandler implements RequestHandler {

    private final CatalogService service = new CatalogService();

    @Override
    public boolean supports(String action) {
        return CatalogActions.CATALOG_LIST.equals(action)
                || CatalogActions.CATALOG_PICTURE.equals(action);
    }

    @Override
    public String handle(long userId, String action, String payload) {
        if (userId <= 0) {
            return "INVALID_INPUT";
        }
        try {
            if (CatalogActions.CATALOG_LIST.equals(action)) {
                return list(payload);
            }
            if (CatalogActions.CATALOG_PICTURE.equals(action)) {
                return picture(Long.parseLong(payload.trim()));
            }
            return "UNKNOWN_ACTION:" + action;
        } catch (NumberFormatException ex) {
            return "INVALID_INPUT";
        } catch (RuntimeException ex) {
            return "ERROR";
        }
    }

    private String list(String search) {
        List<CatalogItemDto> items = service.findVisible(search);
        if (items.isEmpty()) {
            return "EMPTY";
        }
        StringBuilder result = new StringBuilder();
        for (CatalogItemDto item : items) {
            if (result.length() > 0) {
                result.append(';');
            }
            byte[] picture = CatalogPictureService.get(item.itemId());
            result.append(item.itemId()).append('|')
                    .append(escape(item.name())).append('|')
                    .append(escape(item.description())).append('|')
                    .append(escape(item.category())).append('|')
                    .append(item.price().toPlainString()).append('|')
                    .append(picture != null && picture.length > 0 ? 1 : 0).append('|')
                    .append(escape(item.image()));
        }
        return "OK|" + result;
    }

    private String picture(long itemId) {
        byte[] data = CatalogPictureService.get(itemId);
        return data == null || data.length == 0
                ? "NONE"
                : "OK|" + Base64.getEncoder().encodeToString(data);
    }

    private String escape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("|", " ").replace(";", " ")
                .replace("\r", " ").replace("\n", " ").trim();
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/chat/ChatActions.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.chat;

/**
 *
 * @author youssef adly
 */
public class ChatActions {

    public static final String CHAT_SEND = "CHAT_SEND";
    public static final String CHAT_HISTORY = "CHAT_HISTORY";
    public static final String CHAT_MESSAGE = "CHAT_MESSAGE";
    public static final String CHAT_SUMMARY = "CHAT_SUMMARY";
    public static final String CHAT_MARK_READ = "CHAT_MARK_READ";

    private ChatActions() {
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/chat/GiftChatHandler.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.chat;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishserver.OnlineClients;
import com.mycompany.iwishserver.RequestHandler;

/**
 *
 * @author ranamustafa
 */
public class GiftChatHandler implements RequestHandler {

    private static final String LIST = "GIFT_LIST";
    private static final String SEND = "GIFT_SEND";
    private static final String HISTORY = "GIFT_HISTORY";
    private static final String MARK_READ = "GIFT_MARK_READ";
    private static final String MESSAGE = "GIFT_MESSAGE";

    private final GiftChatService service = new GiftChatService();

    @Override
    public boolean supports(String action) {
        return LIST.equals(action) || SEND.equals(action)
                || HISTORY.equals(action) || MARK_READ.equals(action);
    }

    @Override
    public String handle(long userId, String action, String payload) {
        try {
            if (LIST.equals(action)) {
                return service.list(userId);
            }
            JsonObject data = JsonParser.parseString(payload).getAsJsonObject();
            long wishItemId = data.get("wishItemId").getAsLong();
            switch (action) {
                case SEND: {
                    String result = service.send(userId, wishItemId, data.get("body").getAsString());
                    if (result.startsWith("{")) {
                        for (long memberId : service.members(wishItemId)) {
                            if (memberId != userId) {
                                OnlineClients.sendToUser(memberId, MESSAGE + "|" + result);
                            }
                        }
                    }
                    return result;
                }
                case HISTORY: {
                    long before = data.has("beforeMessageId") ? data.get("beforeMessageId").getAsLong() : 0;
                    int limit = data.has("limit") ? data.get("limit").getAsInt() : 50;
                    return service.history(userId, wishItemId, before, limit);
                }
                case MARK_READ:
                    return service.markRead(userId, wishItemId);
                default:
                    return "UNKNOWN_ACTION:" + action;
            }
        } catch (RuntimeException ex) {
            return "INVALID_INPUT";
        }
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/friend/FriendHandler.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.friend;

import com.mycompany.iwishserver.RequestHandler;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishserver.Notifier;

/**
 *
 * @author ranamustafa
 */
public class FriendHandler implements RequestHandler {

    private final FriendService service = new FriendService();

    @Override
    public boolean supports(String action) {
        switch (action) {
            case FriendActions.FRIEND_LIST:
            case FriendActions.FRIEND_REQUEST_LIST:
            case FriendActions.FRIEND_REQUEST_SEND:
            case FriendActions.FRIEND_REQUEST_RESPOND:
            case FriendActions.FRIEND_REMOVE:
            case FriendActions.FRIEND_SEARCH:
                return true;
            default:
                return false;
        }
    }

    @Override
    public String handle(long userId, String action, String payload) {
        try {
            switch (action) {
                case FriendActions.FRIEND_LIST:
                    return service.listFriends(userId);
                case FriendActions.FRIEND_REQUEST_LIST:
                    return service.listRequests(userId);
                case FriendActions.FRIEND_REQUEST_SEND: {
                    long other = read(payload).get("userId").getAsLong();
                    return announce(service.sendRequest(userId, other), userId, other);
                }
                case FriendActions.FRIEND_REQUEST_RESPOND: {
                    JsonObject data = read(payload);
                    long other = data.get("userId").getAsLong();
                    return announce(service.respondToRequest(other, userId, data.get("accept").getAsBoolean()), userId, other);
                }
                case FriendActions.FRIEND_REMOVE: {
                    long other = read(payload).get("userId").getAsLong();
                    String result = announce(service.removeFriend(userId, other), userId, other);
                    if ("OK".equals(result)) {
                        Notifier.broadcast("WISHLIST_CHANGED");
                    }
                    return result;
                }
                case FriendActions.FRIEND_SEARCH:
                    return service.searchUsers(userId, read(payload).get("query").getAsString());

                default:
                    return "UNKNOWN_ACTION:" + action;
            }
        } catch (RuntimeException ex) {
            return "INVALID_INPUT";
        }

    }

    private JsonObject read(String payload) {
        return JsonParser.parseString(payload).getAsJsonObject();
    }

    private String announce(String result, long me, long other) {
        if ("OK".equals(result)) {
            Notifier.push(me, "FRIENDS_CHANGED");
            Notifier.push(other, "FRIENDS_CHANGED");
        }
        return result;

    }

}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/notification/NotificationActions.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.notification;

/**
 *
 * @author ranamustafa
 */
public class NotificationActions {
    public static final String NOTIFICATION_LIST = "NOTIFICATION_LIST";
    public static final String NOTIFICATION_MARK_READ = "NOTIFICATION_MARK_READ";
    public static final String NOTIFICATION_UNREAD_COUNT = "NOTIFICATION_UNREAD_COUNT";
    public static final String NOTIFICATION_DELETE = "NOTIFICATION_DELETE";
    
    private NotificationActions() {
    }
    
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/wishlist/WishListActions.java
````java
package com.mycompany.iwishserver.wishlist;

public final class WishListActions {
    public static final String WISH_LIST_GET = "WISH_LIST_GET";
    public static final String WISH_LIST_SAVE = "WISH_LIST_SAVE";
    public static final String WISH_LIST_DELETE = "WISH_LIST_DELETE";
    public static final String WISH_ITEMS_GET = "WISH_ITEMS_GET";
    public static final String WISH_ITEM_ADD = "WISH_ITEM_ADD";
    public static final String WISH_ITEM_REMOVE = "WISH_ITEM_REMOVE";
    public static final String WISH_CELEBRATION_GET = "WISH_CELEBRATION_GET";
    public static final String FRIEND_WISH_LIST_GET = "FRIEND_WISH_LIST_GET";
    public static final String FRIEND_WISH_ITEMS_GET = "FRIEND_WISH_ITEMS_GET";

    private WishListActions() {
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/Launcher.java
````java
package com.mycompany.iwishserver;

import javafx.application.Application;

/**
 * Plain entry point for the packaged server jar. Launching a class that does
 * not extend {@link Application} avoids the "JavaFX runtime components are
 * missing" error when the jar is started with {@code java -jar}.
 */
public final class Launcher {

    private Launcher() {
    }

    public static void main(String[] args) {
        Application.launch(App.class, args);
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/OnlineClients.java
````java
package com.mycompany.iwishserver;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

public final class OnlineClients {

    private static final ConcurrentHashMap<Long, ClientHandler> ONLINE = new ConcurrentHashMap<>();

    private OnlineClients() {
    }

    public static void register(long userId, ClientHandler handler) {
        if (userId > 0 && handler != null) {
            ONLINE.put(userId, handler);
        }
    }

    public static void unregister(long userId, ClientHandler handler) {
        if (userId > 0 && handler != null) {
            ONLINE.remove(userId, handler);
        }
    }

    public static boolean isOnline(long userId) {
        return userId > 0 && ONLINE.containsKey(userId);
    }

    public static boolean sendToUser(long userId, String line) {
        if (userId <= 0 || line == null) {
            return false;
        }
        ClientHandler handler = ONLINE.get(userId);
        if (handler == null) {
            return false;
        }
        try {
            handler.sendLine(line);
            return true;
        } catch (IOException ex) {
            ONLINE.remove(userId, handler);
            return false;
        }
    }
}
````

## File: IWishServer/src/main/resources/com/mycompany/iwishserver/css/style.css
````css
@font-face {
    src: url("../fonts/Rubik-Regular.ttf");
}
@font-face {
    src: url("../fonts/Rubik-Medium.ttf");
}
@font-face {
    src: url("../fonts/BalooBhaijaan2-Bold.ttf");
}

@font-face {
    font-family: "Baloo Bhaijaan 2 ExtraBold";
    src: url("../fonts/BalooBhaijaan2-ExtraBold.ttf");
}

.root {
    -fx-font-family: "Rubik";
    -fx-font-size: 15px;
    -fx-focus-color: transparent;
    -fx-faint-focus-color: transparent;
    -fx-accent: #0e6b57;
}
.window {
    -fx-background-color: #eef5f1;
    -fx-padding: 24 32 32 32;
    -fx-spacing: 20;
}
.label {
    -fx-text-fill: #16312c;
}
.title {
    -fx-font-family: "Baloo Bhaijaan 2 ExtraBold";
    -fx-font-size: 34px;
    -fx-label-padding: 4 0 4 0;
}
.heading {
    -fx-font-family: "Baloo Bhaijaan 2";
    -fx-font-weight: bold;
    -fx-font-size: 22px;
    -fx-label-padding: 3 0 3 0;
}
.strong {
    -fx-font-family: "Rubik Medium";
}
.field-label {
    -fx-font-family: "Baloo Bhaijaan 2";
    -fx-font-weight: bold;
    -fx-font-size: 15px;
    -fx-label-padding: 4 0 4 0;
}
.muted {
    -fx-text-fill: #546b65;
    -fx-font-size: 13px;
}

.panel {
    -fx-background-color: white;
    -fx-background-radius: 16;
    -fx-padding: 24;
    -fx-spacing: 14;
}
.form-scroll .panel {
    -fx-padding: 14 24 10 24;
    -fx-spacing: 7;
}
.form-scroll .panel .heading {
    -fx-font-size: 20px;
    -fx-label-padding: 0;
}
.form-scroll .panel .field-label {
    -fx-label-padding: 0;
}
.problem {
    -fx-background-color: #fff1cf;
    -fx-background-radius: 12;
    -fx-border-color: #f2d27a;
    -fx-border-radius: 12;
    -fx-padding: 12 18 12 18;
}

/* Buttons */
.button {
    -fx-background-insets: 0;
    -fx-background-radius: 10;
    -fx-border-radius: 10;
    -fx-font-family: "Rubik Medium";
    -fx-min-height: 44;
    -fx-padding: 0 20 0 20;
    -fx-cursor: hand;
}
.primary {
    -fx-background-color: #0e6b57;
    -fx-text-fill: white;
}
.primary:hover {
    -fx-background-color: #0a4f40;
}
.primary:disabled {
    -fx-opacity: 1;
    -fx-background-color: #cfe1d8;
    -fx-text-fill: #5d746d;
}
.primary.form-inactive {
    -fx-opacity: 1;
    -fx-background-color: #cfe1d8;
    -fx-text-fill: #5d746d;
}
.primary.form-inactive:hover {
    -fx-background-color: #c2d8ce;
}
.secondary {
    -fx-background-color: white;
    -fx-border-color: #d3e1db;
    -fx-text-fill: #16312c;
}
.secondary:hover {
    -fx-background-color: #dcefe6;
}
.danger {
    -fx-background-color: white;
    -fx-border-color: #d43a33;
    -fx-text-fill: #d43a33;
}
.danger:hover {
    -fx-background-color: #fde1df;
}
.danger:disabled {
    -fx-opacity: 1;
    -fx-background-color: #cfe1d8;
    -fx-border-color: transparent;
    -fx-text-fill: #5d746d;
}
.link-button {
    -fx-background-color: transparent;
    -fx-text-fill: #d43a33;
    -fx-padding: 0;
    -fx-min-height: 0;
    -fx-font-size: 13px;
    -fx-underline: true;
}

/* Inputs */
.text-field, .combo-box {
    -fx-background-color: white;
    -fx-background-insets: 0;
    -fx-background-radius: 10;
    -fx-border-color: #d3e1db;
    -fx-border-radius: 10;
    -fx-min-height: 44;
}
.text-field {
    -fx-padding: 0 14 0 14;
    -fx-text-fill: #16312c;
    -fx-prompt-text-fill: #546b65;
    -fx-highlight-fill: #dcefe6;
    -fx-highlight-text-fill: #16312c;
}
.text-field:focused, .combo-box:focused {
    -fx-border-color: #0e6b57;
    -fx-border-width: 2;
}
.field-error {
    -fx-text-fill: #d43a33;
    -fx-font-size: 12px;
    -fx-label-padding: 0;
}
.text-field.input-invalid, .combo-box.input-invalid,
.text-field.input-invalid:focused, .combo-box.input-invalid:focused {
    -fx-border-color: #d43a33;
    -fx-border-width: 2;
}
.combo-box {
    -fx-cursor: hand;
}
.combo-box > .list-cell {
    -fx-padding: 10 14 10 14;
    -fx-background-color: transparent;
    -fx-text-fill: #16312c;
}
.combo-box > .arrow-button {
    -fx-background-color: transparent;
}
.combo-box > .arrow-button > .arrow {
    -fx-background-color: #546b65;
}

/* Tabs shown as pills */
.tab-pane > .tab-header-area {
    -fx-padding: 0 0 8 0;
}
.tab-pane > .tab-header-area > .tab-header-background {
    -fx-background-color: transparent;
}
.tab-pane .tab {
    -fx-background-color: transparent;
    -fx-background-radius: 10;
    -fx-padding: 10 20 10 20;
    -fx-cursor: hand;
}
.tab-pane .tab:selected {
    -fx-background-color: #dcefe6;
}
.tab-pane .tab .tab-label {
    -fx-font-family: "Baloo Bhaijaan 2";
    -fx-font-weight: bold;
    -fx-font-size: 14px;
    -fx-label-padding: 0;
    -fx-alignment: CENTER;
    -fx-text-fill: #546b65;
}
.tab-pane .tab:selected .tab-label {
    -fx-text-fill: #16312c;
}
.tab-pane .tab .focus-indicator {
    -fx-border-color: transparent;
}
.tab-page {
    -fx-padding: 16 0 0 0;
}

/* Lists */
.list-view {
    -fx-background-color: transparent;
    -fx-background-insets: 0;
    -fx-padding: 0;
}
.list-cell {
    -fx-background-color: transparent;
    -fx-text-fill: #16312c;
    -fx-font-size: 14px;
    -fx-padding: 4 0 4 0;
}
.row {
    -fx-background-color: #eef5f1;
    -fx-background-radius: 12;
    -fx-padding: 10 14 10 14;
}
/* The open drop-down needs its own solid background */
.combo-box-popup .list-view {
    -fx-background-color: white;
    -fx-background-radius: 10;
    -fx-border-color: #d3e1db;
    -fx-border-radius: 10;
    -fx-padding: 6;
    -fx-effect: dropshadow(gaussian, rgba(22, 49, 44, 0.18), 16, 0, 0, 4);
}
.combo-box-popup .list-view .list-cell {
    -fx-background-color: white;
    -fx-background-radius: 6;
    -fx-padding: 8 12 8 12;
}
.combo-box-popup .list-view .list-cell:filled:hover, .combo-box-popup .list-view .list-cell:filled:selected {
    -fx-background-color: #dcefe6;
    -fx-text-fill: #16312c;
}

/* Picture tile */
.picture-button {
    -fx-background-color: #f2f8f5;
    -fx-background-radius: 12;
    -fx-border-color: #7fb8a6;
    -fx-border-radius: 12;
    -fx-border-width: 2;
    -fx-border-style: segments(6, 5);
    -fx-padding: 0;
    -fx-min-width: 124;
    -fx-pref-width: 124;
    -fx-max-width: 124;
    -fx-min-height: 84;
    -fx-pref-height: 84;
    -fx-max-height: 84;
}
.picture-button:hover {
    -fx-background-color: #dcefe6;
}

.picture-button.input-invalid, .picture-button.input-invalid:hover {
    -fx-border-color: #d43a33;
    -fx-border-width: 2;
}

.picture-icon {
    -fx-fill: transparent;
    -fx-stroke: #0e6b57;
    -fx-stroke-width: 2;
    -fx-stroke-line-cap: round;
    -fx-stroke-line-join: round;
}

/* Scrolling: transparent, thin bar without arrows */
.form-scroll, .form-scroll > .viewport {
    -fx-background-color: transparent;
    -fx-background-insets: 0;
    -fx-padding: 0;
}
.scroll-bar:vertical {
    -fx-background-color: transparent;
    -fx-pref-width: 8;
}
.scroll-bar:vertical .track {
    -fx-background-color: transparent;
}
.scroll-bar:vertical .thumb {
    -fx-background-color: #d3e1db;
    -fx-background-radius: 4;
}
.scroll-bar .increment-button, .scroll-bar .decrement-button {
    -fx-padding: 0;
}
.scroll-bar .increment-arrow, .scroll-bar .decrement-arrow {
    -fx-padding: 0;
    -fx-shape: " ";
}

.picture-remove {
    -fx-background-color: #d43a33;
    -fx-background-radius: 12;
    -fx-text-fill: white;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 14px;
    -fx-min-width: 24;
    -fx-pref-width: 24;
    -fx-min-height: 24;
    -fx-pref-height: 24;
    -fx-padding: 0;
    -fx-cursor: hand;
    -fx-translate-x: 6;
    -fx-translate-y: -6;
}
.picture-remove:hover {
    -fx-background-color: #b52f29;
}

.muted.picture-text-error {
    -fx-text-fill: #d43a33;
}

/* Same overlay as the client's "Connection lost" screen */
.button-accent {
    -fx-background-color: #d43a33;
    -fx-background-insets: 0;
    -fx-background-radius: 10;
    -fx-border-color: transparent;
    -fx-text-fill: white;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 15px;
    -fx-pref-height: 44;
    -fx-min-height: 44;
    -fx-padding: 11 20 11 20;
    -fx-cursor: hand;
}
.button-accent:hover {
    -fx-background-color: #a82a25;
}
.offline-overlay {
    -fx-background-color: rgba(22, 49, 44, 0.72);
}
.offline-card {
    -fx-background-color: white;
    -fx-background-radius: 20;
    -fx-padding: 36 36 24 36;
    -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.25), 30, 0, 0, 10);
}
.offline-icon {
    -fx-background-color: #ffc53d;
    -fx-background-radius: 999;
    -fx-min-width: 68;
    -fx-min-height: 68;
    -fx-max-height: 68;
}
.offline-title {
    -fx-font-family: "Baloo Bhaijaan 2";
    -fx-font-size: 24px;
}
.offline-text {
    -fx-text-fill: #5c6f68;
}
.offline-hint {
    -fx-text-fill: #5c6f68;
    -fx-font-size: 12px;
}
````

## File: IWishServer/src/main/resources/com/mycompany/iwishserver/fxml/server.fxml
````
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.Button?>
<?import javafx.scene.control.ComboBox?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.ListView?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.control.Tab?>
<?import javafx.scene.control.TabPane?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.image.Image?>
<?import javafx.scene.image.ImageView?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.StackPane?>
<?import javafx.scene.shape.SVGPath?>
<?import javafx.scene.layout.Region?>
<?import javafx.scene.layout.VBox?>

<StackPane xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.mycompany.iwishserver.ServerController">
    <VBox styleClass="window">
    <HBox alignment="CENTER_LEFT" spacing="14">
        <ImageView fitWidth="35" preserveRatio="true"><image><Image url="@../images/bow.png" /></image></ImageView>
        <Label minWidth="-Infinity" styleClass="title" text="i-Wish server" />
        <Region HBox.hgrow="ALWAYS" />
        <Button fx:id="startButton" defaultButton="false" minWidth="-Infinity" onAction="#onStart" styleClass="primary" text="Start" />
        <Button fx:id="stopButton" minWidth="-Infinity" onAction="#onStop" styleClass="danger" text="Stop" />
    </HBox>
    <TabPane tabClosingPolicy="UNAVAILABLE" VBox.vgrow="ALWAYS">
        <Tab fx:id="catalogTab" text="Catalog">
            <HBox spacing="24" styleClass="tab-page">
                <VBox styleClass="panel" HBox.hgrow="ALWAYS">
                    <Label styleClass="heading" text="All gifts in the catalog" />
                    <TextField fx:id="searchField" promptText="Search by name or category" />
                    <Label fx:id="catalogMessage" wrapText="true" />
                    <ListView fx:id="catalogList" focusTraversable="false" minHeight="80" prefHeight="300" VBox.vgrow="ALWAYS">
                        <placeholder><Label fx:id="catalogEmpty" styleClass="muted" text="Start the server to see the catalog." /></placeholder>
                    </ListView>
                </VBox>
                <!-- Scrolls only when the window is too short for the whole form. -->
                <ScrollPane fitToHeight="true" fitToWidth="true" hbarPolicy="NEVER" maxWidth="408" minWidth="408" prefWidth="408" styleClass="form-scroll">
                    <VBox maxWidth="400" minWidth="400" prefWidth="400" styleClass="panel">
                        <Label styleClass="heading" text="Add a gift to the catalog" />
                        <VBox spacing="2"><Label styleClass="field-label" text="Name" /><TextField fx:id="nameField" /><Label fx:id="nameError" styleClass="field-error" wrapText="true" managed="false" visible="false" /></VBox>
                        <VBox spacing="4"><Label styleClass="field-label" text="Description (optional)" /><TextField fx:id="descriptionField" /></VBox>
                        <HBox spacing="12">
                            <VBox spacing="2" HBox.hgrow="ALWAYS"><Label styleClass="field-label" text="Category" /><ComboBox fx:id="categoryBox" maxWidth="Infinity" promptText="Choose" /><Label fx:id="categoryError" styleClass="field-error" wrapText="true" managed="false" visible="false" /></VBox>
                            <VBox spacing="2" HBox.hgrow="ALWAYS"><Label styleClass="field-label" text="Price in EGP" /><TextField fx:id="priceField" /><Label fx:id="priceError" styleClass="field-error" wrapText="true" managed="false" visible="false" /></VBox>
                        </HBox>
                            <VBox spacing="4">
                            <Label styleClass="field-label" text="Picture" />
                            <HBox alignment="CENTER_LEFT" spacing="14">
                                <StackPane minWidth="124" prefWidth="124" maxWidth="124" minHeight="84" prefHeight="84" maxHeight="84">
                                    <Button fx:id="pictureButton" accessibleText="Choose a picture" mnemonicParsing="false" onAction="#choosePicture" styleClass="picture-button">
                                        <graphic>
                                            <StackPane>
                                                <SVGPath fx:id="pictureIcon" content="M16 5h6 M19 2v6 M21 11.5V19a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h7.5 M21 15l-3.086-3.086a2 2 0 0 0-2.828 0L6 21 M7 9a2 2 0 1 0 4 0a2 2 0 1 0-4 0" scaleX="1.3" scaleY="1.3" styleClass="picture-icon" />
                                           <ImageView fx:id="picturePreview" fitWidth="120" fitHeight="80" preserveRatio="false" />                                            </StackPane>
                                        </graphic>
                                    </Button>
                                    <Button fx:id="removePictureButton" managed="false" mnemonicParsing="false" onAction="#removePicture" styleClass="picture-remove" text="✕" visible="false" StackPane.alignment="TOP_RIGHT" />
                                </StackPane>
                                <VBox spacing="6" HBox.hgrow="ALWAYS">
                                <Label fx:id="pictureText" styleClass="muted" text="Click the picture to choose a photo from this computer." wrapText="true" />
                                </VBox>
                             </HBox>
                        </VBox>
                        <Label fx:id="formMessage" wrapText="true" />
                        <Button fx:id="addButton" maxWidth="Infinity" onAction="#onAdd" styleClass="primary" text="Add to catalog" />
                    </VBox>
                </ScrollPane>
            </HBox>
        </Tab>
        <Tab fx:id="usersTab" text="Online users">
            <HBox spacing="24" styleClass="tab-page">
                <VBox styleClass="panel" HBox.hgrow="ALWAYS">
                    <Label styleClass="heading" text="Online now" />
                    <ScrollPane fitToWidth="true" hbarPolicy="NEVER" styleClass="form-scroll" VBox.vgrow="ALWAYS">
                        <VBox fx:id="onlineBox" spacing="10" />
                    </ScrollPane>
                </VBox>
                <VBox styleClass="panel" HBox.hgrow="ALWAYS">
                    <Label styleClass="heading" text="Activity" />
                    <ListView fx:id="activity" focusTraversable="false" minHeight="60" prefHeight="200" VBox.vgrow="ALWAYS" />
                </VBox>
            </HBox>
        </Tab>
    </TabPane>
</VBox>
    <StackPane fx:id="problem" styleClass="offline-overlay" visible="false">
        <VBox alignment="CENTER" spacing="14" maxWidth="420" maxHeight="-Infinity" styleClass="offline-card">
            <StackPane maxWidth="-Infinity" styleClass="offline-icon">
                <ImageView fitHeight="30" fitWidth="30" preserveRatio="true"><image><Image url="@../images/icon-retry.png" /></image></ImageView>
            </StackPane>
            <Label fx:id="problemTitle" styleClass="offline-title" />
            <Label fx:id="problemText" styleClass="offline-text" textAlignment="CENTER" wrapText="true" />
            <Button fx:id="problemButton" maxWidth="Infinity" onAction="#retryStart" styleClass="button-accent" />
            <Button maxWidth="Infinity" onAction="#closeProblem" styleClass="secondary" text="Close" />
        </VBox>
    </StackPane>
</StackPane>
````

## File: pom.xml
````xml
<?xml version="1.0" encoding="UTF-8" standalone="no"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
      
  <modelVersion>4.0.0</modelVersion>
      
  <groupId>com.mycompany</groupId>
      
  <artifactId>i-Wish</artifactId>
      
  <version>1.0-SNAPSHOT</version>
      
  <packaging>pom</packaging>
      
  <modules>
    <module>Common</module>
    <module>IWishServer</module>
    <module>IWishClient</module>
  </modules>
      
  <properties>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    <maven.compiler.release>17</maven.compiler.release>
  </properties>
  
</project>
````

## File: db/02_seed_catalog.sql
````sql
-- i-Wish seed data: avatars + catalog items. Safe to run more than once.
USE iwish;

INSERT IGNORE INTO avatar (avatar_id, name, image) VALUES
  (1, 'Gift', 'avatar-gift.png'),
  (2, 'Cat', 'avatar-cat.png'),
  (3, 'Fox', 'avatar-fox.png'),
  (4, 'Panda', 'avatar-panda.png'),
  (5, 'Rabbit', 'avatar-rabbit.png'),
  (6, 'Owl', 'avatar-owl.png'),
  (7, 'Penguin', 'avatar-penguin.png'),
  (8, 'Lion', 'avatar-lion.png');

INSERT INTO catalog_item (name, description, category, price, image)
SELECT s.name, s.description, s.category, s.price, s.image
FROM (VALUES
  ROW('Wireless headphones', 'Over-ear, noise cancelling', 'Electronics', 3200.00, 'gifts/headphones.png'),
  ROW('Mechanical keyboard', 'Compact layout, backlit', 'Electronics', 2400.00, 'gifts/keyboard.png'),
  ROW('E-book reader', '6-inch display', 'Electronics', 5500.00, 'gifts/book.png'),
  ROW('Instant camera', 'Prints small photos on the spot', 'Electronics', 4800.00, 'gifts/camera.png'),
  ROW('Leather backpack', 'Fits a 15-inch laptop', 'Fashion', 1850.00, 'gifts/backpack.png'),
  ROW('Classic wristwatch', 'Steel case, leather strap', 'Fashion', 2750.00, 'gifts/watch.png'),
  ROW('Coffee grinder', 'Manual, ceramic burr', 'Home', 950.00, 'gifts/coffee.png'),
  ROW('Desk lamp', 'Dimmable, warm and cold light', 'Home', 600.00, 'gifts/lamp.png'),
  ROW('Board game', '2 to 6 players', 'Games', 780.00, 'gifts/dice.png'),
  ROW('Watercolour set', '24 colours with brushes', 'Art', 450.00, 'gifts/palette.png')
) AS s (name, description, category, price, image)
WHERE NOT EXISTS (SELECT 1 FROM catalog_item c WHERE c.name = s.name);

-- Fill gift pictures for databases seeded before images were added.
UPDATE catalog_item
SET image = CASE name
  WHEN 'Wireless headphones' THEN 'gifts/headphones.png'
  WHEN 'Mechanical keyboard' THEN 'gifts/keyboard.png'
  WHEN 'E-book reader' THEN 'gifts/book.png'
  WHEN 'Instant camera' THEN 'gifts/camera.png'
  WHEN 'Leather backpack' THEN 'gifts/backpack.png'
  WHEN 'Classic wristwatch' THEN 'gifts/watch.png'
  WHEN 'Coffee grinder' THEN 'gifts/coffee.png'
  WHEN 'Desk lamp' THEN 'gifts/lamp.png'
  WHEN 'Board game' THEN 'gifts/dice.png'
  WHEN 'Watercolour set' THEN 'gifts/palette.png'
  ELSE image
END
WHERE image IS NULL
  AND name IN (
    'Wireless headphones', 'Mechanical keyboard', 'E-book reader', 'Instant camera',
    'Leather backpack', 'Classic wristwatch', 'Coffee grinder', 'Desk lamp',
    'Board game', 'Watercolour set'
  );
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/account/AccountService.java
````java
package com.mycompany.iwishclient.account;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.common.model.User;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class AccountService {

    public record AvatarUpdateResult(boolean ok, String message) {
    }

    public record ProfileInfoResult(
            boolean ok,
            String message,
            String displayName,
            String email,
            LocalDate birthdate) {
    }

    public record BirthdateUpdateResult(boolean ok, String message, LocalDate birthdate) {
    }

    private record ServerReply(JsonObject json, String errorMessage) {
    }

    public ProfileInfoResult getProfile() {
        User user = Session.getCurrentUser();
        ServerReply reply = sendRequest("PROFILE_GET", user, new JsonObject(), "Could not load profile. Please try again.");
        if (reply.errorMessage() != null) {
            return new ProfileInfoResult(false, reply.errorMessage(), null, null, null);
        }
        JsonObject json = reply.json();
        String displayName = readString(json, "displayName");
        String email = readString(json, "email");
        LocalDate birthdate = parseIsoDate(readString(json, "birthdate"));
        return new ProfileInfoResult(
                true,
                null,
                displayName == null ? user.displayName() : displayName,
                email == null ? "" : email,
                birthdate);
    }

    public AvatarUpdateResult updateAvatar(String avatarName) {
        User user = Session.getCurrentUser();
        JsonObject request = new JsonObject();
        request.addProperty("avatar", avatarName);
        ServerReply reply = sendRequest(
                "PROFILE_UPDATE_AVATAR", user, request, "Could not update avatar. Please try again.");
        if (reply.errorMessage() != null) {
            return new AvatarUpdateResult(false, reply.errorMessage());
        }
        JsonObject json = reply.json();
        long avatarId = json.has("avatarId") && !json.get("avatarId").isJsonNull()
                ? json.get("avatarId").getAsLong() : 0L;
        String name = readString(json, "avatarName");
        String image = readString(json, "avatarImage");
        Session.setCurrentUser(new User(user.id(), user.displayName(),
                Session.avatarFor(avatarId, name != null ? name : avatarName, image != null ? image : "")));
        return new AvatarUpdateResult(true, "Avatar updated.");
    }

    public BirthdateUpdateResult updateBirthdate(LocalDate birthdate) {
        if (birthdate == null || birthdate.isAfter(LocalDate.now())) {
            return new BirthdateUpdateResult(false, "Enter a valid date of birth.", null);
        }
        User user = Session.getCurrentUser();
        JsonObject request = new JsonObject();
        request.addProperty("birthdate", birthdate.toString());
        ServerReply reply = sendRequest(
                "PROFILE_UPDATE_BIRTHDATE", user, request, "Could not update date of birth. Please try again.");
        if (reply.errorMessage() != null) {
            return new BirthdateUpdateResult(false, reply.errorMessage(), null);
        }
        LocalDate updated = parseIsoDate(readString(reply.json(), "birthdate"));
        return new BirthdateUpdateResult(true, "Date of birth updated.", updated != null ? updated : birthdate);
    }

    private ServerReply sendRequest(String action, User user, JsonObject request, String fallbackError) {
        ServerConnection connection = Session.getServerConnection();
        if (user == null) {
            return new ServerReply(null, "Sign in first.");
        }
        if (connection == null || !connection.isConnected()) {
            return new ServerReply(null, "Cannot connect to server. Please try again.");
        }
        try {
            String response;
            synchronized (connection) {
                connection.sendLine(action + "|" + user.id() + "|" + request);
                response = connection.readLine();
            }
            if (response == null) {
                return new ServerReply(null, "Server closed the connection. Please try again.");
            }
            JsonObject json;
            try {
                json = JsonParser.parseString(response.trim()).getAsJsonObject();
            } catch (RuntimeException ex) {
                return new ServerReply(null, "Server error. Please try again.");
            }
            if (json.has("ok") && !json.get("ok").isJsonNull() && json.get("ok").getAsBoolean()) {
                return new ServerReply(json, null);
            }
            String message = readString(json, "message");
            return new ServerReply(null, message != null && !message.isBlank() ? message : fallbackError);
        } catch (IOException ex) {
            return new ServerReply(null, "Cannot connect to server. Please try again.");
        }
    }

    private static String readString(JsonObject json, String field) {
        JsonElement element = json.get(field);
        if (element == null || element.isJsonNull() || !element.isJsonPrimitive()) {
            return null;
        }
        return element.getAsString();
    }

    private static LocalDate parseIsoDate(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(value.trim());
        } catch (DateTimeParseException ex) {
            return null;
        }
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/audio/Sound.java
````java
package com.mycompany.iwishclient.audio;

import com.mycompany.iwishclient.App;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * Short sound effects bundled with the client. Playback is best-effort: a
 * missing or unreadable audio file never interrupts the screen that plays it.
 */
public final class Sound {

    private static final String FRIEND_WISHLIST_OPEN =
            "/com/mycompany/iwishclient/audio/wishlist-open.m4a";
    private static final String CHIP_IN =
            "/com/mycompany/iwishclient/audio/chip-in.m4a";
    private static final double VOLUME = 0.9;

    private static MediaPlayer friendWishlistPlayer;

    private Sound() {
    }

    /**
     * Plays the friend-wishlist sound from the beginning. It plays only while
     * that screen is open; {@link #stopFriendWishlist()} is called when the
     * user navigates to another screen.
     */
    public static void friendWishlistOpened() {
        stopFriendWishlist();
        MediaPlayer player = createPlayer(FRIEND_WISHLIST_OPEN);
        if (player == null) {
            return;
        }
        friendWishlistPlayer = player;
        Runnable finish = () -> {
            if (friendWishlistPlayer == player) {
                friendWishlistPlayer = null;
            }
            dispose(player);
        };
        player.setOnEndOfMedia(finish);
        player.setOnError(finish);
        player.getMedia().setOnError(finish);
        try {
            player.play();
        } catch (RuntimeException ex) {
            finish.run();
        }
    }

    /** Stops the friend-wishlist sound, e.g. when leaving that screen. */
    public static void stopFriendWishlist() {
        MediaPlayer player = friendWishlistPlayer;
        friendWishlistPlayer = null;
        if (player != null) {
            dispose(player);
        }
    }

    /** Plays when a chip-in was accepted by the server. */
    public static void chipInSent() {
        playOnce(CHIP_IN);
    }

    private static void playOnce(String resourcePath) {
        MediaPlayer player = createPlayer(resourcePath);
        if (player == null) {
            return;
        }
        Runnable finish = () -> dispose(player);
        player.setOnEndOfMedia(finish);
        player.setOnError(finish);
        player.getMedia().setOnError(finish);
        try {
            player.play();
        } catch (RuntimeException ex) {
            finish.run();
        }
    }

    private static MediaPlayer createPlayer(String resourcePath) {
        String uri = mediaUri(resourcePath);
        if (uri == null) {
            return null;
        }
        try {
            Media media = new Media(uri);
            MediaPlayer player = new MediaPlayer(media);
            player.setVolume(VOLUME);
            return player;
        } catch (RuntimeException ex) {
            // Sound is a nice-to-have; keep the UI working when media fails.
            return null;
        }
    }

    private static void dispose(MediaPlayer player) {
        try {
            player.stop();
        } catch (RuntimeException ignored) {
            // Already stopped or disposed.
        }
        try {
            player.dispose();
        } catch (RuntimeException ignored) {
            // Already disposed.
        }
    }

    /**
     * Returns a playable URI for the resource. Resources on the file system are
     * used directly; resources inside a jar are copied to a temp file first.
     */
    private static String mediaUri(String resourcePath) {
        URL resource = App.class.getResource(resourcePath);
        if (resource == null) {
            return null;
        }
        try {
            Path path = Path.of(resource.toURI());
            if (Files.isRegularFile(path)) {
                return path.toUri().toString();
            }
        } catch (Exception ignored) {
            // Fall through and copy the resource out of the jar/classpath.
        }
        try {
            int dot = resourcePath.lastIndexOf('.');
            String suffix = dot >= 0 ? resourcePath.substring(dot) : ".m4a";
            Path temp = Files.createTempFile("iwish-sound-", suffix);
            temp.toFile().deleteOnExit();
            try (InputStream in = resource.openStream()) {
                Files.copy(in, temp, StandardCopyOption.REPLACE_EXISTING);
            }
            return temp.toUri().toString();
        } catch (IOException ex) {
            return null;
        }
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/auth/SignInController.java
````java
package com.mycompany.iwishclient.auth;

import java.io.IOException;
import java.util.regex.Pattern;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;
import javafx.scene.layout.GridPane;

import com.mycompany.iwishclient.navigation.SceneManager;
import com.mycompany.iwishclient.network.ServerConnection;

public class SignInController {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    @FXML
    private WelcomePanelController welcomeController;

    @FXML
    private TextField emailField;

    @FXML
    private Label emailError;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label passwordError;

    @FXML
    private Label serverHost;

    private final AuthService authService = new AuthService();

    @FXML
    private void initialize() {
        welcomeController.setSlogan("Good friends make wishes come true");
        serverHost.setText(ServerConnection.addressLabel());
        emailField.requestFocus();
        clearOnEdit(emailField, emailError);
        clearOnEdit(passwordField, passwordError);
    }

    @FXML
    private void changeServer() {
        TextField hostField = new TextField(ServerConnection.configuredHost());
        hostField.setPromptText("127.0.0.1");
        TextField portField = new TextField(String.valueOf(ServerConnection.configuredPort()));
        portField.setPromptText("5005");
        portField.setPrefColumnCount(5);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(12, 10, 6, 10));
        grid.add(new Label("Host"), 0, 0);
        grid.add(hostField, 1, 0);
        grid.add(new Label("Port"), 0, 1);
        grid.add(portField, 1, 1);

        ButtonType saveType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Server address");
        dialog.setHeaderText("Connect to a different server");
        dialog.setResizable(false);
        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(saveType, ButtonType.CANCEL);
        if (serverHost.getScene() != null) {
            dialog.initOwner(serverHost.getScene().getWindow());
            dialog.getDialogPane().getStylesheets().addAll(serverHost.getScene().getStylesheets());
        }

        Node saveButton = dialog.getDialogPane().lookupButton(saveType);
        Runnable validate = () -> {
            String host = hostField.getText() == null ? "" : hostField.getText().trim();
            Integer port = parsePort(portField.getText());
            saveButton.setDisable(host.isEmpty() || host.chars().anyMatch(Character::isWhitespace) || port == null);
        };
        hostField.textProperty().addListener((obs, old, value) -> validate.run());
        portField.textProperty().addListener((obs, old, value) -> validate.run());
        validate.run();

        dialog.showAndWait().ifPresent(result -> {
            if (result != saveType) {
                return;
            }
            Integer port = parsePort(portField.getText());
            if (port != null && ServerConnection.setConfiguredAddress(hostField.getText(), port)) {
                serverHost.setText(ServerConnection.addressLabel());
            }
        });
    }

    private static Integer parsePort(String text) {
        String value = text == null ? "" : text.trim();
        try {
            int port = Integer.parseInt(value);
            return port >= 1 && port <= 65535 ? port : null;
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    @FXML
    private void signIn() {
        if (!validateForm()) {
            return;
        }
        String response = authService.login(emailField.getText().trim(), passwordField.getText());
        if (!"OK".equals(response)) {
            showFieldError(passwordField, passwordError, response);
            return;
        }
        open(SceneManager::showMain);
    }

    private boolean validateForm() {
        boolean valid = true;

        String email = emailField.getText().trim();
        if (email.isEmpty()) {
            showFieldError(emailField, emailError, "Email is required.");
            valid = false;
        } else if (email.length() > 190 || !EMAIL_PATTERN.matcher(email).matches()) {
            showFieldError(emailField, emailError, "Enter a valid email address.");
            valid = false;
        } else {
            clearFieldError(emailField, emailError);
        }

        String password = passwordField.getText();
        if (password.isEmpty()) {
            showFieldError(passwordField, passwordError, "Password is required.");
            valid = false;
        } else {
            clearFieldError(passwordField, passwordError);
        }

        return valid;
    }

    private void clearOnEdit(TextInputControl field, Label errorLabel) {
        field.textProperty().addListener((obs, oldVal, newVal) -> clearFieldError(field, errorLabel));
    }

    private void showFieldError(TextInputControl field, Label errorLabel, String message) {
        if (!field.getStyleClass().contains("field-error")) {
            field.getStyleClass().add("field-error");
        }
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        errorLabel.setManaged(true);
    }

    private void clearFieldError(TextInputControl field, Label errorLabel) {
        field.getStyleClass().remove("field-error");
        errorLabel.setVisible(false);
        errorLabel.setManaged(false);
    }

    @FXML
    private void openCreateAccount() {
        open(SceneManager::showCreateAccount);
    }

    private void open(Screen screen) {
        try {
            screen.show();
        } catch (IOException ex) {
            throw new IllegalStateException(ex);
        }
    }

    @FunctionalInterface
    private interface Screen {
        void show() throws IOException;
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/chat/ChatController.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.iwishclient.chat;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.friend.FindFriendsController;
import com.mycompany.iwishclient.friend.FriendEvents;
import com.mycompany.iwishclient.friend.FriendService;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/**
 * FXML Controller class
 *
 * @author ranamustafa
 */
public class ChatController implements Initializable {

    @FXML
    private TextField friendSearch;
    @FXML
    private ListView<Friend> friendList;
    @FXML
    private Label chatName;
    @FXML
    private Button olderButton;
    @FXML
    private Label emptyHint;
    @FXML
    private ScrollPane scroll;
    @FXML
    private VBox messageBox;
    @FXML
    private HBox composer;
    @FXML
    private TextField input;
    @FXML
    private Button sendButton;
    @FXML
    private VBox giftPanel;
    @FXML
    private HBox chatHeader;
    @FXML
    private ImageView chatAvatar;

    private final ChatService service = new ChatService();
    private final FriendService friendService = new FriendService();

    private record Friend(long id, String name, int avatarId,
            long lastMessageId, String preview, String sentAt, int unread, boolean online) {

    }

    private final ObservableList<Friend> friends = FXCollections.observableArrayList();
    private final FilteredList<Friend> shownFriends = new FilteredList<>(friends);

    private long friendId;
    private long oldestMessageId;

    private final ChangeListener<String> onMessage = (obs, old, json) -> receive(json);
    private final ChangeListener<Number> onFriendsChanged = (obs, old, value) -> loadFriends();

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        show(giftPanel, false);      // used later by the secret gift chat
        show(olderButton, false);
        friendList.setItems(shownFriends);
        friendList.setCellFactory(list -> friendCell());
        friendList.setPlaceholder(new Label("No friends found."));
        friendSearch.textProperty().addListener((obs, old, text) -> {
            String wanted = text.trim().toLowerCase();
            shownFriends.setPredicate(friend -> friend.name().toLowerCase().contains(wanted));
        });
        loadFriends();
        FriendEvents.MESSAGE.addListener(new WeakChangeListener<>(onMessage));
        FriendEvents.CHANGES.addListener(new WeakChangeListener<>(onFriendsChanged));
    }

    private void loadFriends() {
        Map<Long, JsonObject> chats = new HashMap<>();
        for (var item : service.summary()) {
            JsonObject chat = item.getAsJsonObject();
            chats.put(chat.get("friendId").getAsLong(), chat);
        }

        List<Friend> loaded = new ArrayList<>();
        String response = friendService.listFriends();
        if (!response.isEmpty()) {
            for (String friend : response.split(",")) {
                String[] parts = friend.split(":");
                long id = Long.parseLong(parts[0]);
                int avatarId = Integer.parseInt(parts[2]);
                JsonObject chat = chats.get(id);
                boolean online = parts.length > 3 && parts[3].equals("1");
                if (chat == null) {
                    loaded.add(new Friend(id, parts[1], avatarId, 0, "", "", 0, online));
                } else {
                    boolean mine = chat.get("senderId").getAsLong() == Session.getCurrentUser().id();
                    loaded.add(new Friend(id, parts[1], avatarId,
                            chat.get("messageId").getAsLong(),
                            (mine ? "You: " : "") + chat.get("body").getAsString(),
                            chat.get("sentAt").getAsString(),
                            chat.get("unread").getAsInt(), online));
                }
            }
        }
        loaded.sort(Comparator.comparingLong(Friend::lastMessageId).reversed()
                .thenComparing(Friend::name, String.CASE_INSENSITIVE_ORDER));
        friends.setAll(loaded);

        if (friends.stream().noneMatch(friend -> friend.id() == friendId)) {
            friendId = 0;
            chatName.setText("");
            messageBox.getChildren().clear();
            show(olderButton, false);
            show(composer, false);
            hint(friends.isEmpty() ? "Add a friend to start chatting." : "Choose a friend to start chatting.");
            show(chatHeader, false);
            show(scroll, false);
        }
    }

    private ListCell<Friend> friendCell() {
        return new ListCell<>() {
            {
                setOnMouseClicked(e -> {
                    if (getItem() != null) {
                        open(getItem().id());
                    }
                });
            }

            @Override
            protected void updateItem(Friend friend, boolean empty) {
                super.updateItem(friend, empty);
                setPrefWidth(0);
                if (empty || friend == null) {
                    setGraphic(null);
                    return;
                }
                ImageView avatar = new ImageView(avatarImage(friend.avatarId()));
                avatar.setFitWidth(36);
                avatar.setFitHeight(36);

                Label name = new Label(friend.name());
                name.getStyleClass().add("chat-friend");
                VBox text = new VBox(2, name);
                text.setMinWidth(0);
                HBox.setHgrow(text, Priority.ALWAYS);
                if (!friend.preview().isEmpty()) {
                    Label preview = new Label(friend.preview());
                    preview.getStyleClass().add("chat-preview");
                    text.getChildren().add(preview);
                }

                VBox side = new VBox(4);
                side.setAlignment(Pos.TOP_RIGHT);
                side.setMinWidth(Region.USE_PREF_SIZE);
                if (!friend.sentAt().isEmpty()) {
                    Label time = new Label(shortTime(friend.sentAt()));
                    time.getStyleClass().add("chat-time");
                    side.getChildren().add(time);
                }
                if (friend.unread() > 0) {
                    Label count = new Label(friend.unread() > 99 ? "99+" : String.valueOf(friend.unread()));
                    count.getStyleClass().add("chat-count");
                    side.getChildren().add(count);
                }

                HBox row = new HBox(10, FindFriendsController.withStatus(avatar, friend.online()), text, side);
                row.setAlignment(Pos.CENTER_LEFT);
                if (friend.id() == friendId) {
                    row.getStyleClass().add("chat-row-selected");
                } else if (friend.unread() > 0) {
                    row.getStyleClass().add("chat-row-unread");
                } else {
                    row.getStyleClass().add("chat-row");
                }

                setGraphic(row);
            }
        };
    }

    private Image avatarImage(int avatarId) {
        String path = "/com/mycompany/iwishclient/images/avatars/avatar-"
                + FindFriendsController.AVATARS[avatarId - 1] + ".png";
        return new Image(getClass().getResource(path).toExternalForm());
    }

    private String shortTime(String sentAt) {
        if (sentAt.length() < 16) {
            return sentAt;
        }
        return sentAt.startsWith(LocalDate.now().toString()) ? sentAt.substring(11, 16) : sentAt.substring(5, 10);
    }

    private void markRead() {
        service.markRead(friendId);
        FriendEvents.READS.set(FriendEvents.READS.get() + 1);
        loadFriends();
    }

    private void open(long id) {
        friendId = id;
        oldestMessageId = 0;
        show(composer, true);
        friends.stream().filter(friend -> friend.id() == id).findFirst()
                .ifPresent(friend -> {
                    chatName.setText(friend.name());
                    chatAvatar.setImage(avatarImage(friend.avatarId()));
                });
        show(chatHeader, true);
        show(scroll, true);
        messageBox.getChildren().clear();
        addOlderPage();
        hint(messageBox.getChildren().isEmpty() ? "No messages yet. Say hello!" : "");
        markRead();
        scrollToBottom();
    }

    private void addDayLabels() {
        messageBox.getChildren().removeIf(node -> node.getUserData() == null);
        String previous = "";
        for (int i = 0; i < messageBox.getChildren().size(); i++) {
            String day = (String) messageBox.getChildren().get(i).getUserData();
            if (!day.equals(previous)) {
                Label label = new Label(day.equals(LocalDate.now().toString()) ? "Today" : day);
                label.getStyleClass().add("chat-day");
                HBox line = new HBox(label);
                line.setAlignment(Pos.CENTER);
                messageBox.getChildren().add(i++, line);
                previous = day;
            }
        }
    }

    private void addOlderPage() {
        JsonArray page = service.history(friendId, oldestMessageId);
        for (int i = 0; i < page.size(); i++) {
            messageBox.getChildren().add(i, bubble(page.get(i).getAsJsonObject()));
        }
        if (!page.isEmpty()) {
            oldestMessageId = page.get(0).getAsJsonObject().get("messageId").getAsLong();
        }
        show(olderButton, page.size() == ChatService.PAGE_SIZE);
        addDayLabels();
    }

    @FXML
    private void loadOlder(ActionEvent event) {
        addOlderPage();
    }

    @FXML
    private void send(ActionEvent event) {
        String body = input.getText().trim();
        if (body.isEmpty() || friendId == 0) {
            return;
        }
        JsonObject message = service.sendMessage(friendId, body);
        if (message == null) {
            hint("Your message was not sent.");
            return;
        }
        input.clear();
        append(message);
        loadFriends();
    }

    private void receive(String json) {
        if (friendList.getScene() == null) {
            return;
        }
        JsonObject message = JsonParser.parseString(json).getAsJsonObject();
        if (message.get("senderId").getAsLong() == friendId) {
            append(message);
            markRead();
        } else {
            loadFriends();
        }
    }

    private void append(JsonObject message) {
        hint("");
        messageBox.getChildren().add(bubble(message));
        scrollToBottom();
        addDayLabels();
    }

    private HBox bubble(JsonObject message) {
        boolean mine = message.get("senderId").getAsLong() == Session.getCurrentUser().id();

        Label text = new Label(message.get("body").getAsString());
        text.getStyleClass().add("bubble-text");
        text.setWrapText(true);
        String sentAt = message.get("sentAt").getAsString();
        Label time = new Label(sentAt.length() < 16 ? sentAt : sentAt.substring(11, 16));
        time.getStyleClass().add("bubble-time");

        VBox box = new VBox(4, text, time);
        box.getStyleClass().add("bubble");
        if (mine) {
            box.getStyleClass().add("bubble-mine");
        }
        box.setMaxWidth(420);
        box.setMinHeight(Region.USE_PREF_SIZE);

        HBox row = new HBox(box);
        row.setUserData(sentAt.substring(0, Math.min(10, sentAt.length())));
        row.setAlignment(mine ? Pos.CENTER_RIGHT : Pos.CENTER_LEFT);
        row.setMinHeight(Region.USE_PREF_SIZE);
        return row;
    }

    private void scrollToBottom() {
        Platform.runLater(() -> {
            scroll.applyCss();
            scroll.layout();
            scroll.setVvalue(1);
        });
    }

    private void hint(String text) {
        emptyHint.setText(text);
        show(emptyHint, !text.isEmpty());
    }

    private void show(javafx.scene.Node node, boolean visible) {
        node.setVisible(visible);
        node.setManaged(visible);
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/chat/ChatTabsController.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.iwishclient.chat;

import com.mycompany.iwishclient.friend.FriendEvents;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

/**
 * FXML Controller class
 *
 * @author ranamustafa
 */
public class ChatTabsController implements Initializable {

    @FXML
    private Button friendsTab;
    @FXML
    private Button giftsTab;
    @FXML
    private Label giftsBadge;
    @FXML
    private StackPane tabContent;

    private final GiftChatService giftChatService = new GiftChatService();
    private final ChangeListener<String> onGiftMessage = (obs, old, value) -> updateGiftsBadge();
    private final ChangeListener<Number> onBadgeRefresh = (obs, old, value) -> updateGiftsBadge();

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        FriendEvents.GIFT_MESSAGE.addListener(new WeakChangeListener<>(onGiftMessage));
        FriendEvents.READS.addListener(new WeakChangeListener<>(onBadgeRefresh));
        FriendEvents.CHANGES.addListener(new WeakChangeListener<>(onBadgeRefresh));
        FriendEvents.WISHLIST_CHANGES.addListener(new WeakChangeListener<>(onBadgeRefresh));
        updateGiftsBadge();
    }

    private void updateGiftsBadge() {
        int count = giftChatService.unreadTotal();
        giftsBadge.setText(count > 99 ? "99+" : String.valueOf(count));
        giftsBadge.setVisible(count > 0);
        giftsBadge.setManaged(count > 0);
    }

    @FXML
    public void showFriends() {
        select(friendsTab, giftsTab, "chat.fxml");
    }

    @FXML
    public void showGifts() {
        select(giftsTab, friendsTab, "gift-chat.fxml");
    }

    private void select(Button selected, Button other, String screen) {
        selected.getStyleClass().setAll("button", "tab-selected");
        other.getStyleClass().setAll("button", "tab");
        try {
            Node content = FXMLLoader.load(getClass().getResource(
                    "/com/mycompany/iwishclient/fxml/features/chat/" + screen));
            tabContent.getChildren().setAll(content);
        } catch (IOException e) {
            throw new IllegalStateException("Could not load " + screen, e);
        }
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/feature/catalog/CatalogController.java
````java
package com.mycompany.iwishclient.feature.catalog;

import com.mycompany.common.model.CatalogItemDto;
import com.mycompany.iwishclient.feature.wishlist.WishListService;
import com.mycompany.iwishclient.friend.FriendEvents;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;

public class CatalogController {

    @FXML
    private TextField searchField;
    @FXML
    private FlowPane cards;
    @FXML
    private Label messageLabel;

    private final CatalogClientService catalogService = new CatalogClientService();
    private final WishListService wishListService = new WishListService();
    private final Set<Long> addedItemIds = new HashSet<>();
    private Runnable onBack;

    public void setOnBack(Runnable onBack) {
        this.onBack = onBack;
    }

    private final ChangeListener<Number> onChanged = (obs, old, value) -> reload();

    @FXML
    private void initialize() {
        FriendEvents.CATALOG_CHANGES.addListener(new WeakChangeListener<>(onChanged));
        FriendEvents.WISHLIST_CHANGES.addListener(new WeakChangeListener<>(onChanged));
        reload();
    }

    private void reload() {
        addedItemIds.clear();
        for (WishListService.WishItem item : wishListService.getItems()) {
            if (item.remaining().signum() > 0) {
                addedItemIds.add(item.itemId());
            }
        }
        search();
    }

    @FXML
    private void back() {
        onBack.run();
    }

    @FXML
    private void search() {
        hideMessage();
        String text = searchField.getText() == null ? "" : searchField.getText().trim();
        cards.getChildren().clear();
        List<CatalogClientService.CatalogEntry> entries = catalogService.list(text);
        if (entries.isEmpty()) {
            cards.getChildren().add(new Label("Nothing matches. Try another word."));
            return;
        }
        for (CatalogClientService.CatalogEntry entry : entries) {
            CatalogItemDto item = entry.item();
            Button add = new Button();
            add.getStyleClass().add("button-primary");
            boolean added = addedItemIds.contains(item.itemId());
            add.setText(added ? "On your list" : "Add to my list");
            add.setDisable(added);
            add.setOnAction(e -> {
                String result = wishListService.addItem(item.itemId());
                if (result.startsWith("OK|")) {
                    addedItemIds.add(item.itemId());
                    search();
                } else if ("NO_LIST".equals(result)) {
                    showMessage("Create your wish list first before adding gifts.");
                } else {
                    showMessage("Could not add this gift (" + result + ").");
                }
            });
            cards.getChildren().add(WishCards.card(item, add,
                    entry.hasPicture() ? catalogService.picture(item.itemId()) : null));
        }
    }

    private void showMessage(String text) {
        messageLabel.setText(text);
        messageLabel.setVisible(true);
        messageLabel.setManaged(true);
    }

    private void hideMessage() {
        messageLabel.setVisible(false);
        messageLabel.setManaged(false);
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/navigation/SceneManager.java
````java
package com.mycompany.iwishclient.navigation;

import java.io.IOException;
import java.net.URL;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import com.mycompany.iwishclient.App;
import com.mycompany.iwishclient.audio.Sound;
import com.mycompany.iwishclient.celebration.CelebrationVideoController;


public final class SceneManager {

    public static final double DEFAULT_WIDTH = 1280;
    public static final double DEFAULT_HEIGHT = 800;

    private static Stage stage;

    private SceneManager() {
    }

    public static void init(Stage primaryStage) {
        stage = primaryStage;
        stage.setTitle("i-Wish");
        stage.setMinWidth(1024);
        stage.setMinHeight(680);
    }

    public static void showSignIn() throws IOException {
        switchScene(load("fxml/auth/sign-in.fxml"));
    }

    public static void showCreateAccount() throws IOException {
        switchScene(load("fxml/auth/create-account.fxml"));
    }

    public static void showMain() throws IOException {
        switchScene(load("fxml/layout/main.fxml"));
    }

    public static void showCelebrationVideo() throws IOException {
        openCelebration(null, null);
    }

    public static void showCelebrationVideo(String wishTitle) throws IOException {
        openCelebration(null, wishTitle);
    }

    public static void showCelebrationVideo(long wishItemId, String fallbackTitle) throws IOException {
        openCelebration(wishItemId, fallbackTitle);
    }

    private static void openCelebration(Long wishItemId, String fallbackTitle) throws IOException {
        URL url = App.class.getResource("fxml/features/celebration/celebration-video.fxml");
        if (url == null) {
            throw new IOException("FXML resource not found: fxml/features/celebration/celebration-video.fxml");
        }
        FXMLLoader loader = new FXMLLoader(url);
        Parent root = loader.load();
        CelebrationVideoController controller = loader.getController();
        if (wishItemId == null) {
            controller.setWishTitle(fallbackTitle);
        } else {
            controller.setWish(wishItemId, fallbackTitle);
        }
        switchScene(root);
    }

    public static void switchScene(Parent root) {
        if (stage == null) {
            throw new IllegalStateException("SceneManager.init must be called before switching scenes.");
        }
        Sound.stopFriendWishlist();
        Scene scene = stage.getScene();
        if (scene == null) {
            scene = new Scene(root, DEFAULT_WIDTH, DEFAULT_HEIGHT);
            scene.getStylesheets().add(stylesheet());
            stage.setScene(scene);
        } else {
            if (!scene.getStylesheets().contains(stylesheet())) {
                scene.getStylesheets().add(stylesheet());
            }
            scene.setRoot(root);
        }
        stage.show();
    }

    public static Parent load(String resourcePath) throws IOException {
        URL url = App.class.getResource(resourcePath);
        if (url == null) {
            throw new IOException("FXML resource not found: " + resourcePath);
        }
        return new FXMLLoader(url).load();
    }

    private static String stylesheet() {
        URL css = App.class.getResource("css/style.css");
        if (css == null) {
            throw new IllegalStateException("Stylesheet not found: css/style.css");
        }
        return css.toExternalForm();
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/network/ServerConnection.java
````java
package com.mycompany.iwishclient.network;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author ranamustafa
 */
public class ServerConnection implements AutoCloseable {

    private static final String DEFAULT_HOST = "127.0.0.1";
    private static final int DEFAULT_PORT = 5005;

    private final Socket socket;
    private final BufferedReader in;
    private final BufferedWriter out;
    private Thread readerThread;

    public ServerConnection() throws IOException {
        this(resolveHost(), resolvePort());
    }

    public ServerConnection(String host, int port) throws IOException {
        String targetHost = (host == null || host.isBlank()) ? DEFAULT_HOST : host.trim();
        int targetPort = (port >= 1 && port <= 65535) ? port : DEFAULT_PORT;
        socket = new Socket();
        socket.connect(new InetSocketAddress(targetHost, targetPort), 2000);
        in = new BufferedReader(
                new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
        out = new BufferedWriter(
                new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));
    }

    private static String resolveHost() {
        String value = System.getProperty("iwish.host");
        if (value == null || value.isBlank()) {
            value = System.getenv("IWISH_HOST");
        }
        return (value == null || value.isBlank()) ? DEFAULT_HOST : value.trim();
    }

    private static int resolvePort() {
        String value = System.getProperty("iwish.port");
        if (value == null || value.isBlank()) {
            value = System.getenv("IWISH_PORT");
        }
        if (value == null || value.isBlank()) {
            return DEFAULT_PORT;
        }
        try {
            int parsed = Integer.parseInt(value.trim());
            if (parsed >= 1 && parsed <= 65535) {
                return parsed;
            }
        } catch (NumberFormatException ignored) {
        }
        return DEFAULT_PORT;
    }

    public static String configuredHost() {
        return resolveHost();
    }

    public static int configuredPort() {
        return resolvePort();
    }

    public static String addressLabel() {
        return resolveHost() + " : " + resolvePort();
    }

    /**
     * Stores the server address for this run. New connections use it.
     *
     * @return true when the host and port are valid and were saved
     */
    public static boolean setConfiguredAddress(String host, int port) {
        String cleanHost = host == null ? "" : host.trim();
        if (cleanHost.isEmpty() || cleanHost.chars().anyMatch(Character::isWhitespace)) {
            return false;
        }
        if (port < 1 || port > 65535) {
            return false;
        }
        System.setProperty("iwish.host", cleanHost);
        System.setProperty("iwish.port", String.valueOf(port));
        return true;
    }

    public synchronized void sendLine(String line) throws IOException {
        out.write(line);
        out.newLine();
        out.flush();
    }

    public String readLine() throws IOException {
        return in.readLine();
    }

    public void setReadTimeout(int timeoutMillis) throws IOException {
        socket.setSoTimeout(timeoutMillis);
    }

    public boolean isConnected() {
        return socket.isConnected() && !socket.isClosed();
    }

    public void startListening(Consumer<String> onMessage) {
        readerThread = new Thread(() -> {
            try {
                String line;
                while ((line = in.readLine()) != null) {
                    onMessage.accept(line);
                }
            } catch (IOException e) {
                if (!socket.isClosed()) {
                    e.printStackTrace();
                }
            }
        }, "iwish-reader");
        readerThread.setDaemon(true);
        readerThread.start();
    }

    @Override
    public void close() throws IOException {
        socket.close();
    }
}
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/auth/sign-in.fxml
````
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.PasswordField?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.image.Image?>
<?import javafx.scene.image.ImageView?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>

<HBox maxHeight="Infinity" maxWidth="Infinity" styleClass="auth-screen" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.mycompany.iwishclient.auth.SignInController">
    <fx:include fx:id="welcome" source="welcome-panel.fxml" />
    <ScrollPane fitToHeight="true" fitToWidth="true" hbarPolicy="NEVER" styleClass="auth-scroll" HBox.hgrow="ALWAYS">
        <content>
            <VBox alignment="CENTER" styleClass="auth-form-area">
                <VBox styleClass="auth-form">
                    <HBox alignment="CENTER_LEFT" styleClass="logo">
                        <ImageView fitHeight="30.0" fitWidth="35.0" preserveRatio="true">
                            <image>
                                <Image url="@../../images/bow.png" />
                            </image>
                        </ImageView>
                        <Label styleClass="logo-word" text="i-Wish" />
                    </HBox>
                    <Label styleClass="heading" text="Sign in" />
                    <VBox styleClass="field">
                        <Label styleClass="field-label" text="Email" />
                        <TextField fx:id="emailField" promptText="name@example.com" />
                        <Label fx:id="emailError" managed="false" styleClass="field-help, field-help-error" visible="false" wrapText="true" />
                    </VBox>
                    <VBox styleClass="field">
                        <Label styleClass="field-label" text="Password" />
                        <PasswordField fx:id="passwordField" promptText="Enter your password" />
                        <Label fx:id="passwordError" managed="false" styleClass="field-help, field-help-error" visible="false" wrapText="true" />
                    </VBox>
                    <Button maxWidth="Infinity" mnemonicParsing="false" onAction="#signIn" styleClass="button-primary" text="Sign in" />
                    <HBox styleClass="link-row">
                        <Label styleClass="link-muted" text="New here?" />
                        <Label onMouseClicked="#openCreateAccount" styleClass="link-action" text="Create an account" />
                    </HBox>
                    <HBox styleClass="server-card">
                        <VBox spacing="0.0" HBox.hgrow="ALWAYS">
                            <Label styleClass="muted" text="Server address" />
                            <Label fx:id="serverHost" styleClass="server-host" text="127.0.0.1 : 5005" />
                        </VBox>
                        <Button mnemonicParsing="false" onAction="#changeServer" styleClass="button-secondary" text="Change">
                            <graphic>
                                <ImageView fitHeight="18.0" fitWidth="18.0" mouseTransparent="true" preserveRatio="true">
                                    <image>
                                        <Image url="@../../images/icon-pencil.png" />
                                    </image>
                                </ImageView>
                            </graphic>
                        </Button>
                    </HBox>
                </VBox>
            </VBox>
        </content>
    </ScrollPane>
</HBox>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/features/account/account.fxml
````
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.ColumnConstraints?>
<?import javafx.scene.layout.FlowPane?>
<?import javafx.scene.layout.GridPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.RowConstraints?>
<?import javafx.scene.layout.StackPane?>
<?import javafx.scene.layout.VBox?>

<ScrollPane fitToWidth="true" hbarPolicy="NEVER" styleClass="page-scroll" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.mycompany.iwishclient.account.AccountController">
    <content>
        <VBox spacing="24.0">
            <children>
                <HBox alignment="CENTER_LEFT" maxHeight="-Infinity" spacing="48.0" styleClass="card, card-roomy">
                    <children>
                        <VBox alignment="TOP_CENTER" minWidth="200.0" spacing="16.0">
                            <children>
                                <StackPane fx:id="preview" styleClass="profile-preview" />
                                <Label fx:id="name" styleClass="heading-small" textAlignment="CENTER" wrapText="true" />
                            </children>
                        </VBox>
                        <VBox spacing="24.0" HBox.hgrow="ALWAYS">
                            <children>
                                <Label styleClass="heading-small" text="Choose an avatar" />
                                <FlowPane fx:id="choices" hgap="28.0" vgap="20.0" />
                                <Label fx:id="feedbackLabel" managed="false" styleClass="small" visible="false" wrapText="true" />
                                <Button fx:id="saveButton" mnemonicParsing="false" onAction="#save" styleClass="button-primary" text="Save avatar" />
                            </children>
                        </VBox>
                    </children>
                </HBox>
                <VBox spacing="20.0" styleClass="card, card-roomy">
                    <children>
                        <Label styleClass="heading-small" text="Profile information" />
                        <GridPane hgap="24.0" vgap="18.0">
                            <columnConstraints>
                                <ColumnConstraints percentWidth="50.0" />
                                <ColumnConstraints percentWidth="50.0" />
                            </columnConstraints>
                            <rowConstraints>
                                <RowConstraints />
                            </rowConstraints>
                            <children>
                                <VBox styleClass="field" GridPane.columnIndex="0" GridPane.rowIndex="0">
                                    <children>
                                        <Label styleClass="field-label" text="Full name" />
                                        <Label fx:id="fullNameValue" maxWidth="Infinity" styleClass="profile-info-value" wrapText="true" />
                                    </children>
                                </VBox>
                                <VBox styleClass="field" GridPane.columnIndex="1" GridPane.rowIndex="0">
                                    <children>
                                        <Label styleClass="field-label" text="Email" />
                                        <Label fx:id="emailValue" maxWidth="Infinity" styleClass="profile-info-value" wrapText="true" />
                                    </children>
                                </VBox>
                            </children>
                        </GridPane>
                        <VBox styleClass="field">
                            <children>
                                <Label styleClass="field-label" text="Date of birth" />
                                <HBox alignment="CENTER_LEFT" spacing="12.0">
                                    <children>
                                        <TextField fx:id="birthdateField" prefWidth="240.0" promptText="DD / MM / YYYY" />
                                        <Button fx:id="saveBirthdateButton" mnemonicParsing="false" onAction="#saveBirthdate" styleClass="button-primary" text="Save date of birth" />
                                    </children>
                                </HBox>
                                <Label fx:id="birthdateError" managed="false" styleClass="field-help, field-help-error" visible="false" wrapText="true" />
                                <Label fx:id="birthdateFeedbackLabel" managed="false" styleClass="small" visible="false" wrapText="true" />
                            </children>
                        </VBox>
                    </children>
                </VBox>
            </children>
        </VBox>
    </content>
</ScrollPane>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/features/chat/chat-tabs.fxml
````
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.StackPane?>
<?import javafx.scene.layout.VBox?>

<VBox spacing="16" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.mycompany.iwishclient.chat.ChatTabsController">
    <HBox spacing="10">
        <Button fx:id="friendsTab" onAction="#showFriends" styleClass="tab" text="Friends" />
        <Button fx:id="giftsTab" contentDisplay="RIGHT" graphicTextGap="8" onAction="#showGifts" styleClass="tab" text="🔒 Secret gifts">
            <graphic>
                <Label fx:id="giftsBadge" managed="false" styleClass="badge" visible="false" />
            </graphic>
        </Button>
    </HBox>
    <StackPane fx:id="tabContent" VBox.vgrow="ALWAYS" />
</VBox>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/features/chat/chat.fxml
````
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.ListView?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.effect.ColorAdjust?>
<?import javafx.scene.image.Image?>
<?import javafx.scene.image.ImageView?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.layout.StackPane?>

<HBox spacing="20" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.mycompany.iwishclient.chat.ChatController">
    <VBox minWidth="300" prefWidth="300" maxWidth="300" spacing="10" styleClass="chat-panel, chat-side">
        <TextField fx:id="friendSearch" promptText="Search friends" />
        <ListView fx:id="friendList" styleClass="chat-list" VBox.vgrow="ALWAYS" />
    </VBox>
    <VBox alignment="CENTER" spacing="12" minWidth="0" styleClass="chat-panel" HBox.hgrow="ALWAYS">
        <HBox fx:id="chatHeader" alignment="CENTER_LEFT" spacing="12" styleClass="chat-header">
            <ImageView fx:id="chatAvatar" fitHeight="40.0" fitWidth="40.0" />
            <Label fx:id="chatName" styleClass="chat-name" />
        </HBox>
        <Button fx:id="olderButton" onAction="#loadOlder" styleClass="button-secondary" text="Show older messages" />
        <StackPane VBox.vgrow="ALWAYS">
            <ScrollPane fx:id="scroll" fitToHeight="true" fitToWidth="true" hbarPolicy="NEVER" styleClass="page-scroll">
                <VBox fx:id="messageBox" alignment="BOTTOM_LEFT" spacing="8" styleClass="chat-messages" />
            </ScrollPane>
            <Label fx:id="emptyHint" mouseTransparent="true" styleClass="muted-body" />
        </StackPane>
        <HBox fx:id="composer" alignment="CENTER_LEFT" spacing="10" styleClass="chat-composer">
            <TextField fx:id="input" onAction="#send" promptText="Write a message" HBox.hgrow="ALWAYS" />
            <Button fx:id="sendButton" minWidth="-Infinity" onAction="#send" styleClass="button-primary" text="Send">
                <graphic>
                    <ImageView fitHeight="18.0" fitWidth="18.0" preserveRatio="true" mouseTransparent="true">
                        <effect>
                            <ColorAdjust brightness="1.0" />
                        </effect>
                        <image>
                            <Image url="@../../../images/icon-send.png" />
                        </image>
                    </ImageView>
                </graphic>
            </Button>
        </HBox>
    </VBox>
    <VBox fx:id="giftPanel" maxWidth="280" minWidth="280" prefWidth="280" spacing="18" styleClass="gift-panel" />
</HBox>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/features/chat/gift-chat.fxml
````
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.ListView?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.effect.ColorAdjust?>
<?import javafx.scene.image.Image?>
<?import javafx.scene.image.ImageView?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.StackPane?>
<?import javafx.scene.layout.VBox?>

<HBox spacing="20" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.mycompany.iwishclient.chat.GiftChatController">
    <VBox minWidth="300" prefWidth="300" maxWidth="300" spacing="10" styleClass="chat-panel, chat-side">
        <TextField fx:id="giftSearch" promptText="Search gifts or friends" />
        <ListView fx:id="giftList" styleClass="chat-list" VBox.vgrow="ALWAYS" />
    </VBox>
    <VBox alignment="CENTER" spacing="12" minWidth="0" styleClass="night, gift-night" HBox.hgrow="ALWAYS">
        <HBox fx:id="chatHeader" alignment="CENTER_LEFT" spacing="12" styleClass="chat-header">
            <StackPane maxWidth="-Infinity" styleClass="night-lock">
                <Label text="🔒" />
            </StackPane>
            <VBox spacing="2">
                <Label fx:id="chatTitle" styleClass="chat-name" />
                <Label fx:id="chatSubtitle" styleClass="text-night-muted" />
            </VBox>
        </HBox>
        <Button fx:id="olderButton" onAction="#loadOlder" styleClass="button-secondary" text="Show older messages" />
        <StackPane VBox.vgrow="ALWAYS">
            <ScrollPane fx:id="scroll" fitToHeight="true" fitToWidth="true" hbarPolicy="NEVER" styleClass="page-scroll">
                <VBox fx:id="messageBox" alignment="BOTTOM_LEFT" spacing="8" styleClass="chat-messages" />
            </ScrollPane>
            <Label fx:id="emptyHint" mouseTransparent="true" styleClass="muted-body" />
        </StackPane>
        <HBox fx:id="composer" alignment="CENTER_LEFT" spacing="10" styleClass="chat-composer">
            <TextField fx:id="input" onAction="#send" promptText="Plan a surprise..." HBox.hgrow="ALWAYS" />
            <Button fx:id="sendButton" minWidth="-Infinity" onAction="#send" styleClass="button-accent" text="Send">
                <graphic>
                    <ImageView fitHeight="18.0" fitWidth="18.0" preserveRatio="true" mouseTransparent="true">
                        <effect>
                            <ColorAdjust brightness="1.0" />
                        </effect>
                        <image>
                            <Image url="@../../../images/icon-send.png" />
                        </image>
                    </ImageView>
                </graphic>
            </Button>
        </HBox>
    </VBox>
</HBox>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/features/friends/friend-wishlist.fxml
````
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.FlowPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.Region?>
<?import javafx.scene.layout.StackPane?>
<?import javafx.scene.layout.VBox?>

<StackPane xmlns="http://javafx.com/javafx/26" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.mycompany.iwishclient.friend.FriendWishListController">
    <children>

        <VBox spacing="22">
            <Label fx:id="messageLabel" managed="false" styleClass="muted" visible="false" wrapText="true" />

            <ScrollPane fitToWidth="true" hbarPolicy="NEVER" styleClass="page-scroll" VBox.vgrow="ALWAYS">
                <content>
                    <FlowPane fx:id="wishCards" hgap="24.0" prefWrapLength="900.0" vgap="24.0" />
                </content>
            </ScrollPane>
        </VBox>

        <!-- Chip in dialog (hidden until a Chip in button is clicked) -->
        <StackPane fx:id="chipDialogLayer" managed="false" styleClass="scrim" visible="false">
            <children>
                <VBox maxWidth="480.0" prefWidth="480.0" styleClass="dialog, chip-dialog">

                    <HBox alignment="CENTER_LEFT" spacing="12.0">
                        <StackPane maxHeight="44.0" maxWidth="44.0" minHeight="44.0" minWidth="44.0" prefHeight="44.0" prefWidth="44.0" styleClass="chip-dialog-icon">
                            <Label fx:id="chipDialogIcon" styleClass="chip-dialog-icon-glyph" text="💡" />
                        </StackPane>
                        <VBox spacing="2.0" HBox.hgrow="ALWAYS">
                            <Label fx:id="chipDialogTitle" styleClass="chip-dialog-title" text="Chip in for the desk lamp" />
                            <Label fx:id="chipDialogSubtitle" styleClass="chip-dialog-subtitle" text="For your friend" />
                        </VBox>
                        <Button mnemonicParsing="false" onAction="#closeChipDialog" styleClass="dialog-close" text="✕" />
                    </HBox>

                    <StackPane alignment="CENTER_LEFT" maxHeight="24.0" minHeight="24.0" prefHeight="24.0">
                        <Region maxHeight="8.0" maxWidth="1.7976931348623157E308" minHeight="8.0" styleClass="progress-track" />
                        <HBox fx:id="chipDialogProgress" alignment="CENTER_LEFT" maxWidth="288.0" prefWidth="288.0" StackPane.alignment="CENTER_LEFT">
                            <Region maxHeight="8.0" minHeight="8.0" styleClass="progress-fill" HBox.hgrow="ALWAYS" />
                        </HBox>
                        <Region maxHeight="20.0" maxWidth="24.0" minHeight="20.0" minWidth="24.0" prefHeight="20.0" prefWidth="24.0" styleClass="ribbon-bow, ribbon-bow-track" StackPane.alignment="CENTER_RIGHT" />
                    </StackPane>

                    <Label fx:id="chipDialogStatus" styleClass="wish-card-status" text="400 paid, 200 to go" />

                    <VBox spacing="6.0">
                        <Label styleClass="field-label" text="Your amount in EGP" />
                        <TextField fx:id="chipAmountField" onAction="#confirmChipIn" text="100" />
                        <Label fx:id="chipAmountError" managed="false" styleClass="chip-amount-error" text="" visible="false" wrapText="true" />
                    </VBox>

                    <HBox alignment="CENTER_LEFT" spacing="8.0">
                        <Button fx:id="chipPreset50" mnemonicParsing="false" onAction="#setAmount50" styleClass="chip-preset" text="50" />
                        <Button fx:id="chipPreset100" mnemonicParsing="false" onAction="#setAmount100" styleClass="chip-preset" text="100" />
                        <Button fx:id="chipPayRest" mnemonicParsing="false" onAction="#payRest" styleClass="chip-preset" text="Pay the rest: 200" />
                    </HBox>

                    <HBox alignment="CENTER_LEFT" spacing="8.0" styleClass="chip-notice">
                        <Label styleClass="chip-notice-icon" text="🔒" />
                        <Label fx:id="chipDialogNotice" styleClass="chip-notice-text" text="Your friend sees nothing until it's fully paid, and never the amounts." wrapText="true" HBox.hgrow="ALWAYS" />
                    </HBox>

                    <HBox spacing="12.0">
                        <Button maxWidth="1.7976931348623157E308" mnemonicParsing="false" onAction="#closeChipDialog" styleClass="button-secondary" text="Cancel" HBox.hgrow="ALWAYS" />
                        <Button fx:id="chipConfirmButton" maxWidth="1.7976931348623157E308" mnemonicParsing="false" onAction="#confirmChipIn" styleClass="button-accent" text="Chip in 100 EGP" HBox.hgrow="ALWAYS" />
                    </HBox>

                </VBox>
            </children>
        </StackPane>

    </children>
</StackPane>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/layout/connection-banner.fxml
````
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.image.Image?>
<?import javafx.scene.image.ImageView?>
<?import javafx.scene.layout.StackPane?>
<?import javafx.scene.layout.VBox?>

<StackPane fx:id="banner" styleClass="offline-overlay" visible="false" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.mycompany.iwishclient.layout.ConnectionBannerController">
    <VBox alignment="CENTER" spacing="14" maxWidth="420" maxHeight="-Infinity" styleClass="offline-card">
        <StackPane maxWidth="-Infinity" styleClass="offline-icon">
            <ImageView fitHeight="30.0" fitWidth="30.0" preserveRatio="true">
                <image>
                    <Image url="@../../images/icon-retry.png" />
                </image>
            </ImageView>
        </StackPane>
        <Label styleClass="offline-title" text="Connection lost" />
        <Label styleClass="offline-text" text="We can't reach i-Wish. Check your internet, or wait for the server to come back." textAlignment="CENTER" wrapText="true" />
        <Button fx:id="retryButton" defaultButton="true" maxWidth="Infinity" onAction="#retry" styleClass="button-accent" text="Try again" />
        <Label fx:id="status" styleClass="offline-hint" text="We also keep trying automatically." />
    </VBox>
</StackPane>
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/chat/ChatHandler.java
````java
package com.mycompany.iwishserver.chat;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishserver.OnlineClients;
import com.mycompany.iwishserver.RequestHandler;

/**
 *
 * @author youssef adly
 */
public class ChatHandler implements RequestHandler {

    private final ChatService service = new ChatService();

    @Override
    public boolean supports(String action) {
        return ChatActions.CHAT_SUMMARY.equals(action)
                || ChatActions.CHAT_MARK_READ.equals(action)
                || ChatActions.CHAT_SEND.equals(action)
                || ChatActions.CHAT_HISTORY.equals(action);
    }

    @Override
    public String handle(long userId, String action, String payload) {
        try {
            switch (action) {
                case ChatActions.CHAT_SUMMARY:
                    return service.getSummary(userId);
                case ChatActions.CHAT_MARK_READ:
                    return service.markRead(userId, read(payload).get("friendId").getAsLong());
                case ChatActions.CHAT_SEND: {
                    JsonObject data = read(payload);
                    long recipientId = data.get("recipientId").getAsLong();
                    String body = data.get("body").getAsString();
                    String result = service.sendDirectMessage(userId, recipientId, body);
                    if (result.startsWith("{")) {
                        OnlineClients.sendToUser(recipientId, ChatActions.CHAT_MESSAGE + "|" + result);
                    }
                    return result;
                }
                case ChatActions.CHAT_HISTORY: {
                    JsonObject data = read(payload);
                    long friendId = data.get("friendId").getAsLong();
                    long beforeMessageId = data.has("beforeMessageId") && !data.get("beforeMessageId").isJsonNull()
                            ? data.get("beforeMessageId").getAsLong()
                            : 0L;
                    int limit = data.has("limit") && !data.get("limit").isJsonNull()
                            ? data.get("limit").getAsInt()
                            : 50;
                    return service.getDirectHistory(userId, friendId, beforeMessageId, limit);
                }
                default:
                    return "UNKNOWN_ACTION:" + action;
            }
        } catch (RuntimeException ex) {
            return "INVALID_INPUT";
        }
    }

    private JsonObject read(String payload) {
        return JsonParser.parseString(payload).getAsJsonObject();
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/chat/ChatService.java
````java
package com.mycompany.iwishserver.chat;

/**
 *
 * @author youssef adly
 */
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mycompany.iwishserver.db.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ChatService {

    private static final int MAX_BODY_LENGTH = 2000;

    private static final String CHECK_FRIENDSHIP_SQL
            = "SELECT 1 FROM friendship WHERE user_low_id = ? AND user_high_id = ? AND status = 'ACCEPTED' LIMIT 1";

    private static final String FIND_DIRECT_CONVERSATION_SQL
            = "SELECT conversation_id FROM conversation "
            + "WHERE type = 'DIRECT' AND user_low_id = ? AND user_high_id = ? LIMIT 1";

    private static final String INSERT_DIRECT_CONVERSATION_SQL
            = "INSERT INTO conversation (type, user_low_id, user_high_id) VALUES ('DIRECT', ?, ?)";

    private static final String INSERT_MEMBER_SQL
            = "INSERT IGNORE INTO conversation_member (conversation_id, user_id) VALUES (?, ?), (?, ?)";

    private static final String INSERT_MESSAGE_SQL
            = "INSERT INTO message (conversation_id, sender_id, body) VALUES (?, ?, ?)";

    private static final String SELECT_SENT_AT_SQL
            = "SELECT sent_at FROM message WHERE message_id = ?";
    private static final int DEFAULT_HISTORY_LIMIT = 50;
    private static final int MAX_HISTORY_LIMIT = 100;

    private static final String SELECT_HISTORY_LATEST_SQL
            = "SELECT message_id, conversation_id, sender_id, body, sent_at "
            + "FROM message WHERE conversation_id = ? "
            + "ORDER BY message_id DESC LIMIT ?";

    private static final String SELECT_HISTORY_BEFORE_SQL
            = "SELECT message_id, conversation_id, sender_id, body, sent_at "
            + "FROM message WHERE conversation_id = ? AND message_id < ? "
            + "ORDER BY message_id DESC LIMIT ?";

    public String sendDirectMessage(long senderId, long recipientId, String body) {
        if (senderId <= 0 || recipientId <= 0 || senderId == recipientId || body == null) {
            return "INVALID_INPUT";
        }
        String cleanBody = body.trim();
        if (cleanBody.isEmpty() || cleanBody.length() > MAX_BODY_LENGTH) {
            return "INVALID_INPUT";
        }

        long lowId = Math.min(senderId, recipientId);
        long highId = Math.max(senderId, recipientId);

        try (Connection conn = Database.getConnection()) {
            if (!areFriends(conn, lowId, highId)) {
                return "NOT_FRIENDS";
            }

            conn.setAutoCommit(false);
            try {
                long conversationId = findOrCreateDirectConversation(conn, lowId, highId);
                ensureMembers(conn, conversationId, lowId, highId);
                long messageId = insertMessage(conn, conversationId, senderId, cleanBody);
                String sentAt = loadSentAt(conn, messageId);
                conn.commit();

                JsonObject result = new JsonObject();
                result.addProperty("messageId", messageId);
                result.addProperty("conversationId", conversationId);
                result.addProperty("senderId", senderId);
                result.addProperty("recipientId", recipientId);
                result.addProperty("body", cleanBody);
                result.addProperty("sentAt", sentAt);
                return result.toString();
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    protected boolean areFriends(Connection conn, long lowId, long highId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(CHECK_FRIENDSHIP_SQL)) {
            ps.setLong(1, lowId);
            ps.setLong(2, highId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    protected Long findDirectConversationId(Connection conn, long lowId, long highId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(FIND_DIRECT_CONVERSATION_SQL)) {
            ps.setLong(1, lowId);
            ps.setLong(2, highId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong("conversation_id") : null;
            }
        }
    }

    protected long findOrCreateDirectConversation(Connection conn, long lowId, long highId) throws SQLException {
        Long existingId = findDirectConversationId(conn, lowId, highId);
        if (existingId != null) {
            return existingId;
        }
        try (PreparedStatement ps = conn.prepareStatement(INSERT_DIRECT_CONVERSATION_SQL, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, lowId);
            ps.setLong(2, highId);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getLong(1);
                }
            }
        } catch (SQLIntegrityConstraintViolationException ex) {
            Long raceId = findDirectConversationId(conn, lowId, highId);
            if (raceId != null) {
                return raceId;
            }
            throw ex;
        }
        throw new SQLException("Creating direct conversation failed, no ID obtained.");
    }

    private void ensureMembers(Connection conn, long conversationId, long lowId, long highId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(INSERT_MEMBER_SQL)) {
            ps.setLong(1, conversationId);
            ps.setLong(2, lowId);
            ps.setLong(3, conversationId);
            ps.setLong(4, highId);
            ps.executeUpdate();
        }
    }

    private long insertMessage(Connection conn, long conversationId, long senderId, String body) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(INSERT_MESSAGE_SQL, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, conversationId);
            ps.setLong(2, senderId);
            ps.setString(3, body);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getLong(1);
                }
            }
        }
        throw new SQLException("Inserting message failed, no ID obtained.");
    }

    private String loadSentAt(Connection conn, long messageId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(SELECT_SENT_AT_SQL)) {
            ps.setLong(1, messageId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString("sent_at") : "";
            }
        }
    }

    public String getSummary(long userId) {
        String sql = "SELECT CASE WHEN c.user_low_id = ? THEN c.user_high_id ELSE c.user_low_id END AS friend_id, "
                + "m.message_id, m.sender_id, m.body, m.sent_at, "
                + "(SELECT COUNT(*) FROM message u WHERE u.conversation_id = c.conversation_id "
                + "AND u.sender_id <> cm.user_id AND u.message_id > cm.last_read_message_id) AS unread "
                + "FROM conversation c "
                + "JOIN conversation_member cm ON cm.conversation_id = c.conversation_id AND cm.user_id = ? "
                + "JOIN message m ON m.message_id = "
                + "(SELECT MAX(message_id) FROM message WHERE conversation_id = c.conversation_id) "
                + "WHERE c.type = 'DIRECT' AND EXISTS (SELECT 1 FROM friendship f "
                + "WHERE f.user_low_id = c.user_low_id AND f.user_high_id = c.user_high_id "
                + "AND f.status = 'ACCEPTED')";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, userId);
            ps.setLong(2, userId);
            JsonArray result = new JsonArray();
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    JsonObject item = new JsonObject();
                    item.addProperty("friendId", rs.getLong("friend_id"));
                    item.addProperty("messageId", rs.getLong("message_id"));
                    item.addProperty("senderId", rs.getLong("sender_id"));
                    item.addProperty("body", rs.getString("body"));
                    item.addProperty("sentAt", rs.getString("sent_at"));
                    item.addProperty("unread", rs.getInt("unread"));
                    result.add(item);
                }
            }
            return result.toString();
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    public String markRead(long userId, long friendId) {
        String sql = "UPDATE conversation_member cm "
                + "JOIN conversation c ON c.conversation_id = cm.conversation_id "
                + "SET cm.last_read_message_id = "
                + "(SELECT COALESCE(MAX(m.message_id), 0) FROM message m WHERE m.conversation_id = c.conversation_id) "
                + "WHERE cm.user_id = ? AND c.type = 'DIRECT' AND c.user_low_id = ? AND c.user_high_id = ?";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, userId);
            ps.setLong(2, Math.min(userId, friendId));
            ps.setLong(3, Math.max(userId, friendId));
            ps.executeUpdate();
            return "OK";
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    public String getDirectHistory(long userId, long friendId, long beforeMessageId, int limit) {
        if (userId <= 0 || friendId <= 0 || userId == friendId) {
            return "INVALID_INPUT";
        }
        int safeLimit = (limit <= 0 || limit > MAX_HISTORY_LIMIT) ? DEFAULT_HISTORY_LIMIT : limit;
        long lowId = Math.min(userId, friendId);
        long highId = Math.max(userId, friendId);

        try (Connection conn = Database.getConnection()) {
            Long conversationId = findDirectConversationId(conn, lowId, highId);
            if (conversationId == null) {
                return "[]";
            }

            String sql = beforeMessageId > 0 ? SELECT_HISTORY_BEFORE_SQL : SELECT_HISTORY_LATEST_SQL;
            List<JsonObject> items = new ArrayList<>();

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, conversationId);
                if (beforeMessageId > 0) {
                    ps.setLong(2, beforeMessageId);
                    ps.setInt(3, safeLimit);
                } else {
                    ps.setInt(2, safeLimit);
                }

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        JsonObject item = new JsonObject();
                        item.addProperty("messageId", rs.getLong("message_id"));
                        item.addProperty("conversationId", rs.getLong("conversation_id"));
                        item.addProperty("senderId", rs.getLong("sender_id"));
                        item.addProperty("body", rs.getString("body"));
                        item.addProperty("sentAt", rs.getString("sent_at"));
                        items.add(item);
                    }
                }
            }
            Collections.reverse(items);
            JsonArray result = new JsonArray();
            for (JsonObject item : items) {
                result.add(item);
            }
            return result.toString();
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/chat/GiftChatService.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.chat;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mycompany.iwishserver.db.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ranamustafa
 */
public class GiftChatService {

    private static final int MAX_BODY_LENGTH = 2000;

    private static final String MEMBERS_OF_ITEM
            = "SELECT CASE WHEN f.user_low_id = wl.owner_id THEN f.user_high_id ELSE f.user_low_id END AS member_id "
            + "FROM wish_item wi "
            + "JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
            + "JOIN friendship f ON f.status = 'ACCEPTED' "
            + "AND (f.user_low_id = wl.owner_id OR f.user_high_id = wl.owner_id) "
            + "WHERE wi.wish_item_id = ? AND wi.status = 'ACTIVE' "
            + "AND EXISTS (SELECT 1 FROM contribution co WHERE co.wish_item_id = wi.wish_item_id "
            + "AND co.status = 'ACTIVE' AND co.contributor_id = "
            + "CASE WHEN f.user_low_id = wl.owner_id THEN f.user_high_id ELSE f.user_low_id END)";

    public String list(long userId) {
        String sql = "SELECT wi.wish_item_id, ci.name AS item_name, o.user_id AS owner_id, o.display_name AS owner_name, "
                + "m.message_id, m.sender_id, m.body, m.sent_at, "
                + "(SELECT COUNT(*) FROM message u WHERE u.conversation_id = c.conversation_id "
                + "AND u.sender_id <> ? AND u.message_id > COALESCE(cm.last_read_message_id, 0)) AS unread "
                + "FROM friendship f "
                + "JOIN user_app o ON o.user_id = CASE WHEN f.user_low_id = ? THEN f.user_high_id ELSE f.user_low_id END "
                + "JOIN wish_list wl ON wl.owner_id = o.user_id "
                + "JOIN wish_item wi ON wi.wish_list_id = wl.wish_list_id AND wi.status = 'ACTIVE' "
                + "JOIN catalog_item ci ON ci.item_id = wi.item_id "
                + "LEFT JOIN conversation c ON c.wish_item_id = wi.wish_item_id "
                + "LEFT JOIN conversation_member cm ON cm.conversation_id = c.conversation_id AND cm.user_id = ? "
                + "LEFT JOIN message m ON m.message_id = "
                + "(SELECT MAX(message_id) FROM message WHERE conversation_id = c.conversation_id) "
                + "WHERE f.status = 'ACCEPTED' AND (f.user_low_id = ? OR f.user_high_id = ?) "
                + "AND EXISTS (SELECT 1 FROM contribution co WHERE co.wish_item_id = wi.wish_item_id "
                + "AND co.status = 'ACTIVE' AND co.contributor_id = ?) "
                + "ORDER BY m.message_id DESC, o.display_name, ci.name";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 1; i <= 6; i++) {
                ps.setLong(i, userId);
            }
            JsonArray result = new JsonArray();
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    JsonObject item = new JsonObject();
                    item.addProperty("wishItemId", rs.getLong("wish_item_id"));
                    item.addProperty("itemName", rs.getString("item_name"));
                    item.addProperty("ownerId", rs.getLong("owner_id"));
                    item.addProperty("ownerName", rs.getString("owner_name"));
                    item.addProperty("messageId", rs.getLong("message_id"));
                    item.addProperty("senderId", rs.getLong("sender_id"));
                    item.addProperty("body", rs.getString("body"));
                    item.addProperty("sentAt", rs.getString("sent_at"));
                    item.addProperty("unread", rs.getInt("unread"));
                    result.add(item);
                }
            }
            return result.toString();
        } catch (SQLException ex) {
            return dbError(ex);
        }
    }

    public List<Long> members(long wishItemId) {
        List<Long> members = new ArrayList<>();
        try (Connection conn = Database.getConnection()) {
            members = members(conn, wishItemId);
        } catch (SQLException ex) {
            dbError(ex);
        }
        return members;
    }

    public String send(long userId, long wishItemId, String body) {
        String cleanBody = body == null ? "" : body.trim();
        if (cleanBody.isEmpty() || cleanBody.length() > MAX_BODY_LENGTH) {
            return "INVALID_INPUT";
        }
        try (Connection conn = Database.getConnection()) {
            if (!members(conn, wishItemId).contains(userId)) {
                return "NOT_ALLOWED";
            }
            long conversationId = openConversation(conn, wishItemId, userId);
            long messageId;
            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO message (conversation_id, sender_id, body) VALUES (?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS)) {
                ps.setLong(1, conversationId);
                ps.setLong(2, userId);
                ps.setString(3, cleanBody);
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    keys.next();
                    messageId = keys.getLong(1);
                }
            }
            try (PreparedStatement ps = conn.prepareStatement(selectMessages("m.message_id = ?"))) {
                ps.setLong(1, messageId);
                try (ResultSet rs = ps.executeQuery()) {
                    rs.next();
                    return toJson(rs, wishItemId).toString();
                }
            }
        } catch (SQLException ex) {
            return dbError(ex);
        }
    }

    public String history(long userId, long wishItemId, long beforeMessageId, int limit) {
        int safeLimit = limit <= 0 || limit > 100 ? 50 : limit;
        String sql = selectMessages("c.wish_item_id = ? AND m.message_id < ?")
                + " ORDER BY m.message_id DESC LIMIT ?";
        try (Connection conn = Database.getConnection()) {
            if (!members(conn, wishItemId).contains(userId)) {
                return "NOT_ALLOWED";
            }
            List<JsonObject> newestFirst = new ArrayList<>();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, wishItemId);
                ps.setLong(2, beforeMessageId > 0 ? beforeMessageId : Long.MAX_VALUE);
                ps.setInt(3, safeLimit);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        newestFirst.add(toJson(rs, wishItemId));
                    }
                }
            }
            JsonArray result = new JsonArray();
            for (int i = newestFirst.size() - 1; i >= 0; i--) {
                result.add(newestFirst.get(i));
            }
            return result.toString();
        } catch (SQLException ex) {
            return dbError(ex);
        }
    }

    public String markRead(long userId, long wishItemId) {
        try (Connection conn = Database.getConnection()) {
            if (!members(conn, wishItemId).contains(userId)) {
                return "NOT_ALLOWED";
            }
            long conversationId = openConversation(conn, wishItemId, userId);
            try (PreparedStatement ps = conn.prepareStatement(
                    "UPDATE conversation_member SET last_read_message_id = "
                    + "(SELECT COALESCE(MAX(message_id), 0) FROM message WHERE conversation_id = ?) "
                    + "WHERE conversation_id = ? AND user_id = ?")) {
                ps.setLong(1, conversationId);
                ps.setLong(2, conversationId);
                ps.setLong(3, userId);
                ps.executeUpdate();
            }
            return "OK";
        } catch (SQLException ex) {
            return dbError(ex);
        }
    }

    private List<Long> members(Connection conn, long wishItemId) throws SQLException {
        List<Long> members = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(MEMBERS_OF_ITEM)) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    members.add(rs.getLong("member_id"));
                }
            }
        }
        return members;
    }

    private long openConversation(Connection conn, long wishItemId, long userId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT IGNORE INTO conversation (type, wish_item_id) VALUES ('GIFT', ?)")) {
            ps.setLong(1, wishItemId);
            ps.executeUpdate();
        }
        long conversationId;
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT conversation_id FROM conversation WHERE wish_item_id = ?")) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                conversationId = rs.getLong(1);
            }
        }
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT IGNORE INTO conversation_member (conversation_id, user_id) VALUES (?, ?)")) {
            ps.setLong(1, conversationId);
            ps.setLong(2, userId);
            ps.executeUpdate();
        }
        return conversationId;
    }

    private String selectMessages(String where) {
        return "SELECT m.message_id, m.sender_id, u.display_name, m.body, m.sent_at "
                + "FROM message m "
                + "JOIN conversation c ON c.conversation_id = m.conversation_id "
                + "JOIN user_app u ON u.user_id = m.sender_id "
                + "WHERE " + where;
    }

    private JsonObject toJson(ResultSet rs, long wishItemId) throws SQLException {
        JsonObject message = new JsonObject();
        message.addProperty("wishItemId", wishItemId);
        message.addProperty("messageId", rs.getLong("message_id"));
        message.addProperty("senderId", rs.getLong("sender_id"));
        message.addProperty("senderName", rs.getString("display_name"));
        message.addProperty("body", rs.getString("body"));
        message.addProperty("sentAt", rs.getString("sent_at"));
        return message;
    }

    private String dbError(SQLException ex) {
        System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
        return "DB_ERROR";
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/contribution/ContributionService.java
````java
/*
         * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
         * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.contribution;

import com.mycompany.iwishserver.db.Database;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.mycompany.common.model.NotificationType;
import com.mycompany.iwishserver.Notifier;
import com.mycompany.iwishserver.notification.NotificationService;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author mbp
 */
public class ContributionService {

    private static final Logger LOG = LoggerFactory.getLogger(ContributionService.class);
    private final NotificationService notificationService = new NotificationService();

    private record WishItemRow(long wishListId, long ownerId, String itemName, BigDecimal targetPrice, String status) {}

    private record RefundRow(long contributorId, BigDecimal amount) {}

    public ContributionResult contribute(long contributorId, long wishItemId, String amountText, String requestKeyText) {

        if (contributorId <= 0) {
            return ContributionResult.failure("UNAUTHENTICATED", "Sign in first.");
        }
        if (wishItemId <= 0) {
            return ContributionResult.failure("VALIDATION", "wishItemId must be positive.");
        }

        if (requestKeyText == null || requestKeyText.trim().isEmpty()) {
            return ContributionResult.failure("VALIDATION", "requestKey must be a UUID.");
        }

        String cleanRequestKey = requestKeyText.trim();
        if (!cleanRequestKey.matches(
                "[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}")) {
            return ContributionResult.failure("VALIDATION", "requestKey must be a UUID.");
        }

        String canonicalRequestKey;
        try {
            canonicalRequestKey = UUID.fromString(cleanRequestKey).toString();
        } catch (IllegalArgumentException e) {
            return ContributionResult.failure("VALIDATION", "requestKey must be a UUID.");
        }

        if (amountText == null || amountText.trim().isEmpty()) {
            return ContributionResult.failure("VALIDATION", "amount is required.");
        }

        String cleanAmount = amountText.trim();
        if (!cleanAmount.matches("\\d+(\\.\\d{1,2})?")) {
            return ContributionResult.failure("VALIDATION",
                    "amount must be a positive number with at most 2 decimals.");
        }

        BigDecimal amount;
        try {
            amount = new BigDecimal(cleanAmount);
        } catch (NumberFormatException e) {
            return ContributionResult.failure("VALIDATION",
                    "amount must be a positive number with at most 2 decimals.");
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return ContributionResult.failure("VALIDATION", "amount must be a positive number with at most 2 decimals.");
        }
        if (amount.compareTo(new BigDecimal("99999999.99")) > 0) {
            return ContributionResult.failure("VALIDATION",
                    "amount exceeds the maximum allowed (99999999.99).");
        }

        if (amount.scale() > 2) {
            return ContributionResult.failure("VALIDATION", "amount must be a positive number with at most 2 decimals.");
        }

        amount = amount.setScale(2, RoundingMode.UNNECESSARY);
        Set<Long> notifyRecipients = new LinkedHashSet<>();

        try (Connection conn = Database.getConnection()) {
            conn.setAutoCommit(false);
            try {

                Long existingWishItemId = findExistingWishItemId(conn, contributorId, canonicalRequestKey, false);
                if (existingWishItemId != null) {
                    ContributionResult result = loadProgress(conn, existingWishItemId);
                    conn.commit();
                    return result;
                }

                WishItemRow wishItem = lockWishItem(conn, wishItemId);
                if (wishItem == null) {
                    conn.commit();
                    return ContributionResult.failure("NOT_FOUND", "Wish item not found.");
                }

                existingWishItemId = findExistingWishItemId(conn, contributorId, canonicalRequestKey, true);
                if (existingWishItemId != null) {
                    ContributionResult result = loadProgress(conn, existingWishItemId);
                    conn.commit();
                    return result;
                }

                if (!"ACTIVE".equals(wishItem.status())) {
                    conn.commit();
                    String msg = "COMPLETED".equals(wishItem.status())
                            ? "This wish has already been completed."
                            : "This wish has been cancelled.";
                    return ContributionResult.failure("CONFLICT", msg);
                }

                if (wishItem.ownerId() == contributorId) {
                    conn.commit();
                    return ContributionResult.failure("CONFLICT", "You cannot contribute to your own wish.");
                }

                BigDecimal raised = calculateRaisedForUpdate(conn, wishItemId);

                BigDecimal remaining = wishItem.targetPrice().subtract(raised);
                if (amount.compareTo(remaining) > 0) {
                    conn.commit();
                    return ContributionResult.failure(
                            "AMOUNT_EXCEEDS_REMAINING",
                            "Amount exceeds the remaining " + remaining.toPlainString() + "."
                    );
                }

                try (PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO contribution (wish_item_id, contributor_id, amount, status, request_key) "
                        + "VALUES (?, ?, ?, 'ACTIVE', ?)")) {
                    ps.setLong(1, wishItemId);
                    ps.setLong(2, contributorId);
                    ps.setBigDecimal(3, amount);
                    ps.setString(4, canonicalRequestKey);
                    ps.executeUpdate();
                }

                BigDecimal newRaised = raised.add(amount);
                BigDecimal newRemaining = wishItem.targetPrice().subtract(newRaised);
                boolean completed = newRaised.compareTo(wishItem.targetPrice()) == 0;

                // Locking (current) read so contributions committed by other
                // transactions are visible even under REPEATABLE READ.
                Set<Long> contributorIds = new LinkedHashSet<>();
                try (PreparedStatement ps = conn.prepareStatement(
                        "SELECT contributor_id FROM contribution "
                        + "WHERE wish_item_id = ? AND status = 'ACTIVE' "
                        + "ORDER BY contribution_id FOR UPDATE")) {
                    ps.setLong(1, wishItemId);
                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            contributorIds.add(rs.getLong("contributor_id"));
                        }
                    }
                }

                // Tell the other people who already contributed to this gift
                // that this contributor also chipped in.
                String actorName = null;
                for (Long recipientId : contributorIds) {
                    if (recipientId.longValue() == contributorId) {
                        continue;
                    }
                    if (actorName == null) {
                        actorName = findDisplayName(conn, contributorId);
                    }
                    String contributedBody = actorName + " also chipped in for \""
                            + wishItem.itemName() + "\", a gift you contributed to.";
                    notificationService.create(
                            conn,
                            recipientId,
                            NotificationType.GIFT_CONTRIBUTED,
                            contributorId,
                            wishItemId,
                            contributedBody
                    );
                    notifyRecipients.add(recipientId);
                }

                if (completed) {
                    try (PreparedStatement ps = conn.prepareStatement(
                            "UPDATE wish_item "
                            + "SET status = 'COMPLETED', completed_at = NOW(3) "
                            + "WHERE wish_item_id = ? AND status = 'ACTIVE'")) {
                        ps.setLong(1, wishItemId);
                        int updated = ps.executeUpdate();

                        if (updated != 1) {
                            conn.rollback();
                            LOG.error("Expected 1 wish_item row updated to COMPLETED for wishItemId={}, got {}",
                                    wishItemId, updated);
                            return ContributionResult.failure("INTERNAL", "Could not save the contribution.");
                        }
                    }

                    String fundedBody = "The gift \"" + wishItem.itemName() + "\" you contributed to is now fully funded!";
                    for (Long recipientId : contributorIds) {
                        notificationService.create(
                                conn,
                                recipientId,
                                NotificationType.GIFT_FUNDED,
                                contributorId,
                                wishItemId,
                                fundedBody
                        );
                        notifyRecipients.add(recipientId);
                    }

                    String receivedBody = "Your wish \"" + wishItem.itemName()
                            + "\" has been fully funded! A surprise from your friends is waiting for you.";
                    notificationService.create(
                            conn,
                            wishItem.ownerId(),
                            NotificationType.GIFT_RECEIVED,
                            contributorId,
                            wishItemId,
                            receivedBody
                    );
                    notifyRecipients.add(wishItem.ownerId());
                }
                conn.commit();
                for (Long recipientId : notifyRecipients) {
                    Notifier.push(recipientId, "NOTIFICATIONS_CHANGED");
                }
                return ContributionResult.success(
                        newRaised.setScale(2),
                        newRemaining.setScale(2),
                        completed
                );

            } catch (SQLIntegrityConstraintViolationException e) {
                conn.rollback();

                if (e.getErrorCode() == 1062) {
                    Long existingWishItemId = findExistingWishItemId(conn, contributorId, canonicalRequestKey, false);
                    if (existingWishItemId != null) {
                        ContributionResult result = loadProgress(conn, existingWishItemId);
                        conn.commit();
                        return result;
                    }
                    conn.commit();
                }
                LOG.error("Could not save contribution", e);
                return ContributionResult.failure("INTERNAL", "Could not save the contribution.");

            } catch (SQLException e) {
                conn.rollback();
                LOG.error("Could not save contribution", e);
                return ContributionResult.failure("INTERNAL", "Could not save the contribution.");
            } finally {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException ignored) {
                }
            }
        } catch (SQLException e) {
            LOG.error("Could not save contribution", e);
            return ContributionResult.failure("INTERNAL", "Could not save the contribution.");
        }
    }

    public CancelResult cancelWishItem(long requesterId, long wishItemId) {
        if (requesterId <= 0) {
            return CancelResult.failure("UNAUTHENTICATED", "Sign in first.");
        }
        if (wishItemId <= 0) {
            return CancelResult.failure("VALIDATION", "wishItemId must be positive.");
        }

        Set<Long> notifyRecipients = new LinkedHashSet<>();
        try (Connection conn = Database.getConnection()) {
            conn.setAutoCommit(false);
            try {
                WishItemRow wishItem = lockWishItem(conn, wishItemId);
                if (wishItem == null) {
                    conn.commit();
                    return CancelResult.failure("NOT_FOUND", "Wish item not found.");
                }

                if (wishItem.ownerId() != requesterId) {
                    conn.commit();
                    return CancelResult.failure("CONFLICT", "You can only cancel your own wish items.");
                }

                if ("COMPLETED".equals(wishItem.status())) {
                    conn.commit();
                    return CancelResult.failure("CONFLICT", "Completed wishes cannot be cancelled.");
                }
                if ("CANCELLED".equals(wishItem.status())) {
                    conn.commit();
                    return CancelResult.failure("CONFLICT", "This wish has already been cancelled.");
                }

                List<RefundRow> activeContributions = new ArrayList<>();
                try (PreparedStatement ps = conn.prepareStatement(
                        "SELECT contributor_id, amount FROM contribution "
                        + "WHERE wish_item_id = ? AND status = 'ACTIVE' FOR UPDATE")) {
                    ps.setLong(1, wishItemId);
                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            activeContributions.add(new RefundRow(
                                    rs.getLong("contributor_id"),
                                    rs.getBigDecimal("amount")
                            ));
                        }
                    }
                }

                try (PreparedStatement ps = conn.prepareStatement(
                        "UPDATE wish_item SET status = 'CANCELLED' "
                        + "WHERE wish_item_id = ? AND status = 'ACTIVE'")) {
                    ps.setLong(1, wishItemId);
                    if (ps.executeUpdate() != 1) {
                        conn.rollback();
                        return CancelResult.failure("CONFLICT", "Could not cancel the wish item.");
                    }
                }

                int refundedCount = 0;
                try (PreparedStatement ps = conn.prepareStatement(
                        "UPDATE contribution SET status = 'REFUNDED' "
                        + "WHERE wish_item_id = ? AND status = 'ACTIVE'")) {
                    ps.setLong(1, wishItemId);
                    refundedCount = ps.executeUpdate();
                }

                BigDecimal refundedTotal = BigDecimal.ZERO;
                for (RefundRow c : activeContributions) {
                    refundedTotal = refundedTotal.add(c.amount());
                    String body = "Your contribution of " + c.amount().setScale(2).toPlainString()
                            + " for \"" + wishItem.itemName() + "\" has been refunded.";
                    notificationService.create(
                            conn,
                            c.contributorId(),
                            NotificationType.CONTRIBUTION_REFUNDED,
                            requesterId,
                            wishItemId,
                            body
                    );
                    notifyRecipients.add(c.contributorId());
                }

                conn.commit();
                for (Long recipientId : notifyRecipients) {
                    Notifier.push(recipientId, "NOTIFICATIONS_CHANGED");
                }
                return CancelResult.success(refundedCount, refundedTotal.setScale(2));

            } catch (SQLException e) {
                conn.rollback();
                LOG.error("Could not cancel wish item", e);
                return CancelResult.failure("INTERNAL", "Could not cancel the wish item.");
            } finally {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException ignored) {
                }
            }
        } catch (SQLException e) {
            LOG.error("Could not cancel wish item", e);
            return CancelResult.failure("INTERNAL", "Could not cancel the wish item.");
        }
    }

    private Long findExistingWishItemId(Connection conn, long contributorId, String requestKey, boolean forUpdate)
            throws SQLException {
        String sql = "SELECT wish_item_id FROM contribution WHERE contributor_id = ? AND request_key = ?"
                + (forUpdate ? " FOR UPDATE" : "");
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, contributorId);
            ps.setString(2, requestKey);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong("wish_item_id") : null;
            }
        }
    }

    private ContributionResult loadProgress(Connection conn, long wishItemId) throws SQLException {
        String itemSql = "SELECT target_price, status FROM wish_item WHERE wish_item_id = ? FOR UPDATE";
        BigDecimal targetPrice;
        String status;
        try (PreparedStatement ps = conn.prepareStatement(itemSql)) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return ContributionResult.failure("NOT_FOUND", "Wish item not found.");
                }
                targetPrice = rs.getBigDecimal("target_price");
                status = rs.getString("status");
            }
        }

        BigDecimal raised = calculateRaisedForUpdate(conn, wishItemId);
        BigDecimal remaining = targetPrice.subtract(raised);
        boolean completed = "COMPLETED".equals(status);
        return ContributionResult.success(raised.setScale(2), remaining.setScale(2), completed);
    }

    private String findDisplayName(Connection conn, long userId) throws SQLException {
        String sql = "SELECT display_name FROM user_app WHERE user_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString("display_name") : "A friend";
            }
        }
    }

    private WishItemRow lockWishItem(Connection conn, long wishItemId) throws SQLException {
        String sql = "SELECT wi.wish_list_id, wl.owner_id, ci.name AS item_name, wi.target_price, wi.status "
                + "FROM wish_item wi "
                + "JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                + "JOIN catalog_item ci ON ci.item_id = wi.item_id "
                + "WHERE wi.wish_item_id = ? "
                + "FOR UPDATE OF wi";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return new WishItemRow(
                        rs.getLong("wish_list_id"),
                        rs.getLong("owner_id"),
                        rs.getString("item_name"),
                        rs.getBigDecimal("target_price"),
                        rs.getString("status")
                );
            }
        }
    }

    private BigDecimal calculateRaisedForUpdate(Connection conn, long wishItemId) throws SQLException {
        String sql = "SELECT amount FROM contribution WHERE wish_item_id = ? AND status = 'ACTIVE' FOR UPDATE";
        BigDecimal raised = BigDecimal.ZERO;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    raised = raised.add(rs.getBigDecimal("amount"));
                }
            }
        }
        return raised;
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/db/DatabaseConfig.java
````java
package com.mycompany.iwishserver.db;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public record DatabaseConfig(
        String url,
        String username,
        String password,
        int maximumPoolSize,
        int minimumIdle,
        long connectionTimeoutMs,
        long idleTimeoutMs,
        long maxLifetimeMs
        ) {

    private static final String RESOURCE = "/com/mycompany/iwishserver/db.properties";
    private static final String CONFIG_FILE_PROPERTY = "iwish.db.config";
    private static final String DEFAULT_CONFIG_FILE = "db.properties";

    /**
     * Loads the database settings in this order:
     * <ol>
     *   <li>the file given with {@code -Diwish.db.config=/path/to/db.properties}, if set;</li>
     *   <li>{@code ./db.properties} in the working directory, if present;</li>
     *   <li>{@code db.properties} on the classpath, if present;</li>
     *   <li>the built-in defaults.</li>
     * </ol>
     * Environment variables ({@code IWISH_DB_URL}, {@code IWISH_DB_USER},
     * {@code IWISH_DB_PASSWORD}) override the url, username and password from
     * any of these sources.
     */
    public static DatabaseConfig load() {
        Properties properties = new Properties();
        String configuredPath = System.getProperty(CONFIG_FILE_PROPERTY);
        if (configuredPath != null && !configuredPath.isBlank()) {
            Path path = Path.of(configuredPath.trim());
            if (!Files.isRegularFile(path)) {
                throw new IllegalStateException(
                        "Database configuration file not found: " + path.toAbsolutePath());
            }
            loadFile(path, properties);
        } else {
            Path workingDirectoryFile = Path.of(DEFAULT_CONFIG_FILE);
            if (Files.isRegularFile(workingDirectoryFile)) {
                loadFile(workingDirectoryFile, properties);
            } else {
                loadClasspath(properties);
            }
        }

        return new DatabaseConfig(
                value(properties, "db.url", "IWISH_DB_URL", "jdbc:mysql://localhost:3306/iwish"),
                value(properties, "db.username", "IWISH_DB_USER", "iwish"),
                value(properties, "db.password", "IWISH_DB_PASSWORD", "iwish123"),
                intValue(properties, "db.pool.maximumPoolSize", 10),
                intValue(properties, "db.pool.minimumIdle", 2),
                longValue(properties, "db.pool.connectionTimeoutMs", 10_000L),
                longValue(properties, "db.pool.idleTimeoutMs", 300_000L),
                longValue(properties, "db.pool.maxLifetimeMs", 1_800_000L)
        );
    }

    private static void loadFile(Path path, Properties properties) {
        try (InputStream in = Files.newInputStream(path)) {
            properties.load(in);
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Could not read database configuration: " + path.toAbsolutePath(), e);
        }
    }

    private static void loadClasspath(Properties properties) {
        try (InputStream in = DatabaseConfig.class.getResourceAsStream(RESOURCE)) {
            if (in != null) {
                properties.load(in);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not read database configuration: " + RESOURCE, e);
        }
    }

    private static String value(Properties properties, String propertyKey, String envKey, String fallback) {
        String fromEnv = System.getenv(envKey);
        if (fromEnv != null && !fromEnv.isBlank()) {
            return fromEnv.trim();
        }
        String fromFile = properties.getProperty(propertyKey);
        if (fromFile != null && !fromFile.isBlank()) {
            return fromFile.trim();
        }
        return fallback;
    }

    private static int intValue(Properties properties, String key, int fallback) {
        String raw = properties.getProperty(key);
        return raw == null || raw.isBlank() ? fallback : Integer.parseInt(raw.trim());
    }

    private static long longValue(Properties properties, String key, long fallback) {
        String raw = properties.getProperty(key);
        return raw == null || raw.isBlank() ? fallback : Long.parseLong(raw.trim());
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/notification/NotificationHandler.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.notification;

import com.google.gson.JsonParser;
import com.mycompany.iwishserver.RequestHandler;

/**
 *
 * @author ranamustafa
 */
public class NotificationHandler implements RequestHandler {

    public final NotificationService service = new NotificationService();

    @Override
    public boolean supports(String action) {
        switch (action) {
            case NotificationActions.NOTIFICATION_LIST:
            case NotificationActions.NOTIFICATION_MARK_READ:
            case NotificationActions.NOTIFICATION_UNREAD_COUNT:
            case NotificationActions.NOTIFICATION_DELETE:
                return true;
            default:
                return false;
        }
    }

    @Override
    public String handle(long userId, String action, String payload) {
        try {
            switch (action) {
                case NotificationActions.NOTIFICATION_LIST:
                    return service.listNotifications(userId);
                case NotificationActions.NOTIFICATION_MARK_READ: {
                    long notificationId = JsonParser.parseString(payload).getAsJsonObject().get("notificationId").getAsLong();
                    return service.markRead(userId, notificationId);
                }
                case NotificationActions.NOTIFICATION_UNREAD_COUNT:
                    return String.valueOf(service.countUnreadNotifications(userId));
                case NotificationActions.NOTIFICATION_DELETE: {
                    long notificationId = JsonParser.parseString(payload).getAsJsonObject().get("notificationId").getAsLong();
                    return service.delete(userId, notificationId);
                }
                default:
                    return "UNKNOWN_ACTION:" + action;
            }
        } catch (RuntimeException ex) {
            return "INVALID_INPUT";
        }
    }

}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/profile/ProfileActions.java
````java
package com.mycompany.iwishserver.profile;

public final class ProfileActions {

    public static final String PROFILE_GET = "PROFILE_GET";
    public static final String PROFILE_UPDATE_AVATAR = "PROFILE_UPDATE_AVATAR";
    public static final String PROFILE_UPDATE_BIRTHDATE = "PROFILE_UPDATE_BIRTHDATE";

    private ProfileActions() {
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/profile/ProfileHandler.java
````java
package com.mycompany.iwishserver.profile;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.mycompany.iwishserver.RequestHandler;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ProfileHandler implements RequestHandler {

    private final ProfileService service = new ProfileService();
    private final Gson gson = new Gson();

    @Override
    public boolean supports(String action) {
        return ProfileActions.PROFILE_GET.equals(action)
                || ProfileActions.PROFILE_UPDATE_AVATAR.equals(action)
                || ProfileActions.PROFILE_UPDATE_BIRTHDATE.equals(action);
    }

    @Override
    public String handle(long userId, String action, String payload) {
        if (ProfileActions.PROFILE_GET.equals(action)) {
            return handleGetProfile(userId);
        }
        if (ProfileActions.PROFILE_UPDATE_AVATAR.equals(action)) {
            return handleUpdateAvatar(userId, payload);
        }
        if (ProfileActions.PROFILE_UPDATE_BIRTHDATE.equals(action)) {
            return handleUpdateBirthdate(userId, payload);
        }
        return "UNKNOWN_ACTION:" + action;
    }

    private String handleGetProfile(long userId) {
        ProfileService.ProfileInfoResult result = service.getProfile(userId);
        if (!result.ok()) {
            return errorJson(result.errorCode(), result.message());
        }
        JsonObject out = new JsonObject();
        out.addProperty("ok", true);
        out.addProperty("displayName", result.displayName());
        out.addProperty("email", result.email());
        if (result.birthdate() != null) {
            out.addProperty("birthdate", result.birthdate());
        } else {
            out.add("birthdate", null);
        }
        return gson.toJson(out);
    }

    private String handleUpdateAvatar(long userId, String payload) {
        JsonObject data = parseJsonObject(payload);
        if (data == null) {
            return errorJson("VALIDATION", "Payload must be a JSON object.");
        }

        String avatar = readString(data, "avatar");
        ProfileService.ProfileResult result = service.updateAvatar(userId, avatar);
        if (!result.ok()) {
            return errorJson(result.errorCode(), result.message());
        }
        JsonObject out = new JsonObject();
        out.addProperty("ok", true);
        out.addProperty("avatarId", result.avatarId());
        out.addProperty("avatarName", result.avatarName());
        out.addProperty("avatarImage", result.avatarImage());
        return gson.toJson(out);
    }

    private String handleUpdateBirthdate(long userId, String payload) {
        JsonObject data = parseJsonObject(payload);
        if (data == null) {
            return errorJson("VALIDATION", "Payload must be a JSON object.");
        }
        String rawBirthdate = readString(data, "birthdate");
        LocalDate birthdate = null;
        if (rawBirthdate != null && !rawBirthdate.isBlank()) {
            try {
                birthdate = LocalDate.parse(rawBirthdate.trim());
            } catch (DateTimeParseException ex) {
                return errorJson("VALIDATION", "Date of birth must be in YYYY-MM-DD format.");
            }
        }
        ProfileService.BirthdateUpdateResult result = service.updateBirthdate(userId, birthdate);
        if (!result.ok()) {
            return errorJson(result.errorCode(), result.message());
        }
        JsonObject out = new JsonObject();
        out.addProperty("ok", true);
        out.addProperty("birthdate", result.birthdate());
        return gson.toJson(out);
    }

    private static JsonObject parseJsonObject(String payload) {
        try {
            JsonElement parsed = JsonParser.parseString(payload == null ? "" : payload);
            return parsed.isJsonObject() ? parsed.getAsJsonObject() : null;
        } catch (RuntimeException ex) {
            return null;
        }
    }

    private static String readString(JsonObject data, String field) {
        JsonElement element = data.get(field);
        if (element == null || element.isJsonNull() || !element.isJsonPrimitive()) {
            return null;
        }
        JsonPrimitive primitive = element.getAsJsonPrimitive();
        if (primitive.isBoolean()) {
            return null;
        }
        return primitive.getAsString();
    }

    private String errorJson(String errorCode, String message) {
        JsonObject out = new JsonObject();
        out.addProperty("ok", false);
        out.addProperty("errorCode", errorCode);
        out.addProperty("message", message == null ? "" : message);
        return gson.toJson(out);
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/profile/ProfileService.java
````java
package com.mycompany.iwishserver.profile;

import com.mycompany.iwishserver.db.Database;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Locale;

public class ProfileService {

    public record ProfileResult(
            boolean ok,
            String errorCode,
            String message,
            long avatarId,
            String avatarName,
            String avatarImage) {

        static ProfileResult ok(long avatarId, String avatarName, String avatarImage) {
            return new ProfileResult(true, null, null, avatarId, avatarName, avatarImage);
        }

        static ProfileResult error(String errorCode, String message) {
            return new ProfileResult(false, errorCode, message, 0L, null, null);
        }
    }

    public record ProfileInfoResult(
            boolean ok,
            String errorCode,
            String message,
            String displayName,
            String email,
            String birthdate) {

        static ProfileInfoResult ok(String displayName, String email, String birthdate) {
            return new ProfileInfoResult(true, null, null, displayName, email, birthdate);
        }

        static ProfileInfoResult error(String errorCode, String message) {
            return new ProfileInfoResult(false, errorCode, message, null, null, null);
        }
    }

    public record BirthdateUpdateResult(boolean ok, String errorCode, String message, String birthdate) {

        static BirthdateUpdateResult ok(String birthdate) {
            return new BirthdateUpdateResult(true, null, null, birthdate);
        }

        static BirthdateUpdateResult error(String errorCode, String message) {
            return new BirthdateUpdateResult(false, errorCode, message, null);
        }
    }

    private record AvatarRow(long id, String name, String image) {
    }

    private static final String FIND_AVATAR_SQL
            = "SELECT avatar_id, name, image FROM avatar WHERE LOWER(name) = ? LIMIT 1";
    private static final String UPDATE_AVATAR_SQL
            = "UPDATE user_app SET avatar_id = ? WHERE user_id = ?";
    private static final String FIND_PROFILE_SQL
            = "SELECT display_name, email, birthdate FROM user_app WHERE user_id = ? LIMIT 1";
    private static final String UPDATE_BIRTHDATE_SQL
            = "UPDATE user_app SET birthdate = ? WHERE user_id = ?";

    public ProfileInfoResult getProfile(long userId) {
        if (userId <= 0) {
            return ProfileInfoResult.error("UNAUTHENTICATED", "Sign in first.");
        }
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(FIND_PROFILE_SQL)) {
            ps.setLong(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return ProfileInfoResult.error("NOT_FOUND", "User account was not found.");
                }
                Date dob = rs.getDate("birthdate");
                return ProfileInfoResult.ok(
                        rs.getString("display_name"),
                        rs.getString("email"),
                        dob == null ? null : dob.toLocalDate().toString());
            }
        } catch (SQLException ex) {
            return ProfileInfoResult.error("INTERNAL", "Could not load profile. Please try again.");
        }
    }

    public BirthdateUpdateResult updateBirthdate(long userId, LocalDate birthdate) {
        if (userId <= 0) {
            return BirthdateUpdateResult.error("UNAUTHENTICATED", "Sign in first.");
        }
        if (birthdate == null || birthdate.isAfter(LocalDate.now())) {
            return BirthdateUpdateResult.error("VALIDATION", "Enter a valid date of birth.");
        }
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_BIRTHDATE_SQL)) {
            ps.setDate(1, Date.valueOf(birthdate));
            ps.setLong(2, userId);
            if (ps.executeUpdate() == 0) {
                return BirthdateUpdateResult.error("NOT_FOUND", "User account was not found.");
            }
            return BirthdateUpdateResult.ok(birthdate.toString());
        } catch (SQLException ex) {
            return BirthdateUpdateResult.error("INTERNAL", "Could not update date of birth. Please try again.");
        }
    }

    public ProfileResult updateAvatar(long userId, String avatarName) {
        if (userId <= 0) {
            return ProfileResult.error("UNAUTHENTICATED", "Sign in first.");
        }
        String normalized = avatarName == null ? "" : avatarName.trim().toLowerCase(Locale.ROOT);
        if (normalized.isEmpty() || !normalized.matches("[a-z]+")) {
            return ProfileResult.error("VALIDATION", "Choose an avatar.");
        }
        try (Connection conn = Database.getConnection()) {
            AvatarRow avatar = findAvatar(conn, normalized);
            if (avatar == null) {
                return ProfileResult.error("NOT_FOUND", "That avatar does not exist.");
            }
            try (PreparedStatement ps = conn.prepareStatement(UPDATE_AVATAR_SQL)) {
                ps.setLong(1, avatar.id());
                ps.setLong(2, userId);
                if (ps.executeUpdate() == 0) {
                    return ProfileResult.error("NOT_FOUND", "User account was not found.");
                }
            }
            return ProfileResult.ok(avatar.id(), avatar.name(), avatar.image());
        } catch (SQLException ex) {
            return ProfileResult.error("INTERNAL", "Could not update avatar. Please try again.");
        }
    }

    private AvatarRow findAvatar(Connection conn, String avatarName) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(FIND_AVATAR_SQL)) {
            ps.setString(1, avatarName);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new AvatarRow(
                            rs.getLong("avatar_id"),
                            rs.getString("name"),
                            rs.getString("image"));
                }
            }
        }
        return null;
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/wishlist/WishListHandler.java
````java
package com.mycompany.iwishserver.wishlist;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.mycompany.iwishserver.RequestHandler;
import com.mycompany.iwishserver.contribution.CancelResult;

public class WishListHandler implements RequestHandler {

    private final WishListService service = new WishListService();
    private final Gson gson = new Gson();

    @Override
    public boolean supports(String action) {
        switch (action) {
            case WishListActions.WISH_LIST_GET:
            case WishListActions.WISH_LIST_SAVE:
            case WishListActions.WISH_LIST_DELETE:
            case WishListActions.WISH_ITEMS_GET:
            case WishListActions.WISH_ITEM_ADD:
            case WishListActions.WISH_ITEM_REMOVE:
            case WishListActions.WISH_CELEBRATION_GET:
            case WishListActions.FRIEND_WISH_LIST_GET:
            case WishListActions.FRIEND_WISH_ITEMS_GET:
                return true;
            default:
                return false;
        }
    }

    @Override
    public String handle(long userId, String action, String payload) {
        try {
            switch (action) {
                case WishListActions.WISH_LIST_GET:
                    return service.get(userId);
                case WishListActions.WISH_LIST_SAVE:
                    return service.save(userId, payload);
                case WishListActions.WISH_LIST_DELETE:
                    return service.delete(userId);
                case WishListActions.WISH_ITEMS_GET:
                    return service.items(userId);
                case WishListActions.WISH_ITEM_ADD:
                    return service.addItem(userId, parseId(payload));
                case WishListActions.WISH_ITEM_REMOVE:
                    return removeItemJson(userId, payload);
                case WishListActions.WISH_CELEBRATION_GET:
                    return celebrationJson(userId, payload);
                case WishListActions.FRIEND_WISH_LIST_GET:
                    return service.friendList(userId, parseId(payload));
                case WishListActions.FRIEND_WISH_ITEMS_GET:
                    return service.friendItems(userId, parseId(payload));
                default:
                    return "UNKNOWN_ACTION:" + action;
            }
        } catch (NumberFormatException ex) {
            return "INVALID_INPUT";
        } catch (RuntimeException ex) {
            return "ERROR";
        }
    }

    private String removeItemJson(long userId, String payload) {
        long wishItemId;
        try {
            wishItemId = parseId(payload);
        } catch (NumberFormatException ex) {
            return errorJson("VALIDATION", "wishItemId must be a positive number.");
        }
        CancelResult result = service.removeItem(userId, wishItemId);
        if (result.ok()) {
            JsonObject out = new JsonObject();
            out.addProperty("ok", true);
            out.addProperty("refundedCount", result.refundedCount());
            out.addProperty("refundedAmount", result.refundedAmount().toPlainString());
            return gson.toJson(out);
        }
        return errorJson(result.errorCode(), result.message());
    }

    private String celebrationJson(long userId, String payload) {
        long wishItemId;
        try {
            wishItemId = parseId(payload);
        } catch (NumberFormatException ex) {
            return errorJson("VALIDATION", "wishItemId must be a positive number.");
        }
        try {
            return service.celebration(userId, wishItemId);
        } catch (RuntimeException ex) {
            return errorJson("INTERNAL", "Could not load the celebration.");
        }
    }

    private String errorJson(String errorCode, String message) {
        JsonObject out = new JsonObject();
        out.addProperty("ok", false);
        out.addProperty("errorCode", errorCode == null ? "INTERNAL" : errorCode);
        out.addProperty("message", message == null ? "" : message);
        return gson.toJson(out);
    }

    private long parseId(String payload) {
        if (payload == null || payload.isBlank()) {
            throw new NumberFormatException("Missing id");
        }
        return Long.parseLong(payload.trim());
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/TcpServer.java
````java
package com.mycompany.iwishserver;

import com.mycompany.iwishserver.db.Database;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;


public class TcpServer {

    public static final int PORT = 5005;

    private final int port;
    private final Consumer<String> logger;
    private final Consumer<String> onConnect;
    private final Consumer<String> onDisconnect;
    private final ClientHandler.LoginListener onLogin;
    private final Set<Socket> activeClients = Collections.synchronizedSet(new HashSet<>());

    private ServerSocket serverSocket;
    private Thread acceptThread;
    private volatile boolean running;

    public TcpServer() {
        this(PORT, null, null, null, null);
    }

    public TcpServer(int port, Consumer<String> logger) {
        this(port, logger, null, null, null);
    }

    public TcpServer(int port, Consumer<String> logger, Consumer<String> onConnect, Consumer<String> onDisconnect) {
        this(port, logger, onConnect, onDisconnect, null);
    }

    public TcpServer(int port, Consumer<String> logger, Consumer<String> onConnect, Consumer<String> onDisconnect,
             ClientHandler.LoginListener onLogin) {
        this.port = port;
        this.logger = logger;
        this.onConnect = onConnect;
        this.onDisconnect = onDisconnect;
        this.onLogin = onLogin;
    }

    public synchronized void start() throws IOException {
        if (running) {
            return;
        }

        serverSocket = new ServerSocket(port);
        running = true;
        log("Server started on port " + port);

        acceptThread = new Thread(this::acceptConnections, "tcp-server-accept");
        acceptThread.setDaemon(true);
        acceptThread.start();
    }

    private void acceptConnections() {
        while (running) {
            try {
                Socket clientSocket = serverSocket.accept();
                activeClients.add(clientSocket);

                ClientHandler handler = new ClientHandler(clientSocket, this::log, activeClients, onConnect, onDisconnect, onLogin);
                Thread clientThread = new Thread(handler, "client-" + clientSocket.getPort());
                clientThread.setDaemon(true);
                clientThread.start();
            } catch (SocketException e) {
                if (running) {
                    log("Server socket error: " + e.getMessage());
                }
            } catch (IOException e) {
                if (running) {
                    log("Error accepting client connection: " + e.getMessage());
                }
            }
        }
    }


    public synchronized void stop() {
        if (!running) {
            return;
        }

        running = false;

        if (serverSocket != null && !serverSocket.isClosed()) {
            try {
                serverSocket.close();
            } catch (IOException e) {
                log("Error closing server socket: " + e.getMessage());
            }
        }

        synchronized (activeClients) {
            for (Socket client : activeClients) {
                try {
                    client.close();
                } catch (IOException ignored) {
                }
            }
            activeClients.clear();
        }

        log("Server stopped");
    }

    public boolean isRunning() {
        return running;
    }

    private void log(String message) {
        System.out.println(message);
        if (logger != null) {
            logger.accept(message);
        }
    }
}
````

## File: IWishServer/src/main/resources/com/mycompany/iwishserver/db.properties.example
````
# Copy this file to db.properties next to IWishServer.jar (or pass
# -Diwish.db.config=/path/to/db.properties) and update the credentials for your MySQL.
# For development, copy it to IWishServer/src/main/resources/com/mycompany/iwishserver/db.properties.
# You can also skip db.properties and set these environment variables instead:
#   IWISH_DB_URL, IWISH_DB_USER, IWISH_DB_PASSWORD
db.url=jdbc:mysql://localhost:3306/iwish
db.username=iwish
db.password=iwish123

# HikariCP pool settings
db.pool.maximumPoolSize=10
db.pool.minimumIdle=2
db.pool.connectionTimeoutMs=10000
db.pool.idleTimeoutMs=300000
db.pool.maxLifetimeMs=1800000
````

## File: IWishServer/pom.xml
````xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/maven-v4_0_0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>com.mycompany</groupId>
        <artifactId>i-Wish</artifactId>
        <version>1.0-SNAPSHOT</version>
    </parent>
    <artifactId>IWishServer</artifactId>
    <properties>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>
    <dependencies>
        <dependency>
            <groupId>com.google.code.gson</groupId>
            <artifactId>gson</artifactId>
            <version>2.11.0</version>
        </dependency>
        <dependency>
            <groupId>org.openjfx</groupId>
            <artifactId>javafx-controls</artifactId>
            <version>21.0.9</version>
        </dependency>
        <dependency>
            <groupId>org.openjfx</groupId>
            <artifactId>javafx-fxml</artifactId>
            <version>21.0.9</version>
        </dependency>
        <dependency>
            <groupId>com.mycompany</groupId>
            <artifactId>Common</artifactId>
            <version>1.0-SNAPSHOT</version>
        </dependency>
        <!-- JDBC connection pool -->
        <dependency>
            <groupId>com.zaxxer</groupId>
            <artifactId>HikariCP</artifactId>
            <version>6.2.1</version>
        </dependency>
        <!-- MySQL JDBC driver -->
        <dependency>
            <groupId>com.mysql</groupId>
            <artifactId>mysql-connector-j</artifactId>
            <version>9.1.0</version>
        </dependency>
        <!-- Logging backend used by HikariCP -->
        <dependency>
            <groupId>org.slf4j</groupId>
            <artifactId>slf4j-api</artifactId>
            <version>2.0.16</version>
        </dependency>
        <dependency>
            <groupId>org.slf4j</groupId>
            <artifactId>slf4j-simple</artifactId>
            <version>2.0.16</version>
        </dependency>
        <dependency>
    <groupId>com.github.weisj</groupId>
    <artifactId>jsvg</artifactId>
    <version>2.0.0</version>
</dependency>
<dependency>
    <groupId>org.openjfx</groupId>
    <artifactId>javafx-swing</artifactId>
    <version>21.0.9</version>
</dependency>
    </dependencies>
    <build>
        <finalName>IWishServer</finalName>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>3.8.0</version>
                <configuration>
                    <release>17</release>
                </configuration>
            </plugin>
            <plugin>
                <groupId>org.openjfx</groupId>
                <artifactId>javafx-maven-plugin</artifactId>
                <version>0.0.8</version>
                <configuration>
                    <mainClass>com.mycompany.iwishserver.App</mainClass>
                </configuration>
                <executions>
                    <execution>
                        <!-- Default configuration for running -->
                        <!-- Usage: mvn clean javafx:run -->
                        <id>default-cli</id>
                    </execution>
                    <execution>
                        <!-- Configuration for manual attach debugging -->
                        <!-- Usage: mvn clean javafx:run@debug -->
                        <id>debug</id>
                        <configuration>
                            <options>
                                <option>-agentlib:jdwp=transport=dt_socket,server=y,suspend=y,address=localhost:8000</option>
                            </options>
                        </configuration>
                    </execution>
                    <execution>
                        <!-- Configuration for automatic IDE debugging -->
                        <id>ide-debug</id>
                        <configuration>
                            <options>
                                <option>-agentlib:jdwp=transport=dt_socket,server=n,address=${jpda.address}</option>
                            </options>
                        </configuration>
                    </execution>
                    <execution>
                        <!-- Configuration for automatic IDE profiling -->
                        <id>ide-profile</id>
                        <configuration>
                            <options>
                                <option>${profiler.jvmargs.arg1}</option>
                                <option>${profiler.jvmargs.arg2}</option>
                                <option>${profiler.jvmargs.arg3}</option>
                                <option>${profiler.jvmargs.arg4}</option>
                                <option>${profiler.jvmargs.arg5}</option>
                            </options>
                        </configuration>
                    </execution>
                </executions>
            </plugin>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-shade-plugin</artifactId>
                <version>3.6.0</version>
                <executions>
                    <execution>
                        <phase>package</phase>
                        <goals>
                            <goal>shade</goal>
                        </goals>
                        <configuration>
                            <createDependencyReducedPom>false</createDependencyReducedPom>
                            <transformers>
                                <transformer implementation="org.apache.maven.plugins.shade.resource.ManifestResourceTransformer">
                                    <mainClass>com.mycompany.iwishserver.Launcher</mainClass>
                                </transformer>
                                <transformer implementation="org.apache.maven.plugins.shade.resource.ServicesResourceTransformer"/>
                            </transformers>
                            <filters>
                                <filter>
                                    <artifact>*:*</artifact>
                                    <excludes>
                                        <exclude>module-info.class</exclude>
                                        <exclude>META-INF/versions/*/module-info.class</exclude>
                                        <exclude>META-INF/*.SF</exclude>
                                        <exclude>META-INF/*.DSA</exclude>
                                        <exclude>META-INF/*.RSA</exclude>
                                        <exclude>**/db.properties</exclude>
                                    </excludes>
                                </filter>
                            </filters>
                        </configuration>
                    </execution>
                </executions>
            </plugin>
        </plugins>
    </build>
</project>
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/account/AccountController.java
````java
package com.mycompany.iwishclient.account;

import com.mycompany.common.model.Avatar;
import com.mycompany.common.model.User;
import com.mycompany.iwishclient.App;
import com.mycompany.iwishclient.auth.Session;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.StackPane;

public class AccountController {

    private static final String[] AVATAR_NAMES = {
        "gift", "cat", "fox", "panda", "rabbit", "owl", "penguin", "lion"
    };
    private static final String[] AVATAR_LABELS = {
        "Gift", "Cat", "Fox", "Panda", "Rabbit", "Owl", "Penguin", "Lion"
    };
    private static final DateTimeFormatter DISPLAY_DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd / MM / yyyy");
    private static final DateTimeFormatter SLASH_DATE_FORMAT =
            DateTimeFormatter.ofPattern("d/M/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter ISO_DATE_FORMAT =
            DateTimeFormatter.ISO_LOCAL_DATE;

    @FXML
    private StackPane preview;
    @FXML
    private Label name;
    @FXML
    private Label feedbackLabel;
    @FXML
    private FlowPane choices;
    @FXML
    private Button saveButton;
    @FXML
    private Label fullNameValue;
    @FXML
    private Label emailValue;
    @FXML
    private TextField birthdateField;
    @FXML
    private Label birthdateError;
    @FXML
    private Label birthdateFeedbackLabel;
    @FXML
    private Button saveBirthdateButton;

    private final AccountService service = new AccountService();
    private final ToggleGroup avatars = new ToggleGroup();
    private ImageView previewImage;
    private String selectedAvatar;
    private Runnable onAvatarSaved;

    public void setOnAvatarSaved(Runnable onAvatarSaved) {
        this.onAvatarSaved = onAvatarSaved;
    }

    @FXML
    private void initialize() {
        User user = Session.getCurrentUser();
        if (user == null) {
            name.setText("Not signed in");
            saveButton.setDisable(true);
            saveBirthdateButton.setDisable(true);
            birthdateField.setDisable(true);
            return;
        }
        name.setText(user.displayName());
        previewImage = new ImageView();
        previewImage.setFitWidth(150);
        previewImage.setFitHeight(150);
        previewImage.setPreserveRatio(true);
        previewImage.setSmooth(true);
        preview.getChildren().setAll(previewImage);
        selectedAvatar = avatarName(user.avatar());

        avatars.selectedToggleProperty().addListener((obs, old, selected) -> {
            if (selected == null) {
                if (old != null) {
                    old.setSelected(true);
                }
                return;
            }
            selectedAvatar = (String) selected.getUserData();
            showPreview(selectedAvatar);
            hideLabel(feedbackLabel);
        });

        for (int i = 0; i < AVATAR_NAMES.length; i++) {
            String avatar = AVATAR_NAMES[i];
            ToggleButton button = new ToggleButton();
            button.setToggleGroup(avatars);
            button.setUserData(avatar);
            button.getStyleClass().add("avatar-choice-large");
            button.setAccessibleText("Use " + AVATAR_LABELS[i] + " avatar");
            ImageView icon = new ImageView(avatarImage(avatar));
            icon.setFitWidth(52);
            icon.setFitHeight(52);
            icon.setPreserveRatio(true);
            icon.setSmooth(true);
            icon.setMouseTransparent(true);
            button.setGraphic(icon);
            choices.getChildren().add(button);
            if (avatar.equals(selectedAvatar)) {
                avatars.selectToggle(button);
            }
        }
        if (avatars.getSelectedToggle() == null) {
            for (var node : choices.getChildren()) {
                if ("fox".equals(node.getUserData()) && node instanceof ToggleButton button) {
                    avatars.selectToggle(button);
                    selectedAvatar = "fox";
                    break;
                }
            }
        }
        showPreview(selectedAvatar);

        birthdateField.textProperty().addListener((obs, oldVal, newVal) -> {
            clearBirthdateError();
            hideLabel(birthdateFeedbackLabel);
        });
        loadProfileInfo(user);
    }

    @FXML
    private void save() {
        if (selectedAvatar == null) {
            return;
        }
        saveButton.setDisable(true);
        AccountService.AvatarUpdateResult result = service.updateAvatar(selectedAvatar);
        saveButton.setDisable(false);
        if (!result.ok()) {
            showFeedback(feedbackLabel, result.message(), true);
            return;
        }
        showFeedback(feedbackLabel, result.message(), false);
        if (onAvatarSaved != null) {
            onAvatarSaved.run();
        }
    }

    @FXML
    private void saveBirthdate() {
        hideLabel(birthdateFeedbackLabel);
        String raw = birthdateField.getText() == null ? "" : birthdateField.getText().trim();
        if (raw.isEmpty()) {
            showBirthdateError("Date of birth is required.");
            return;
        }
        LocalDate parsed = parseBirthdate(raw);
        if (parsed == null) {
            showBirthdateError("Use DD / MM / YYYY (e.g. 14 / 03 / 2003).");
            return;
        }
        clearBirthdateError();

        saveBirthdateButton.setDisable(true);
        AccountService.BirthdateUpdateResult result = service.updateBirthdate(parsed);
        saveBirthdateButton.setDisable(false);
        if (!result.ok()) {
            showFeedback(birthdateFeedbackLabel, result.message(), true);
            return;
        }
        if (result.birthdate() != null) {
            birthdateField.setText(result.birthdate().format(DISPLAY_DATE_FORMAT));
        }
        showFeedback(birthdateFeedbackLabel, result.message(), false);
    }

    private void loadProfileInfo(User user) {
        fullNameValue.setText(user.displayName());
        emailValue.setText("-");
        AccountService.ProfileInfoResult result = service.getProfile();
        if (!result.ok()) {
            showFeedback(birthdateFeedbackLabel, result.message(), true);
            return;
        }
        if (result.displayName() != null && !result.displayName().isBlank()) {
            fullNameValue.setText(result.displayName());
        }
        if (result.email() != null && !result.email().isBlank()) {
            emailValue.setText(result.email());
        }
        if (result.birthdate() != null) {
            birthdateField.setText(result.birthdate().format(DISPLAY_DATE_FORMAT));
        }
    }

    private static LocalDate parseBirthdate(String input) {
        String normalized = input.replaceAll("\\s+", "");
        LocalDate parsed;
        try {
            parsed = LocalDate.parse(normalized, SLASH_DATE_FORMAT);
        } catch (DateTimeParseException ignored) {
            try {
                parsed = LocalDate.parse(normalized, ISO_DATE_FORMAT);
            } catch (DateTimeParseException ignoredToo) {
                return null;
            }
        }
        return parsed.isAfter(LocalDate.now()) ? null : parsed;
    }

    private void showBirthdateError(String message) {
        if (!birthdateField.getStyleClass().contains("field-error")) {
            birthdateField.getStyleClass().add("field-error");
        }
        birthdateError.setText(message);
        birthdateError.setVisible(true);
        birthdateError.setManaged(true);
    }

    private void clearBirthdateError() {
        birthdateField.getStyleClass().remove("field-error");
        birthdateError.setVisible(false);
        birthdateError.setManaged(false);
    }

    private void showPreview(String avatar) {
        if (previewImage != null) {
            previewImage.setImage(avatarImage(avatar));
        }
    }

    private Image avatarImage(String avatar) {
        URL url = App.class.getResource("images/avatars/avatar-" + avatar + ".png");
        return url == null ? null : new Image(url.toExternalForm(), true);
    }

    private static String avatarName(Avatar avatar) {
        String current = avatar == null || avatar.name() == null
                ? "" : avatar.name().trim().toLowerCase(Locale.ROOT);
        for (String known : AVATAR_NAMES) {
            if (known.equals(current)) {
                return known;
            }
        }
        return "fox";
    }

    private void showFeedback(Label label, String message, boolean error) {
        label.setText(message == null ? "" : message);
        label.setStyle(error ? "-fx-text-fill: #d32f2f;" : "-fx-text-fill: #2e7d32;");
        label.setVisible(true);
        label.setManaged(true);
    }

    private void hideLabel(Label label) {
        label.setVisible(false);
        label.setManaged(false);
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/feature/catalog/WishCards.java
````java
package com.mycompany.iwishclient.feature.catalog;

import com.mycompany.common.model.CatalogItemDto;
import javafx.geometry.Rectangle2D;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

import com.mycompany.iwishclient.App;
import javafx.scene.Node;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public final class WishCards {

    private static final double CARD_WIDTH = 252;
    private static final double PICTURE_HEIGHT = 130;

    public static VBox card(CatalogItemDto item, Node action) {
        return card(item, action, null);
    }

    public static VBox card(CatalogItemDto item, Node action, Image picture) {
        Image resolved = picture;
        if (resolved == null) {
            resolved = bundledPicture(item);
        }
        boolean hasPicture = resolved != null && !resolved.isError();
        if (!hasPicture) {
            resolved = new Image(App.class.getResource("images/bow.png").toExternalForm());
        }
        ImageView pictureView = new ImageView(resolved);
        if (hasPicture) {
            fill(pictureView, resolved);
        } else {
            pictureView.setFitWidth(120);
            pictureView.setFitHeight(70);
            pictureView.setPreserveRatio(true);
        }

        StackPane tile = new StackPane(pictureView);
        tile.setMinHeight(PICTURE_HEIGHT);
        tile.setPrefHeight(PICTURE_HEIGHT);
        tile.setMaxHeight(PICTURE_HEIGHT);
        String category = item.category() == null ? "" : item.category();
        String[] colors = {"surface-wrap-sun", "surface-wrap-sky", "surface-wrap-pink"};
        tile.getStyleClass().addAll(colors[Math.floorMod(category.hashCode(), 3)], "gift-picture");

        Label name = new Label(item.name());
        name.getStyleClass().add("heading-small");
        Label price = new Label(item.price().stripTrailingZeros().toPlainString() + " EGP");
        price.getStyleClass().add("muted");
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);    
        VBox text = new VBox(6, name, price, spacer, action);
        text.setStyle("-fx-padding: 14;");
        VBox.setVgrow(text, Priority.ALWAYS);     
        VBox card = new VBox(tile, text);
        card.setPrefWidth(CARD_WIDTH);
        card.setMaxWidth(CARD_WIDTH);
        card.getStyleClass().add("card");
        card.setStyle("-fx-padding: 0;");
        return card;
    }

    /**
     * Loads the picture bundled with the app for catalog items that have an
     * {@code image} path (for example {@code gifts/headphones.png}). Returns
     * {@code null} when the item has no usable bundled picture.
     */
    public static Image bundledPicture(CatalogItemDto item) {
        if (item == null || item.image() == null || item.image().isBlank()) {
            return null;
        }
        var url = App.class.getResource("images/" + item.image());
        if (url == null) {
            return null;
        }
        Image image = new Image(url.toExternalForm());
        return image.isError() || image.getWidth() <= 0 || image.getHeight() <= 0 ? null : image;
    }

    /**
     * Covers the whole picture area, cropping the edges instead of stretching.
     */
    private static void fill(ImageView view, Image image) {
        fill(view, image, CARD_WIDTH - 2, PICTURE_HEIGHT, 30);
    }

    /**
     * Covers a picture area of the given size with the image, cropping the
     * edges instead of stretching it. {@code arc} is the rounded-corner size
     * (twice the radius).
     */
    public static void fill(ImageView view, Image image, double width, double height, double arc) {
        if (image == null || image.getWidth() <= 0 || image.getHeight() <= 0) {
            return;
        }
        double scale = Math.max(width / image.getWidth(), height / image.getHeight());
        double cropWidth = width / scale;
        double cropHeight = height / scale;
        view.setViewport(new Rectangle2D((image.getWidth() - cropWidth) / 2,
                (image.getHeight() - cropHeight) / 2, cropWidth, cropHeight));
        view.setFitWidth(width);
        view.setFitHeight(height);
        view.setPreserveRatio(false);

        Rectangle clip = new Rectangle(width, height + arc);
        clip.setArcWidth(arc);
        clip.setArcHeight(arc);
        view.setClip(clip);
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/feature/wishlist/WishListService.java
````java
package com.mycompany.iwishclient.feature.wishlist;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author MARINA
 */
public class WishListService {

    public record WishList(long wishListId, String title) {

    }

    public record WishItem(long wishItemId, long itemId, String name, String category,
            BigDecimal targetPrice, BigDecimal raised, BigDecimal remaining, BigDecimal mine,
            List<String> givers) {

    }

    public record FriendWishList(long friendUserId, String displayName, String title) {

    }

    public record RemoveResult(boolean ok, String errorCode, String message,
            int refundedCount, BigDecimal refundedAmount) {

        public static RemoveResult success(int refundedCount, BigDecimal refundedAmount) {
            return new RemoveResult(true, null, null, refundedCount,
                    refundedAmount == null ? BigDecimal.ZERO : refundedAmount);
        }

        public static RemoveResult failure(String errorCode, String message) {
            return new RemoveResult(false, errorCode, message, 0, BigDecimal.ZERO);
        }
    }

    private String request(String line) {
        ServerConnection connection = Session.getServerConnection();
        if (connection == null || !connection.isConnected()) {
            return "OFFLINE";
        }
        try {
            synchronized (connection) {
                connection.sendLine(line);
                String response = connection.readLine();
                return response == null ? "OFFLINE" : response.trim();
            }
        } catch (IOException ex) {
            return "OFFLINE";
        }
    }

    private long userId() {
        return Session.getCurrentUser() == null ? 0L : Session.getCurrentUser().id();
    }

    // ===== My wish list =====
    public WishList getList() {
        String response = request("WISH_LIST_GET|" + userId());
        if (!response.startsWith("OK|")) {
            return null;
        }
        String[] parts = response.split("\\|", -1);
        return parts.length >= 3 ? new WishList(Long.parseLong(parts[1]), parts[2]) : null;
    }

    public String saveList(String title) {
        if (title == null || title.isBlank()) {
            return "INVALID_INPUT";
        }
        String safe = title.replace("|", " ").replace(";", " ").trim();
        return request("WISH_LIST_SAVE|" + userId() + "|" + safe);
    }

    public String deleteList() {
        return request("WISH_LIST_DELETE|" + userId());
    }

    public List<WishItem> getItems() {
        return parseItems(request("WISH_ITEMS_GET|" + userId()));
    }

    public String addItem(long itemId) {
        return request("WISH_ITEM_ADD|" + userId() + "|" + itemId);
    }

    public RemoveResult removeItem(long wishItemId) {
        String response = request("WISH_ITEM_REMOVE|" + userId() + "|" + wishItemId);
        if ("OFFLINE".equals(response)) {
            return RemoveResult.failure("INTERNAL", "Cannot reach the server. Please try again.");
        }
        try {
            JsonElement parsed = JsonParser.parseString(response);
            if (!parsed.isJsonObject()) {
                return RemoveResult.failure("INTERNAL", "Invalid server response.");
            }
            JsonObject data = parsed.getAsJsonObject();
            boolean ok = data.has("ok") && !data.get("ok").isJsonNull() && data.get("ok").getAsBoolean();
            if (!ok) {
                String code = data.has("errorCode") && !data.get("errorCode").isJsonNull()
                        ? data.get("errorCode").getAsString() : "INTERNAL";
                String message = data.has("message") && !data.get("message").isJsonNull()
                        ? data.get("message").getAsString() : "";
                return RemoveResult.failure(code, message);
            }
            int count = data.has("refundedCount") && !data.get("refundedCount").isJsonNull()
                    ? data.get("refundedCount").getAsInt() : 0;
            BigDecimal amount = data.has("refundedAmount") && !data.get("refundedAmount").isJsonNull()
                    ? new BigDecimal(data.get("refundedAmount").getAsString()) : BigDecimal.ZERO;
            return RemoveResult.success(count, amount);
        } catch (RuntimeException ex) {
            return RemoveResult.failure("INTERNAL", "Invalid server response.");
        }
    }

    // ===== Friend's wish list =====
    public FriendWishList getFriendList(long friendUserId) {
        String response = request("FRIEND_WISH_LIST_GET|" + userId() + "|" + friendUserId);
        if (!response.startsWith("OK|")) {
            return null;
        }
        String[] parts = response.split("\\|", -1);
        return parts.length >= 4
                ? new FriendWishList(Long.parseLong(parts[1]), parts[2], parts[3])
                : null;
    }

    public List<WishItem> getFriendItems(long friendUserId) {
        return parseItems(request("FRIEND_WISH_ITEMS_GET|" + userId() + "|" + friendUserId));
    }

    // ===== Parsing =====
    private List<WishItem> parseItems(String response) {
        List<WishItem> items = new ArrayList<>();
        if (!response.startsWith("OK|")) {
            return items;
        }
        for (String row : response.substring(3).split(";", -1)) {
            String[] f = row.split("\\|", -1);
            if (f.length < 5) {
                continue;
            }
            BigDecimal raised = f.length > 5 ? new BigDecimal(f[5]) : BigDecimal.ZERO;
            BigDecimal remaining = f.length > 6 ? new BigDecimal(f[6]) : BigDecimal.ZERO;
            BigDecimal mine = f.length > 7 ? new BigDecimal(f[7]) : BigDecimal.ZERO;
            List<String> givers = f.length > 8 && !f[8].isBlank()
                    ? List.of(f[8].split("\t")) : List.of();
            items.add(new WishItem(Long.parseLong(f[0]), Long.parseLong(f[1]), f[2],
                    f[3], new BigDecimal(f[4]), raised, remaining, mine, givers));

        }
        return items;
    }

}
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/features/celebration/celebration-video.fxml
````
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.image.Image?>
<?import javafx.scene.image.ImageView?>
<?import javafx.scene.layout.AnchorPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.StackPane?>
<?import javafx.scene.layout.VBox?>

<StackPane fx:id="rootPane" maxHeight="Infinity" maxWidth="Infinity" styleClass="celebration-screen" xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.mycompany.iwishclient.celebration.CelebrationVideoController">
    <children>
        <AnchorPane fx:id="confettiLayer" mouseTransparent="true" />
        <VBox alignment="CENTER" spacing="24.0">
            <children>
                <Label fx:id="celebrationTitle" alignment="CENTER" styleClass="celebration-title" text="Your gift is on its way!" textAlignment="CENTER" wrapText="true" />
                <Label fx:id="celebrationSubtitle" alignment="CENTER" styleClass="celebration-subtitle" text="Your friends got it for you." textAlignment="CENTER" wrapText="true" />
                <StackPane maxHeight="-Infinity" maxWidth="-Infinity" styleClass="celebration-frame">
                    <children>
                        <AnchorPane fx:id="videoContainer" styleClass="celebration-video">
                            <children>
                                <AnchorPane fx:id="poster" prefHeight="360.0" prefWidth="640.0" />
                                <Button fx:id="playButton" mnemonicParsing="false" onAction="#playVideo" styleClass="celebration-play-button" AnchorPane.leftAnchor="282.0" AnchorPane.topAnchor="206.0">
                                    <graphic>
                                        <ImageView fitHeight="34.0" fitWidth="34.0" mouseTransparent="true" preserveRatio="true">
                                            <image>
                                                <Image url="@../../../images/icon-play.png" />
                                            </image>
                                        </ImageView>
                                    </graphic>
                                </Button>
                                <Label fx:id="videoTime" styleClass="celebration-video-time" text="0:00" AnchorPane.bottomAnchor="12.0" AnchorPane.rightAnchor="17.0" />
                            </children>
                        </AnchorPane>
                    </children>
                </StackPane>
                <Button mnemonicParsing="false" onAction="#backToWishList" styleClass="button-primary" text="Back to my wish list" />
            </children>
        </VBox>
    </children>
</StackPane>
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/layout/main.fxml
````
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.image.Image?>
<?import javafx.scene.image.ImageView?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.StackPane?>
<?import javafx.scene.layout.VBox?>

<StackPane xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.mycompany.iwishclient.layout.MainController">
    <BorderPane fx:id="shell" styleClass="app-shell">
    <left>
        <fx:include fx:id="sidebar" source="sidebar.fxml" />
    </left>
    <center>
        <VBox styleClass="content-column">
            <HBox alignment="CENTER_LEFT" styleClass="top-bar">
                <Label fx:id="pageTitle" maxWidth="Infinity" styleClass="heading" text="My wish list" HBox.hgrow="ALWAYS" />
                <StackPane maxHeight="-Infinity" maxWidth="-Infinity">
                    <Button mnemonicParsing="false" onAction="#openNotifications" styleClass="bell-button">
                        <graphic>
                            <ImageView fitHeight="20.0" fitWidth="20.0" mouseTransparent="true" preserveRatio="true">
                                <image>
                                    <Image url="@../../images/icon-bell.png" />
                                </image>
                            </ImageView>
                        </graphic>
                    </Button>
                    <Label fx:id="bellBadge" managed="false" styleClass="badge, bell-badge" text="" visible="false" StackPane.alignment="TOP_RIGHT" />                
                </StackPane>
            </HBox>
            <StackPane fx:id="contentHost" VBox.vgrow="ALWAYS" />
        </VBox>
    </center>
</BorderPane>
    <fx:include fx:id="connectionBanner" source="connection-banner.fxml" />
</StackPane>
````

## File: IWishClient/pom.xml
````xml
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/maven-v4_0_0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>com.mycompany</groupId>
        <artifactId>i-Wish</artifactId>
        <version>1.0-SNAPSHOT</version>
    </parent>
    <artifactId>IWishClient</artifactId>
    <properties>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>
    <dependencies>
        <dependency>
            <groupId>org.openjfx</groupId>
            <artifactId>javafx-controls</artifactId>
            <version>21.0.9</version>
        </dependency>
        <dependency>
            <groupId>org.openjfx</groupId>
            <artifactId>javafx-fxml</artifactId>
            <version>21.0.9</version>
        </dependency>
        <dependency>
            <groupId>org.openjfx</groupId>
            <artifactId>javafx-media</artifactId>
            <version>21.0.9</version>
        </dependency>
        <dependency>
            <groupId>com.mycompany</groupId>
            <artifactId>Common</artifactId>
            <version>1.0-SNAPSHOT</version>
        </dependency>
        <dependency>
            <groupId>com.google.code.gson</groupId>
            <artifactId>gson</artifactId>
            <version>2.11.0</version>
        </dependency>
    </dependencies>
    <build>
        <finalName>IWishClient</finalName>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>3.8.0</version>
                <configuration>
                    <release>17</release>
                </configuration>
            </plugin>
            <plugin>
                <groupId>org.openjfx</groupId>
                <artifactId>javafx-maven-plugin</artifactId>
                <version>0.0.8</version>
                <configuration>
                    <mainClass>com.mycompany.iwishclient.App</mainClass>
                </configuration>
                <executions>
                    <execution>
                        <!-- Default configuration for running -->
                        <!-- Usage: mvn clean javafx:run -->
                        <id>default-cli</id>
                    </execution>
                    <execution>
                        <!-- Configuration for manual attach debugging -->
                        <!-- Usage: mvn clean javafx:run@debug -->
                        <id>debug</id>
                        <configuration>
                            <options>
                                <option>-agentlib:jdwp=transport=dt_socket,server=y,suspend=y,address=localhost:8000</option>
                            </options>
                        </configuration>
                    </execution>
                    <execution>
                        <!-- Configuration for automatic IDE debugging -->
                        <id>ide-debug</id>
                        <configuration>
                            <options>
                                <option>-agentlib:jdwp=transport=dt_socket,server=n,address=${jpda.address}</option>
                            </options>
                        </configuration>
                    </execution>
                    <execution>
                        <!-- Configuration for automatic IDE profiling -->
                        <id>ide-profile</id>
                        <configuration>
                            <options>
                                <option>${profiler.jvmargs.arg1}</option>
                                <option>${profiler.jvmargs.arg2}</option>
                                <option>${profiler.jvmargs.arg3}</option>
                                <option>${profiler.jvmargs.arg4}</option>
                                <option>${profiler.jvmargs.arg5}</option>
                            </options>
                        </configuration>
                    </execution>
                </executions>
            </plugin>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-shade-plugin</artifactId>
                <version>3.6.0</version>
                <executions>
                    <execution>
                        <phase>package</phase>
                        <goals>
                            <goal>shade</goal>
                        </goals>
                        <configuration>
                            <createDependencyReducedPom>false</createDependencyReducedPom>
                            <transformers>
                                <transformer implementation="org.apache.maven.plugins.shade.resource.ManifestResourceTransformer">
                                    <mainClass>com.mycompany.iwishclient.Launcher</mainClass>
                                </transformer>
                                <transformer implementation="org.apache.maven.plugins.shade.resource.ServicesResourceTransformer"/>
                            </transformers>
                            <filters>
                                <filter>
                                    <artifact>*:*</artifact>
                                    <excludes>
                                        <exclude>module-info.class</exclude>
                                        <exclude>META-INF/versions/*/module-info.class</exclude>
                                        <exclude>META-INF/*.SF</exclude>
                                        <exclude>META-INF/*.DSA</exclude>
                                        <exclude>META-INF/*.RSA</exclude>
                                    </excludes>
                                </filter>
                            </filters>
                        </configuration>
                    </execution>
                </executions>
            </plugin>
        </plugins>
    </build>
</project>
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/friend/FriendService.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.friend;

import com.mycompany.common.model.NotificationType;
import com.mycompany.iwishserver.Notifier;
import com.mycompany.iwishserver.db.Database;
import com.mycompany.iwishserver.notification.NotificationService;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author ranamustafa
 */
public class FriendService {

    private final NotificationService notifications = new NotificationService();

    public String listFriends(long userId) {

        String sql = "SELECT u.user_id, u.display_name, u.avatar_id FROM friendship f "
                + "JOIN user_app u ON u.user_id = IF(f.user_low_id = ?, f.user_high_id, f.user_low_id) "
                + "WHERE f.status = 'ACCEPTED' AND (f.user_low_id = ? OR f.user_high_id = ?) "
                + "ORDER BY u.display_name";
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, userId);
            preparedStatement.setLong(2, userId);
            preparedStatement.setLong(3, userId);
            StringBuilder result = new StringBuilder();
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    if (result.length() > 0) {
                        result.append(",");
                    }
                    result.append(rs.getLong("user_id")).append(":")
                            .append(rs.getString("display_name")).append(":")
                            .append(rs.getLong("avatar_id")).append(":")
                            .append(Notifier.isOnline(rs.getLong("user_id")) ? 1 : 0);
                }
            }
            return result.toString();
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    public String listRequests(long userId) {
        String sql = "SELECT u.user_id, u.display_name, u.avatar_id FROM friendship f "
                + "JOIN user_app u ON u.user_id = f.requester_id "
                + "WHERE f.status = 'PENDING' AND (f.user_low_id = ? OR f.user_high_id = ?) "
                + "AND f.requester_id <> ?";

        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, userId);
            preparedStatement.setLong(2, userId);
            preparedStatement.setLong(3, userId);
            StringBuilder result = new StringBuilder();
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    if (result.length() > 0) {
                        result.append(",");
                    }
                    result.append(rs.getLong("user_id")).append(":")
                            .append(rs.getString("display_name")).append(":")
                            .append(rs.getLong("avatar_id"));
                }
            }
            return result.toString();
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " _ " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    public String sendRequest(long fromId, long toId) {

        if (fromId == toId) {
            return "INVALID_INPUT";
        }
        String sql = "INSERT INTO friendship (user_low_id, user_high_id, requester_id) VALUES (?, ?, ?)";
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, Math.min(fromId, toId));
            preparedStatement.setLong(2, Math.max(fromId, toId));
            preparedStatement.setLong(3, fromId);
            preparedStatement.executeUpdate();
            notifications.create(toId, NotificationType.FRIEND_REQUEST, fromId, nameOf(fromId) + " sent you a friend request");
            return "OK";
        } catch (SQLException ex) {
            if (ex.getErrorCode() == 1062) {
                return "ALREADY_EXISTS";
            }
            if (ex.getErrorCode() == 1452) {
                return "USER_NOT_FOUND";
            }
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }

    }

    public String respondToRequest(long requesterId, long userId, boolean accept) {
        String where = "WHERE user_low_id = ? AND user_high_id = ? AND requester_id = ? AND status = 'PENDING'";
        String sql;
        if (accept) {
            sql = "UPDATE friendship SET status = 'ACCEPTED', accepted_at = CURRENT_TIMESTAMP(3) " + where;
        } else {
            sql = "DELETE FROM friendship " + where;
        }
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, Math.min(requesterId, userId));
            preparedStatement.setLong(2, Math.max(requesterId, userId));
            preparedStatement.setLong(3, requesterId);
            if (preparedStatement.executeUpdate() != 1) {
                return "NOT_FOUND";
            }
            if (accept) {
                notifications.create(requesterId, NotificationType.FRIEND_ACCEPTED, userId, nameOf(userId) + " accepted your friend request");

            }
            return "OK";

        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }

    }

    public String removeFriend(long userId, long friendId) {
        String sql = "DELETE FROM friendship WHERE user_low_id = ? AND user_high_id = ? AND status = 'ACCEPTED'";
        try (Connection connection = Database.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setLong(1, Math.min(userId, friendId));
                preparedStatement.setLong(2, Math.max(userId, friendId));
                if (preparedStatement.executeUpdate() != 1) {
                    connection.rollback();
                    return "NOT_FOUND";
                }
                refund(connection, userId, friendId);
                connection.commit();
                return "OK";
            } catch (SQLException ex) {
                connection.rollback();
                throw ex;
            }
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    private void refund(Connection connection, long userId, long friendId) throws SQLException {
        String sql = "SELECT co.contribution_id, co.contributor_id, co.amount, co.wish_item_id, "
                + "wl.owner_id, ci.name AS item_name "
                + "FROM contribution co "
                + "JOIN wish_item wi ON wi.wish_item_id = co.wish_item_id "
                + "JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                + "JOIN catalog_item ci ON ci.item_id = wi.item_id "
                + "WHERE wi.status = 'ACTIVE' AND co.status = 'ACTIVE' "
                + "AND ((wl.owner_id = ? AND co.contributor_id = ?) "
                + "OR (wl.owner_id = ? AND co.contributor_id = ?)) FOR UPDATE";
        try (PreparedStatement find = connection.prepareStatement(sql); PreparedStatement update = connection.prepareStatement(
                "UPDATE contribution SET status = 'REFUNDED' WHERE contribution_id = ?")) {
            find.setLong(1, userId);
            find.setLong(2, friendId);
            find.setLong(3, friendId);
            find.setLong(4, userId);
            try (ResultSet rs = find.executeQuery()) {
                while (rs.next()) {
                    update.setLong(1, rs.getLong("contribution_id"));
                    update.executeUpdate();
                    String body = "Your contribution of " + rs.getBigDecimal("amount").toPlainString()
                            + " for \"" + rs.getString("item_name") + "\" has been refunded because you and "
                            + nameOf(rs.getLong("owner_id")) + " are no longer friends.";
                    notifications.create(connection, rs.getLong("contributor_id"),
                            NotificationType.CONTRIBUTION_REFUNDED, userId, rs.getLong("wish_item_id"), body);
                }
            }
        }
    }

    public String searchUsers(long userId, String text) {
        String sql = "SELECT u.user_id, u.display_name, u.avatar_id, "
                + "CASE WHEN f.status IS NULL THEN 'NONE' "
                + "WHEN f.status = 'ACCEPTED' THEN 'FRIEND' "
                + "WHEN f.requester_id = ? THEN 'SENT' "
                + "ELSE 'RECEIVED' END AS relation "
                + "FROM user_app u LEFT JOIN friendship f "
                + "ON f.user_low_id = LEAST(u.user_id, ?) AND f.user_high_id = GREATEST(u.user_id, ?) "
                + "WHERE u.user_id <> ? AND u.is_active = TRUE "
                + "AND (u.display_name LIKE ? OR u.email LIKE ?) "
                + "ORDER BY u.display_name";
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            for (int i = 1; i <= 4; i++) {
                preparedStatement.setLong(i, userId);
            }
            String pattern = "%" + text.trim() + "%";
            preparedStatement.setString(5, pattern);
            preparedStatement.setString(6, pattern);
            StringBuilder result = new StringBuilder();
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    if (result.length() > 0) {
                        result.append(",");
                    }
                    result.append(rs.getLong("user_id")).append(":")
                            .append(rs.getString("display_name")).append(":")
                            .append(rs.getLong("avatar_id")).append(":")
                            .append(rs.getString("relation"));
                }
            }
            return result.toString();
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    private String nameOf(long userId) {
        String sql = "SELECT display_name FROM user_app WHERE user_id = ? ";
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, userId);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                return rs.next() ? rs.getString(1) : "Someone";

            }
        } catch (SQLException ex) {
            return "Someone";
        }

    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/notification/NotificationService.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver.notification;

import com.mycompany.common.model.NotificationType;
import com.mycompany.iwishserver.db.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.google.gson.JsonArray;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.mycompany.iwishserver.Notifier;
import java.sql.Statement;
import java.sql.Types;

/**
 *
 * @author ranamustafa
 */
public class NotificationService {

    public String listNotifications(long userId) {
        String sql = "SELECT n.notification_id, n.type, n.body, n.is_read, n.created_at, "
                + "n.actor_id, n.wish_item_id, u.avatar_id, ci.name AS item_name, "
                + "(n.type = 'GIFT_RECEIVED' AND wi.status = 'COMPLETED' "
                + "AND wl.owner_id = n.recipient_id) AS can_celebrate, "
                + "(n.type = 'FRIEND_REQUEST' AND f.status = 'PENDING' "
                + "AND n.notification_id = (SELECT MAX(n2.notification_id) FROM notification n2 "
                + "WHERE n2.recipient_id = n.recipient_id AND n2.actor_id = n.actor_id "
                + "AND n2.type = 'FRIEND_REQUEST')) AS can_respond "
                + "FROM notification n "
                + "LEFT JOIN user_app u ON u.user_id = n.actor_id "
                + "LEFT JOIN wish_item wi ON wi.wish_item_id = n.wish_item_id "
                + "LEFT JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                + "LEFT JOIN catalog_item ci ON ci.item_id = wi.item_id "
                + "LEFT JOIN friendship f ON f.user_low_id = LEAST(n.actor_id, n.recipient_id) "
                + "AND f.user_high_id = GREATEST(n.actor_id, n.recipient_id) "
                + "AND f.requester_id = n.actor_id "
                + "WHERE n.recipient_id = ? ORDER BY n.notification_id DESC LIMIT 50";
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, userId);
            JsonArray result = new JsonArray();
            try (ResultSet rs = preparedStatement.executeQuery()) {
                while (rs.next()) {
                    JsonObject item = new JsonObject();
                    item.addProperty("notificationId", rs.getLong("notification_id"));
                    item.addProperty("type", rs.getString("type"));
                    item.addProperty("body", rs.getString("body"));
                    item.addProperty("isRead", rs.getBoolean("is_read"));
                    item.addProperty("createdAt", rs.getString("created_at"));
                    item.addProperty("actorId", rs.getLong("actor_id"));
                    item.addProperty("avatarId", rs.getLong("avatar_id"));
                    long wishItemId = rs.getLong("wish_item_id");
                    if (rs.wasNull()) {
                        item.add("wishItemId", JsonNull.INSTANCE);
                    } else {
                        item.addProperty("wishItemId", wishItemId);
                    }
                    String itemName = rs.getString("item_name");
                    if (itemName == null) {
                        item.add("itemName", JsonNull.INSTANCE);
                    } else {
                        item.addProperty("itemName", itemName);
                    }
                    item.addProperty("canCelebrate", rs.getBoolean("can_celebrate"));
                    item.addProperty("canRespond", rs.getBoolean("can_respond"));
                    result.add(item);
                }
            }
            return result.toString();
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    public String markRead(long userId, long notificationId) {
        String sql = "UPDATE notification SET is_read = TRUE WHERE notification_id = ? AND recipient_id = ?";
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, notificationId);
            preparedStatement.setLong(2, userId);
            return preparedStatement.executeUpdate() == 1 ? "OK" : "NOT_FOUND";

        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    public int countUnreadNotifications(long userId) {
        String sql = "SELECT COUNT(*) FROM notification WHERE recipient_id = ? AND is_read = FALSE";
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, userId);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return -1;
        }
    }

    public long create(Connection conn, long recipientId, NotificationType type,
            Long actorId, Long wishItemId, String body) throws SQLException {
        String sql = "INSERT INTO notification (recipient_id, type, actor_id, wish_item_id, body) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setLong(1, recipientId);
            preparedStatement.setString(2, type.name());

            if (actorId == null) {
                preparedStatement.setNull(3, Types.BIGINT);
            } else {
                preparedStatement.setLong(3, actorId);
            }

            if (wishItemId == null) {
                preparedStatement.setNull(4, Types.BIGINT);
            } else {
                preparedStatement.setLong(4, wishItemId);
            }

            preparedStatement.setString(5, body);
            preparedStatement.executeUpdate();
            try (ResultSet rs = preparedStatement.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
                throw new SQLException("No generated key returned for notification.");
            }
        }
    }

    public String delete(long userId, long notificationId) {
        String sql = "DELETE FROM notification WHERE notification_id = ? AND recipient_id = ?";
        try (Connection connection = Database.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, notificationId);
            preparedStatement.setLong(2, userId);
            return preparedStatement.executeUpdate() == 1 ? "OK" : "NOT_FOUND";
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
            return "DB_ERROR";
        }
    }

    public void create(long userId, NotificationType type, long actorId, String body) {
        try (Connection connection = Database.getConnection()) {
            create(connection, userId, type, actorId, null, body);
        } catch (SQLException ex) {
            System.out.println(ex.getErrorCode() + " - " + ex.getMessage());
        }
        Notifier.push(userId, "NOTIFICATIONS_CHANGED");
    }

}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/Notifier.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishserver;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author ranamustafa
 */
public final class Notifier {

    private static final Map<Long, Set<BufferedWriter>> CLIENTS = new ConcurrentHashMap<>();

    static {

        Executors.newSingleThreadScheduledExecutor(task -> {
            Thread thread = new Thread(task, "iwish-ping");
            thread.setDaemon(true);
            return thread;
        }).scheduleAtFixedRate(() -> broadcast("PING"), 5, 5, TimeUnit.SECONDS);
    }

    public static void subscribe(long userId, BufferedWriter out) {
        CLIENTS.computeIfAbsent(userId, id -> ConcurrentHashMap.newKeySet()).add(out);
    }

    public static void unsubscribe(BufferedWriter out) {
        CLIENTS.values().forEach(set -> set.remove(out));
    }

    public static void push(long userId, String message) {
        for (BufferedWriter out : CLIENTS.getOrDefault(userId, Set.of())) {
            synchronized (out) {
                try {
                    out.write(message);
                    out.newLine();
                    out.flush();
                } catch (IOException e) {
                    unsubscribe(out);
                }
            }
        }
    }

    public static void broadcast(String message) {
        CLIENTS.keySet().forEach(userId -> push(userId, message));
    }

    public static boolean isOnline(long userId) {
        return !CLIENTS.getOrDefault(userId, Set.of()).isEmpty();
    }
}
````

## File: .gitignore
````
# Maven build files (all modules)
target/

# NetBeans
nbproject/private/

# Compiled Java files
*.class

# macOS
.DS_Store
# Local database credentials
db.properties

# NetBeans lock files
.LCK*

# Packaged release output (jars are built with Maven)
/release/
````

## File: README.md
````markdown
# i-Wish

i-Wish is a Java 17+ desktop wishlist and gift-funding application built with JavaFX, MySQL, and a custom TCP protocol. Users create wish lists, add gifts from a catalog, share lists with friends, chip in on friends' wishes, chat, and receive notifications when gifts are funded, completed, or refunded.

## Modules

| Module | Description |
| --- | --- |
| `Common` | Shared models (`User`, `Avatar`, `CatalogItemDto`) |
| `IWishServer` | Server Manager (JavaFX) + TCP server on port `5005`; MySQL access through HikariCP |
| `IWishClient` | JavaFX desktop client |
| `db` | Database schema and catalog/avatar seed scripts |

## Prerequisites

- JDK 17 or newer
- Maven 3.9+
- MySQL 8+

## 1. Set up the database

Start MySQL on `localhost:3306`, then apply the schema and seed scripts:

```bash
mysql -u root -p < db/01_schema.sql
mysql -u root -p < db/02_seed_catalog.sql
```

- `db/01_schema.sql` creates the `iwish` database with 12 tables and the `wish_item_progress` view. It is safe to run again.
- `db/02_seed_catalog.sql` inserts the 8 avatars and 10 catalog gifts with their image paths. It is safe to run again.

Create an application database user, or use your own credentials:

```sql
CREATE USER IF NOT EXISTS 'iwish'@'localhost' IDENTIFIED BY 'iwish123';
GRANT ALL PRIVILEGES ON iwish.* TO 'iwish'@'localhost';
FLUSH PRIVILEGES;
```

Configure the server's database connection. Copy `IWishServer/src/main/resources/com/mycompany/iwishserver/db.properties.example` to `db.properties` in the same folder and edit the values, or override them with environment variables:

- `IWISH_DB_URL` (default `jdbc:mysql://localhost:3306/iwish`)
- `IWISH_DB_USER` (default `iwish`)
- `IWISH_DB_PASSWORD` (default `iwish123`)

`db.properties` is ignored by git and should not be committed.

## 2. Build

From the repository root:

```bash
mvn clean install -DskipTests
```

This builds `Common`, `IWishServer`, and `IWishClient`. In NetBeans you can also open the project and run **Clean and Build**.

## 3. Run

### Server

Run `com.mycompany.iwishserver.App` (the Server Manager window) and press **Start**, or run it from the command line:

```bash
mvn -pl IWishServer javafx:run
```

The TCP server starts when you press **Start** in the Server Manager window and listens on port `5005`.

### Client

```bash
mvn -pl IWishClient javafx:run
```

The client connects to `127.0.0.1 : 5005` by default. To use another server address:

```bash
IWISH_HOST=192.168.1.20 IWISH_PORT=5005 mvn -pl IWishClient javafx:run
```

You can also set `-Diwish.host=... -Diwish.port=...` as JVM options, or use the **Change** button next to the server address on the sign-in screen to update it for the current run.

## 4. Packaged jars

`mvn clean install -DskipTests` also builds two self-contained jars with Maven Shade:

- `IWishServer/target/IWishServer.jar` — run with `java -jar IWishServer.jar`
- `IWishClient/target/IWishClient.jar` — run with `java -jar IWishClient.jar`

Both jars use a plain `Launcher` main class and target Java 17, so they run with `java -jar` (or a double-click when Java 17+ is the default runtime) without a separate JavaFX installation. JavaFX native libraries are platform specific: build the jars on the OS/architecture where they will run (Windows, macOS Intel, macOS Apple Silicon, Linux).

Run the server jar from the release folder so it can find `./db.properties`. Database settings are resolved in this order:

1. `IWISH_DB_URL`, `IWISH_DB_USER`, `IWISH_DB_PASSWORD` environment variables (override any source)
2. the file passed with `-Diwish.db.config=/path/to/db.properties`
3. `./db.properties` in the working directory
4. `db.properties` on the classpath (development builds only; it is excluded from the jar)
5. built-in defaults

A typical release folder contains `IWishServer.jar`, `IWishClient.jar`, `db.properties.example`, a short `README.txt`, and the `db/` scripts. The client connects to `127.0.0.1:5005` by default; use `-Diwish.host=... -Diwish.port=...` or `IWISH_HOST` / `IWISH_PORT` for a remote server.

## 5. Features

- **Accounts:** register and sign in with an avatar.
- **Profile:** open it from the user area at the bottom of the sidebar, choose an avatar, and save it; the sidebar updates immediately.
- **Wish list & catalog:** create a wish list, browse/search the catalog, and add gifts. Wish cards show gift images.
- **Friends:** search users, send/accept friend requests, and open a friend's wish list.
- **Chip in:** contribute to a friend's wish. When a wish is completed, the owner and contributors are notified.
- **Refunds:** removing a wish with active contributions cancels it, refunds contributors, and sends refund notifications.
- **Chats & notifications:** direct chat with friends plus unread badges and a notifications badge/panel.

## 6. Wire protocol overview

- Requests are single UTF-8 lines.
- Authenticated actions: `ACTION|userId|payload`
- Auth actions: `AUTH_ACTION|payload` (for example `AUTH_LOGIN|email|password`)
- Responses are single lines; most are plain text and newer actions return JSON.
- `CATALOG_LIST` returns rows formatted as `itemId|name|description|category|price|hasPicture|imagePath`.
- `PROFILE_UPDATE_AVATAR|userId|{"avatar":"lion"}` updates the avatar and returns `{"ok":true,"avatarId":8,"avatarName":"Lion","avatarImage":"avatar-lion.png"}` or `{"ok":false,"errorCode":"...","message":"..."}`.
- Error codes used by newer actions include `VALIDATION`, `UNAUTHENTICATED`, `INVALID_CREDENTIALS`, `NOT_FOUND`, `CONFLICT`, `AMOUNT_EXCEEDS_REMAINING`, and `INTERNAL`.

## 7. Project layout

```
Common/        shared model classes
IWishServer/   server GUI, TCP server, handlers, services, SQL access
IWishClient/   JavaFX client (FXML, controllers, CSS, images)
db/            schema and seed scripts
```
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/celebration/CelebrationVideoController.java
````java
package com.mycompany.iwishclient.celebration;

import com.mycompany.iwishclient.App;
import com.mycompany.iwishclient.navigation.SceneManager;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javafx.animation.ScaleTransition;
import javafx.fxml.FXML;
import javafx.geometry.Rectangle2D;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.Interpolator;
import javafx.animation.ParallelTransition;
import javafx.animation.PauseTransition;
import javafx.animation.RotateTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.Node;
import javafx.scene.layout.VBox;

/**
 * Celebration video ("Gift received") full-screen view.
 */
public class CelebrationVideoController {

    private static final double DESIGN_WIDTH = 1280.0;
    private static final double DESIGN_HEIGHT = 800.0;
    private static final double VIDEO_WIDTH = 640.0;
    private static final double VIDEO_HEIGHT = 360.0;
    private static final double VIDEO_ARC = 40.0;
    private static final String VIDEO_RESOURCE = "/com/mycompany/iwishclient/videos/celebration.mp4";
    private static final String AUDIO_RESOURCE = "/com/mycompany/iwishclient/videos/celebration.mp3";

    private static final ConfettiSpec[] CONFETTI_SPECS = {
        new ConfettiSpec(0.07, 712.03, 17.894, 19.077, 10.314, 16.106, -36.7, "confetti-ribbon"),
        new ConfettiSpec(67.9, 524.56, 25.252, 24.067, 11.743, 23.224, -49.19, "confetti-sun"),
        new ConfettiSpec(154.77, 394.17, 22.323, 25.236, 15.385, 20.885, -23.0, "confetti-primary"),
        new ConfettiSpec(1134.4, 290.35, 19.633, 24.785, 10.683, 22.372, 26.84, "confetti-lilac"),
        new ConfettiSpec(192.24, 221.42, 19.838, 16.543, 11.428, 16.949, -69.96, "confetti-pink"),
        new ConfettiSpec(1106.09, 45.48, 10.667, 19.851, 10.188, 19.606, -1.41, "confetti-sun"),
        new ConfettiSpec(1145.3, 37.97, 17.522, 20.476, 10.924, 17.441, -26.31, "confetti-sky"),
        new ConfettiSpec(1154.42, 401.59, 17.933, 20.156, 9.324, 18.056, 34.62, "confetti-lilac"),
        new ConfettiSpec(1142.18, 351.65, 21.325, 24.397, 14.904, 20.351, -21.5, "confetti-primary"),
        new ConfettiSpec(1101.92, 86.64, 17.866, 18.025, 14.553, 14.777, 14.91, "confetti-sky"),
        new ConfettiSpec(193.5, 54.98, 20.744, 20.875, 15.97, 16.2, -21.18, "confetti-lilac"),
        new ConfettiSpec(181.76, 344.77, 19.084, 17.658, 12.743, 15.378, -67.5, "confetti-pink"),
        new ConfettiSpec(1114.55, 684.6, 26.623, 27.258, 15.082, 23.078, -41.78, "confetti-ribbon"),
        new ConfettiSpec(332.51, 8.18, 16.302, 12.454, 9.986, 14.76, 79.75, "confetti-sun"),
        new ConfettiSpec(1091.35, 183.43, 25.397, 20.721, 10.992, 22.943, 61.06, "confetti-pink"),
        new ConfettiSpec(616.47, -11.83, 24.671, 21.925, 15.304, 20.369, -67.54, "confetti-ribbon"),
        new ConfettiSpec(26.46, 700.32, 13.642, 25.018, 9.505, 23.687, -10.44, "confetti-sun"),
        new ConfettiSpec(280.7, 154.42, 19.062, 19.156, 12.515, 14.523, -43.11, "confetti-sky"),
        new ConfettiSpec(607.82, 25.53, 24.459, 19.537, 8.882, 23.19, 59.08, "confetti-pink"),
        new ConfettiSpec(46.7, 674.63, 27.275, 21.337, 14.891, 23.927, -72.69, "confetti-sun"),
        new ConfettiSpec(1111.59, 301.96, 20.574, 17.211, 9.878, 18.049, -61.92, "confetti-lilac"),
        new ConfettiSpec(392.76, 754.92, 25.606, 24.053, 15.953, 20.324, -59.55, "confetti-sky"),
        new ConfettiSpec(1156.97, 155.64, 13.271, 15.447, 13.162, 15.354, 0.41, "confetti-lilac"),
        new ConfettiSpec(1176.83, 376.02, 20.489, 18.631, 9.497, 18.467, 53.42, "confetti-ribbon"),
        new ConfettiSpec(931.78, 20.29, 21.341, 20.771, 10.391, 19.417, 47.56, "confetti-lilac"),
        new ConfettiSpec(540.76, 45.74, 26.043, 21.878, 14.183, 22.229, -66.47, "confetti-sun"),
        new ConfettiSpec(1146.62, 520.64, 21.182, 21.074, 15.671, 14.252, -41.92, "confetti-primary"),
        new ConfettiSpec(1118.58, 28.87, 17.322, 14.867, 9.088, 14.803, 62.68, "confetti-lilac"),
        new ConfettiSpec(89.13, 7.41, 26.155, 25.035, 12.84, 23.457, 49.28, "confetti-pink"),
        new ConfettiSpec(166.4, 157.73, 15.298, 17.94, 13.399, 16.433, 6.98, "confetti-ribbon"),
        new ConfettiSpec(1246.21, 329.63, 19.014, 24.651, 13.39, 21.743, 16.5, "confetti-sun"),
        new ConfettiSpec(524.71, 38.17, 23.809, 14.923, 9.841, 22.076, -75.9, "confetti-primary"),
        new ConfettiSpec(181.05, 721.92, 19.346, 19.239, 12.07, 15.222, 46.38, "confetti-sky"),
        new ConfettiSpec(97.32, 212.72, 14.211, 20.245, 13.172, 19.561, 3.1, "confetti-pink"),
        new ConfettiSpec(1235.36, 58.68, 18.941, 14.285, 11.307, 17.145, 79.33, "confetti-ribbon"),
        new ConfettiSpec(7.75, 314.42, 18.428, 14.248, 8.731, 16.342, -67.85, "confetti-sun"),
        new ConfettiSpec(979.6, 584.82, 24.845, 17.268, 11.495, 22.549, -73.99, "confetti-primary"),
        new ConfettiSpec(1004.72, 516.24, 16.644, 20.124, 12.577, 17.48, 14.88, "confetti-sky"),
        new ConfettiSpec(1064.93, 759.82, 21.395, 16.479, 11.504, 18.871, -73.15, "confetti-primary"),
        new ConfettiSpec(1228.61, 271.49, 19.432, 15.957, 8.634, 17.428, -61.22, "confetti-sky"),
        new ConfettiSpec(1203.53, 606.72, 18.619, 18.162, 9.657, 16.382, -47.76, "confetti-pink"),
        new ConfettiSpec(131.19, 706.12, 23.294, 24.924, 14.401, 20.352, -33.83, "confetti-ribbon"),
        new ConfettiSpec(1098.78, 431.98, 21.318, 21.951, 14.99, 16.706, -29.86, "confetti-primary"),
        new ConfettiSpec(236.27, 451.75, 24.127, 22.014, 9.852, 22.988, -51.53, "confetti-lilac")
    };

    @FXML
    private StackPane rootPane;

    @FXML
    private Label celebrationTitle;

    @FXML
    private Label celebrationSubtitle;

    @FXML
    private AnchorPane confettiLayer;

    @FXML
    private AnchorPane videoContainer;

    @FXML
    private AnchorPane poster;

    @FXML
    private Button playButton;

    @FXML
    private Label videoTime;

    private final CelebrationService celebrationService = new CelebrationService();
    private MediaPlayer mediaPlayer;
    private MediaPlayer audioPlayer;
    private MediaView mediaView;
    private boolean mediaFailed;
    private final List<Animation> animations = new ArrayList<>();

    @FXML
    private void initialize() {
        Rectangle rootClip = new Rectangle();
        rootClip.widthProperty().bind(rootPane.widthProperty());
        rootClip.heightProperty().bind(rootPane.heightProperty());
        rootPane.setClip(rootClip);

        Rectangle videoClip = new Rectangle(VIDEO_WIDTH, VIDEO_HEIGHT);
        videoClip.setArcWidth(VIDEO_ARC);
        videoClip.setArcHeight(VIDEO_ARC);
        videoContainer.setClip(videoClip);

        populateConfetti();
        setUpVideo();
        animateScreen();
    }

    private void animateScreen() {
        VBox content = (VBox) celebrationTitle.getParent();
        enter(celebrationTitle, 150);
        enter(celebrationSubtitle, 350);
        enter(videoContainer.getParent(), 550);
        int i = 0;
        for (Node piece : confettiLayer.getChildren()) {
            dropConfetti(piece, i++);
        }
    }

    private void enter(Node node, double delay) {
        node.setOpacity(0);
        Duration time = Duration.millis(550);
        FadeTransition fade = new FadeTransition(time, node);
        fade.setToValue(1);
        ScaleTransition grow = new ScaleTransition(time, node);
        grow.setFromX(0.85);
        grow.setFromY(0.85);
        grow.setToX(1);
        grow.setToY(1);
        TranslateTransition slide = new TranslateTransition(time, node);
        slide.setFromY(30);
        slide.setToY(0);
        slide.setInterpolator(Interpolator.EASE_OUT);
        ParallelTransition all = new ParallelTransition(fade, grow, slide);
        all.setDelay(Duration.millis(delay));
        play(all);
    }

    private void dropConfetti(Node piece, int i) {
        piece.setTranslateY(-DESIGN_HEIGHT);
        TranslateTransition fall = new TranslateTransition(Duration.millis(1100 + (i % 7) * 180), piece);
        fall.setToY(0);
        fall.setInterpolator(Interpolator.EASE_OUT);

        TranslateTransition floating = new TranslateTransition(Duration.millis(1400 + (i % 5) * 250), piece);
        floating.setByY(14);
        floating.setAutoReverse(true);
        floating.setCycleCount(Animation.INDEFINITE);

        RotateTransition turn = new RotateTransition(Duration.millis(1800 + (i % 4) * 400), piece);
        turn.setByAngle(i % 2 == 0 ? 60 : -60);
        turn.setAutoReverse(true);
        turn.setCycleCount(Animation.INDEFINITE);

        play(new SequentialTransition(new PauseTransition(Duration.millis((i % 9) * 70)),
                fall, new ParallelTransition(floating, turn)));
    }

    private void play(Animation animation) {
        animations.add(animation);
        animation.play();
    }

    /**
     * Sets the wish name shown in "Your <wish> is on its way!".
     */
    public void setWishTitle(String wishTitle) {
        if (wishTitle == null || wishTitle.isBlank()) {
            return;
        }
        celebrationTitle.setText("Your " + wishTitle.trim().toLowerCase(Locale.US) + " is on its way!");
    }

    /**
     * Loads the real wish title and giver names for the owner's celebration.
     */
    public void setWish(long wishItemId, String fallbackTitle) {
        setWishTitle(fallbackTitle);
        if (wishItemId <= 0) {
            return;
        }
        CelebrationService.CelebrationDetails details = celebrationService.load(wishItemId);
        if (!details.ok()) {
            return;
        }
        if (!details.itemName().isBlank()) {
            setWishTitle(details.itemName());
        }
        celebrationSubtitle.setText(giversLine(details.givers()));
    }

    private static String giversLine(List<String> givers) {
        List<String> names = new ArrayList<>();
        for (String giver : givers) {
            if (giver == null || giver.isBlank()) {
                continue;
            }
            names.add(giver.trim().split("\\s+")[0]);
        }
        if (names.isEmpty()) {
            return "Your friends got it for you.";
        }
        if (names.size() == 1) {
            return names.get(0) + " got it for you.";
        }
        int last = names.size() - 1;
        return String.join(", ", names.subList(0, last)) + " and " + names.get(last) + " got it for you.";
    }

    @FXML
    private void playVideo() {
        if (mediaPlayer == null || mediaFailed) {
            playFallbackCelebration();
            return;
        }
        MediaPlayer.Status status = mediaPlayer.getStatus();
        if (status == MediaPlayer.Status.PLAYING) {
            mediaPlayer.pause();
            if (audioPlayer != null) {
                audioPlayer.pause();
            }
            showPlayButton(true);
            return;
        }
        poster.setVisible(false);
        showPlayButton(false);
        mediaPlayer.play();
        if (audioPlayer != null) {
            audioPlayer.seek(mediaPlayer.getCurrentTime());
            audioPlayer.play();
        }
    }

    @FXML
    private void backToWishList() {
        animations.forEach(Animation::stop);
        disposeVideo();
        try {
            SceneManager.showMain();
        } catch (IOException ex) {
            throw new IllegalStateException(ex);
        }
    }

    private void setUpVideo() {
        URL resource = App.class.getResource(VIDEO_RESOURCE);
        if (resource == null) {
            mediaFailed = true;
            return;
        }
        try {
            Media media = new Media(mediaUri(resource));
            mediaPlayer = new MediaPlayer(media);
            mediaView = new MediaView(mediaPlayer);
            mediaView.setPreserveRatio(false);
            fill(mediaView, media.getWidth(), media.getHeight());
            mediaView.setOnMouseClicked(e -> playVideo());
            videoContainer.getChildren().add(0, mediaView);
            poster.setVisible(false);
            showPlayButton(false);
            mediaPlayer.setAutoPlay(true);
            media.widthProperty().addListener((obs, old, value) -> applyVideoFit());
            media.heightProperty().addListener((obs, old, value) -> applyVideoFit());
            mediaPlayer.setOnReady(() -> {
                applyVideoFit();
                updateTime(mediaPlayer.getCurrentTime());
                if (audioPlayer != null) {
                    audioPlayer.play();
                }
            });
            mediaPlayer.setOnError(() -> handleMediaError());
            media.setOnError(() -> handleMediaError());
            mediaPlayer.setOnEndOfMedia(() -> {
                mediaPlayer.stop();
                if (audioPlayer != null) {
                    audioPlayer.stop();
                }
                poster.setVisible(true);
                showPlayButton(true);
                updateTime(Duration.ZERO);
            });
            mediaPlayer.currentTimeProperty().addListener((obs, old, value) -> updateTime(value));
            mediaPlayer.totalDurationProperty().addListener((obs, old, value) -> updateTime(mediaPlayer.getCurrentTime()));
            setUpAudio();
        } catch (RuntimeException ex) {
            System.out.println("Video error"+ex);
            mediaFailed = true;
            disposeVideo();
        }
    }

    /**
     * Covers the whole video card with the video, cropping the edges instead of
     * stretching it, the same way catalog pictures fill their cards.
     */
    private static void fill(MediaView view, double mediaWidth, double mediaHeight) {
        if (mediaWidth <= 0 || mediaHeight <= 0) {
            view.setViewport(null);
            view.setFitWidth(VIDEO_WIDTH);
            view.setFitHeight(VIDEO_HEIGHT);
            return;
        }
        double scale = Math.max(VIDEO_WIDTH / mediaWidth, VIDEO_HEIGHT / mediaHeight);
        double cropWidth = VIDEO_WIDTH / scale;
        double cropHeight = VIDEO_HEIGHT / scale;
        view.setViewport(new Rectangle2D((mediaWidth - cropWidth) / 2,
                (mediaHeight - cropHeight) / 2, cropWidth, cropHeight));
        view.setFitWidth(VIDEO_WIDTH);
        view.setFitHeight(VIDEO_HEIGHT);
    }

    private void applyVideoFit() {
        MediaView view = mediaView;
        MediaPlayer player = mediaPlayer;
        if (view == null || player == null) {
            return;
        }
        Media media = player.getMedia();
        fill(view, media == null ? 0 : media.getWidth(), media == null ? 0 : media.getHeight());
    }

    private void handleMediaError() {
        System.out.println("Video error: " + (mediaPlayer == null ? null : mediaPlayer.getError()));
        mediaFailed = true;
        disposeVideo();
        poster.setVisible(true);
        showPlayButton(true);
        videoTime.setText("0:00");
    }

    private void setUpAudio() {
        URL resource = App.class.getResource(AUDIO_RESOURCE);
        if (resource == null) {
            return;
        }
        try {
            Media audio = new Media(mediaUri(resource, ".mp3"));
            MediaPlayer player = new MediaPlayer(audio);
            player.setAutoPlay(true);
            audioPlayer = player;
            player.setOnError(() -> {
                audioPlayer = null;
                try {
                    player.dispose();
                } catch (RuntimeException ignored) {
                }
            });
        } catch (RuntimeException ex) {
            audioPlayer = null;
        }
    }

    private static String mediaUri(URL resource) {
        return mediaUri(resource, ".mp4");
    }

    private static String mediaUri(URL resource, String suffix) {
        try {
            Path path = Path.of(resource.toURI());
            if (Files.isRegularFile(path)) {
                return path.toUri().toString();
            }
        } catch (Exception ignored) {
            // Fall through and copy the resource out of the jar/classpath.
        }
        try {
            Path temp = Files.createTempFile("iwish-celebration-", suffix);
            temp.toFile().deleteOnExit();
            try (InputStream in = resource.openStream()) {
                Files.copy(in, temp, StandardCopyOption.REPLACE_EXISTING);
            }
            return temp.toUri().toString();
        } catch (IOException ex) {
            throw new IllegalStateException("Could not prepare the celebration media", ex);
        }
    }

    private void updateTime(Duration current) {
        if (mediaPlayer == null) {
            videoTime.setText("0:00");
            return;
        }
        Duration total = mediaPlayer.getTotalDuration();
        if (current == null || current.lessThan(Duration.ZERO)) {
            current = Duration.ZERO;
        }
        if (total == null || total.isUnknown() || total.isIndefinite() || total.lessThanOrEqualTo(Duration.ZERO)) {
            videoTime.setText(formatTime(current));
            return;
        }
        if (current.greaterThan(total)) {
            current = total;
        }
        videoTime.setText(formatTime(current) + " / " + formatTime(total));
    }

    private static String formatTime(Duration duration) {
        long seconds = Math.max(0L, (long) Math.floor(duration.toSeconds()));
        return String.format(Locale.US, "%d:%02d", seconds / 60, seconds % 60);
    }

    private void showPlayButton(boolean visible) {
        playButton.setVisible(visible);
        playButton.setManaged(visible);
    }

    private void playFallbackCelebration() {
        if (playButton.isDisabled()) {
            return;
        }
        playButton.setDisable(true);
        ScaleTransition bounce = new ScaleTransition(Duration.millis(320), poster);
        bounce.setFromX(1.0);
        bounce.setFromY(1.0);
        bounce.setToX(1.05);
        bounce.setToY(1.05);
        bounce.setAutoReverse(true);
        bounce.setCycleCount(6);
        bounce.setOnFinished(e -> playButton.setDisable(false));
        bounce.play();
    }

    private void disposeVideo() {
        MediaPlayer audio = audioPlayer;
        audioPlayer = null;
        if (audio != null) {
            try {
                audio.stop();
            } catch (RuntimeException ignored) {
            }
            try {
                audio.dispose();
            } catch (RuntimeException ignored) {
            }
        }
        MediaPlayer player = mediaPlayer;
        mediaPlayer = null;
        if (player != null) {
            try {
                player.stop();
            } catch (RuntimeException ignored) {
            }
            try {
                player.dispose();
            } catch (RuntimeException ignored) {
            }
        }
        if (mediaView != null) {
            videoContainer.getChildren().remove(mediaView);
            mediaView = null;
        }
    }

    private void populateConfetti() {
        for (ConfettiSpec spec : CONFETTI_SPECS) {
            Region piece = new Region();
            piece.setMinSize(spec.width, spec.height);
            piece.setPrefSize(spec.width, spec.height);
            piece.setMaxSize(spec.width, spec.height);
            piece.setRotate(spec.rotate);
            piece.getStyleClass().addAll("celebration-confetti", spec.colorClass);

            double centerX = spec.boxX + spec.boxWidth / 2.0;
            double centerY = spec.boxY + spec.boxHeight / 2.0;

            if (centerX < DESIGN_WIDTH / 2.0) {
                AnchorPane.setLeftAnchor(piece, centerX - spec.width / 2.0);
            } else {
                AnchorPane.setRightAnchor(piece, DESIGN_WIDTH - (centerX + spec.width / 2.0));
            }

            if (centerY < DESIGN_HEIGHT / 2.0) {
                AnchorPane.setTopAnchor(piece, centerY - spec.height / 2.0);
            } else {
                AnchorPane.setBottomAnchor(piece, DESIGN_HEIGHT - (centerY + spec.height / 2.0));
            }

            confettiLayer.getChildren().add(piece);
        }
    }

    private static final class ConfettiSpec {

        final double boxX;
        final double boxY;
        final double boxWidth;
        final double boxHeight;
        final double width;
        final double height;
        final double rotate;
        final String colorClass;

        ConfettiSpec(double boxX, double boxY, double boxWidth, double boxHeight,
                double width, double height, double rotate, String colorClass) {
            this.boxX = boxX;
            this.boxY = boxY;
            this.boxWidth = boxWidth;
            this.boxHeight = boxHeight;
            this.width = width;
            this.height = height;
            this.rotate = rotate;
            this.colorClass = colorClass;
        }
    }
}
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/fxml/layout/sidebar.fxml
````
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.ScrollPane?>
<?import javafx.scene.image.Image?>
<?import javafx.scene.image.ImageView?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.Region?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.layout.StackPane?>

<VBox maxHeight="Infinity" styleClass="sidebar" xmlns="http://javafx.com/javafx/27.0.1.1" xmlns:fx="http://javafx.com/fxml/1" fx:controller="com.mycompany.iwishclient.layout.SidebarController">
    <HBox alignment="CENTER_LEFT" styleClass="logo">
        <ImageView fitHeight="30.0" fitWidth="35.0" preserveRatio="true">
            <image>
                <Image url="@../../images/bow.png" />
            </image>
        </ImageView>
        <Label styleClass="logo-word" text="i-Wish" />
    </HBox>
    <Region styleClass="logo-space" />

    <VBox styleClass="nav-list">
        <Button fx:id="myWishListButton" alignment="CENTER_LEFT" maxWidth="Infinity" mnemonicParsing="false" onAction="#openMyWishList" styleClass="nav-item" text="My wish list">
            <graphic>
                <ImageView fitHeight="20.0" fitWidth="20.0" mouseTransparent="true" preserveRatio="true">
                    <image>
                        <Image url="@../../images/icon-heart.png" />
                    </image>
                </ImageView>
            </graphic>
        </Button>
        <Button fx:id="findFriendsButton" alignment="CENTER_LEFT" maxWidth="Infinity" mnemonicParsing="false" onAction="#openFindFriends" styleClass="nav-item" text="Find friends">
            <graphic>
                <ImageView fitHeight="20.0" fitWidth="20.0" mouseTransparent="true" preserveRatio="true">
                    <image>
                        <Image url="@../../images/icon-user-plus.png" />
                    </image>
                </ImageView>
            </graphic>
        </Button>
        <StackPane>
            <Button fx:id="chatsButton" alignment="CENTER_LEFT" maxWidth="Infinity" mnemonicParsing="false" onAction="#openChats" styleClass="nav-item" text="Chats">
                <graphic>
                    <ImageView fitHeight="20.0" fitWidth="20.0" mouseTransparent="true" preserveRatio="true">
                        <image>
                            <Image url="@../../images/icon-send.png" />
                        </image>
                    </ImageView>
                </graphic>
            </Button>
            <Label fx:id="chatsBadge" managed="false" visible="false" mouseTransparent="true" styleClass="badge" StackPane.alignment="CENTER_RIGHT">
                <StackPane.margin>
                    <Insets right="12.0" />
                </StackPane.margin>
            </Label>
        </StackPane>
    </VBox>

    <VBox styleClass="sidebar-section" minHeight="0.0" VBox.vgrow="ALWAYS">
        <Label styleClass="section-label" text="Friends" />
        <ScrollPane fitToWidth="true" hbarPolicy="NEVER" minHeight="0.0" prefHeight="0.0" styleClass="page-scroll" VBox.vgrow="ALWAYS">
            <content>
                <VBox fx:id="friendsList" />
            </content>
        </ScrollPane>
    </VBox>

    <HBox fx:id="userArea" alignment="CENTER_LEFT" styleClass="user-area">
        <HBox alignment="CENTER_LEFT" spacing="10.0" HBox.hgrow="ALWAYS" onMouseClicked="#openProfile" styleClass="profile-trigger">
            <StackPane styleClass="avatar">
                <ImageView fx:id="userAvatar" fitHeight="32.0" fitWidth="32.0" preserveRatio="true">
                    <image>
                        <Image url="@../../images/avatars/avatar-gift.png" />
                    </image>
                </ImageView>
            </StackPane>
            <Label fx:id="userNameLabel" maxWidth="Infinity" styleClass="user-name" text="User" HBox.hgrow="ALWAYS" />
        </HBox>
        <Button accessibleText="Log out" mnemonicParsing="false" onAction="#logout" styleClass="icon-button">
            <graphic>
                <ImageView fitHeight="18.0" fitWidth="18.0" mouseTransparent="true" preserveRatio="true">
                    <image>
                        <Image url="@../../images/icon-logout.png" />
                    </image>
                </ImageView>
            </graphic>
        </Button>
    </HBox>
</VBox>
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/notification/NotificationsController.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.iwishclient.notification;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javafx.scene.Node;
import javafx.scene.layout.Region;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mycompany.iwishclient.friend.FriendEvents;
import com.mycompany.iwishclient.friend.FriendService;
import com.mycompany.iwishclient.navigation.SceneManager;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;

import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * FXML Controller class
 *
 * @author ranamustafa
 */
public class NotificationsController implements Initializable {

    @FXML
    private Label emptyHint;
    @FXML
    private VBox list;

    private final NotificationService service = new NotificationService();
    private final FriendService friendService = new FriendService();
    private final ChangeListener<Number> onChange = (obs, old, value) -> load();

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        load();
        FriendEvents.CHANGES.addListener(new WeakChangeListener<>(onChange));
    }
    private void load() {
        list.getChildren().clear();
        list.setMaxWidth(820);
        list.setSpacing(8);
        list.setStyle("-fx-padding: 0 14 12 0;");
        String section = "";
        for (JsonElement element : service.listNotifications()) {
            JsonObject item = element.getAsJsonObject();
            String day = section(createdAt(item));
            if (!day.equals(section)) {
                section = day;
                Label header = new Label(day);
                header.getStyleClass().add("notif-section");
                list.getChildren().add(header);
            }
            list.getChildren().add(row(item));
        }
        boolean empty = list.getChildren().isEmpty();
        emptyHint.setVisible(empty);
        emptyHint.setManaged(empty);
    }

    private HBox row(JsonObject item) {
        String type = item.get("type").getAsString();
        long notificationId = item.get("notificationId").getAsLong();
        long wishItemId = longValue(item, "wishItemId");
        boolean unread = !item.get("isRead").getAsBoolean();

        ImageView picture = new ImageView(new Image(getClass().getResource(
                "/com/mycompany/iwishclient/images/" + icon(type) + ".png").toExternalForm()));
        picture.setFitWidth(20);
        picture.setFitHeight(20);
        picture.setPreserveRatio(true);
        StackPane iconBox = new StackPane(picture);
        iconBox.getStyleClass().addAll("notif-icon", "notif-" + type.toLowerCase(Locale.ROOT).replace('_', '-'));

        Label title = new Label(title(type));
        title.getStyleClass().add("body-strong");
        Region dot = new Region();
        dot.getStyleClass().add("notif-dot");
        dot.setVisible(unread);
        dot.setManaged(unread);
        HBox titleLine = new HBox(8, title, dot);
        titleLine.setAlignment(Pos.CENTER_LEFT);

        Label body = new Label(item.get("body").getAsString());
        body.getStyleClass().add("notif-body");
        body.setWrapText(true);
        VBox text = new VBox(4, titleLine, body);
        HBox.setHgrow(text, Priority.ALWAYS);

        if (item.get("canRespond").getAsBoolean()) {
            long actorId = item.get("actorId").getAsLong();
            Button accept = answerButton("Accept", "button-primary", actorId, true);
            Button decline = answerButton("Decline", "button-secondary", actorId, false);
            accept.addEventHandler(ActionEvent.ACTION, e -> markRead(notificationId));
            decline.addEventHandler(ActionEvent.ACTION, e -> markRead(notificationId));
            text.getChildren().add(actions(accept, decline));
        }

        if (booleanValue(item, "canCelebrate") && wishItemId > 0) {
            String itemName = stringValue(item, "itemName");
            Button watch = new Button("▶ See what's inside");
            watch.getStyleClass().add("button-primary");
            watch.setOnAction(e -> openCelebration(wishItemId, notificationId, itemName));
            text.getChildren().add(actions(watch));
            for (Node target : new Node[]{text, iconBox}) {
                target.setCursor(Cursor.HAND);
                target.setOnMouseClicked(e -> {
                    e.consume();
                    openCelebration(wishItemId, notificationId, itemName);
                });
            }
        }

        Label time = new Label(time(createdAt(item)));
        time.getStyleClass().add("notif-time");
        time.setMinWidth(Label.USE_PREF_SIZE);

        Button delete = new Button("✕");
        delete.getStyleClass().add("notif-delete");
        delete.setMinWidth(Button.USE_PREF_SIZE);
        delete.setOnAction(e -> {
            service.delete(notificationId);
            FriendEvents.CHANGES.set(FriendEvents.CHANGES.get() + 1);
        });

        HBox row = new HBox(14, iconBox, text, time, delete);
        row.getStyleClass().add("notif");
        if (unread) {
            row.getStyleClass().add("notif-new");
            row.setCursor(Cursor.HAND);
            row.setOnMouseClicked(e -> markRead(notificationId));
        }
        delete.visibleProperty().bind(row.hoverProperty().or(delete.focusedProperty()));
        return row;
    }

    private HBox actions(Button... buttons) {
        for (Button button : buttons) {
            button.getStyleClass().add("notif-action");
            button.setMinWidth(Button.USE_PREF_SIZE);
        }
        HBox box = new HBox(8, buttons);
        box.getStyleClass().add("notif-actions");
        return box;
    }

    private static LocalDateTime createdAt(JsonObject item) {
        return LocalDateTime.parse(item.get("createdAt").getAsString().substring(0, 16).replace(' ', 'T'));
    }

    private static String section(LocalDateTime when) {
        LocalDate today = LocalDate.now();
        if (when.toLocalDate().equals(today)) {
            return "Today";
        }
        return when.toLocalDate().equals(today.minusDays(1)) ? "Yesterday" : "Earlier";
    }

    private static String time(LocalDateTime when) {
        boolean recent = !when.toLocalDate().isBefore(LocalDate.now().minusDays(1));
        return when.format(DateTimeFormatter.ofPattern(recent ? "HH:mm" : "d MMM, HH:mm", Locale.ENGLISH));
    }
   
    private Button answerButton(String text, String style, long actorId, boolean accept) {
        Button button = new Button(text);
        button.getStyleClass().add(style);
        button.setMinWidth(Button.USE_PREF_SIZE);
        button.setOnAction(e -> {
            friendService.respondToRequest(actorId, accept);
            load();
        });
        return button;
    }

    private String icon(String type) {
        return switch (type) {
            case "FRIEND_REQUEST" ->
                "icon-user-plus";
            case "FRIEND_ACCEPTED" ->
                "icon-check";
            case "GIFT_FUNDED" ->
                "icon-heart";
            case "GIFT_RECEIVED" ->
                "wrapped-gift";
            case "GIFT_CONTRIBUTED" ->
                "icon-heart";
            case "CONTRIBUTION_REFUNDED" ->
                "icon-retry";
            default ->
                "wrapped-gift";
        };
    }

    private String title(String type) {
        return switch (type) {
            case "FRIEND_REQUEST" ->
                "Friend request";
            case "FRIEND_ACCEPTED" ->
                "Request accepted";
            case "GIFT_FUNDED" ->
                "Gift fully funded";
            case "GIFT_RECEIVED" ->
                "Your gift is ready";
            case "GIFT_CONTRIBUTED" ->
                "New contribution";
            case "CONTRIBUTION_REFUNDED" ->
                "Contribution refunded";
            default ->
                "Wish list update";
        };
    }

    private void markRead(long id) {
        service.markRead(id);
        FriendEvents.CHANGES.set(FriendEvents.CHANGES.get() + 1);   // reloads the list and the bell
    }

    private void openCelebration(long wishItemId, long notificationId, String itemName) {
        markRead(notificationId);
        try {
            SceneManager.showCelebrationVideo(wishItemId, itemName);
        } catch (IOException ex) {
            throw new IllegalStateException("Could not load the celebration video screen", ex);
        }
    }

    private static boolean booleanValue(JsonObject item, String key) {
        JsonElement value = item.get(key);
        return value != null && !value.isJsonNull() && value.getAsBoolean();
    }

    private static long longValue(JsonObject item, String key) {
        JsonElement value = item.get(key);
        return value == null || value.isJsonNull() ? 0L : value.getAsLong();
    }

    private static String stringValue(JsonObject item, String key) {
        JsonElement value = item.get(key);
        return value == null || value.isJsonNull() ? null : value.getAsString();
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/friend/FriendEvents.java
````java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.iwishclient.friend;

import com.mycompany.common.model.User;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.network.ServerConnection;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import javafx.application.Platform;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 *
 * @author ranamustafa
 */
public final class FriendEvents {

    private static final int SILENCE_LIMIT = 15_000;
    private static final long RETRY_DELAY = 5_000;

    public static final IntegerProperty CHANGES = new SimpleIntegerProperty();
    public static final IntegerProperty CATALOG_CHANGES = new SimpleIntegerProperty();
    public static final IntegerProperty WISHLIST_CHANGES = new SimpleIntegerProperty();
    public static final StringProperty MESSAGE = new SimpleStringProperty();
    public static final IntegerProperty READS = new SimpleIntegerProperty();
    public static final StringProperty GIFT_MESSAGE = new SimpleStringProperty();
    public static final BooleanProperty ONLINE = new SimpleBooleanProperty(true);
    public static final IntegerProperty ATTEMPTS = new SimpleIntegerProperty();   // failed reconnects

    private static final Semaphore RETRY = new Semaphore(0);
    private static volatile Thread worker;
    private static volatile ServerConnection connection;

    public static void start() {
        if (worker != null && worker.isAlive()) {
            return;
        }
        User user = Session.getCurrentUser();
        if (user == null) {
            return;
        }
        long me = user.id();
        Thread t = new Thread(() -> listen(me), "iwish-events");
        t.setDaemon(true);
        worker = t;
        t.start();
    }

    public static void stop() {
        Thread t = worker;
        worker = null;
        closeQuietly(connection);
        connection = null;
        if (t != null) {
            t.interrupt();
        }
        RETRY.release();
        Platform.runLater(() -> ONLINE.set(true));
    }

    /**
     * Skips the wait before the next reconnect.
     */
    public static void retryNow() {
        RETRY.release();
    }

    private static void listen(long me) {
        boolean lost = false;
        while (Thread.currentThread() == worker && !Thread.currentThread().isInterrupted()) {
            ServerConnection server = null;
            try {
                server = new ServerConnection();
                connection = server;
                server.setReadTimeout(SILENCE_LIMIT);
                server.sendLine("SUBSCRIBE|" + me + "|");

                if (lost) {
                    ServerConnection requests = new ServerConnection();
                    lost = false;
                    Platform.runLater(() -> reconnected(me, requests));
                }

                while (Thread.currentThread() == worker && !Thread.currentThread().isInterrupted()) {
                    String line;
                    try {
                        line = server.readLine();
                    } catch (SocketTimeoutException timeout) {
                        // No incoming data for SILENCE_LIMIT; verify the server is still reachable.
                        try (ServerConnection probe = new ServerConnection()) {
                            continue;
                        }
                    }
                    if (line == null) {
                        break;
                    }
                    handleLine(line);
                }
            } catch (IOException e) {
                if (Thread.currentThread() != worker) {
                    return;
                }
            } finally {
                closeQuietly(server);
                if (connection == server) {
                    connection = null;
                }
            }

            if (Thread.currentThread() != worker) {
                return;
            }
            if (!lost) {
                lost = true;
                RETRY.drainPermits();
                Platform.runLater(() -> disconnected(me));
            } else {
                Platform.runLater(() -> ATTEMPTS.set(ATTEMPTS.get() + 1));
            }
            try {
                if (RETRY.tryAcquire(RETRY_DELAY, TimeUnit.MILLISECONDS)) {
                    RETRY.drainPermits();
                }
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    private static void reconnected(long me, ServerConnection requests) {
        User current = Session.getCurrentUser();
        if (current == null || current.id() != me) {
            closeQuietly(requests);
            return;
        }
        Session.setServerConnection(requests);
        ONLINE.set(true);
        CHANGES.set(CHANGES.get() + 1);
        WISHLIST_CHANGES.set(WISHLIST_CHANGES.get() + 1);
    }
//    private static void reconnected(long me, ServerConnection requests) {
//            User current = Session.getCurrentUser();
//            if (current == null || current.id() != me) {
//                    closeQuietly(requests);
//                    return;
//            }
//
//            Session.setServerConnection(requests);
//            ONLINE.set(true);
//            CHANGES.set(CHANGES.get() + 1);
//            WISHLIST_CHANGES.set(WISHLIST_CHANGES.get() + 1);
//    }

    private static void disconnected(long me) {
        User current = Session.getCurrentUser();
        if (current != null && current.id() == me) {
            ONLINE.set(false);
        }
    }

    private static void handleLine(String line) {
        if ("PING".equals(line) || "PONG".equals(line)) {
            return;
        }
        if (line.startsWith("CHAT_MESSAGE|")) {
            String json = line.substring("CHAT_MESSAGE|".length());
            Platform.runLater(() -> MESSAGE.set(json));
            return;
        }
        if (line.startsWith("GIFT_MESSAGE|")) {
            String json = line.substring("GIFT_MESSAGE|".length());
            Platform.runLater(() -> GIFT_MESSAGE.set(json));
            return;
        }
        IntegerProperty changed = switch (line) {
            case "FRIENDS_CHANGED", "NOTIFICATIONS_CHANGED" ->
                CHANGES;
            case "CATALOG_CHANGED" ->
                CATALOG_CHANGES;
            case "WISHLIST_CHANGED" ->
                WISHLIST_CHANGES;
            default ->
                null;
        };
        if (changed != null) {
            Platform.runLater(() -> changed.set(changed.get() + 1));
        }
    }

    private static void closeQuietly(ServerConnection server) {
        if (server == null) {
            return;
        }
        try {
            server.close();
        } catch (IOException ignored) {
        }
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/layout/SidebarController.java
````java
package com.mycompany.iwishclient.layout;

import com.mycompany.common.model.User;
import com.mycompany.iwishclient.App;
import com.mycompany.iwishclient.auth.Session;
import com.mycompany.iwishclient.chat.ChatService;
import com.mycompany.iwishclient.friend.FindFriendsController;
import com.mycompany.iwishclient.friend.FriendService;
import java.io.IOException;
import java.net.URL;
import java.util.function.Consumer;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import com.mycompany.iwishclient.navigation.SceneManager;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import com.mycompany.iwishclient.friend.FriendEvents;
import java.util.function.BiConsumer;

public class SidebarController {

    @FXML
    private Button myWishListButton;

    @FXML
    private Button findFriendsButton;

    @FXML
    private HBox userArea;

    @FXML
    private VBox friendsList;

    private Consumer<String> onNavigate;
    @FXML
    private ImageView userAvatar;

    @FXML
    private Label userNameLabel;

    @FXML
    private Button chatsButton;

    @FXML
    private void openChats() {
        selectNav(chatsButton);
        navigate("Chats");
    }

    @FXML
    private Label chatsBadge;

    private final ChatService chatService = new ChatService();
    private final ChangeListener<String> onChatMessage = (obs, old, value) -> updateChatsBadge();
    private final ChangeListener<Number> onChatRead = (obs, old, value) -> updateChatsBadge();
    private BiConsumer<Long, String> onOpenFriendWishList;

    private void updateChatsBadge() {
        int count = chatService.unreadTotal();
        chatsBadge.setText(count > 99 ? "99+" : String.valueOf(count));
        chatsBadge.setVisible(count > 0);
        chatsBadge.setManaged(count > 0);
    }

    public void setOnNavigate(Consumer<String> onNavigate) {
        this.onNavigate = onNavigate;
    }

    private final FriendService friendService = new FriendService();

    @FXML
    private void initialize() {
        loadCurrentUser();
        loadFriends();
        FriendEvents.CHANGES.addListener(new WeakChangeListener<>(onFriendsChanged));
        FriendEvents.start();
        FriendEvents.MESSAGE.addListener(new WeakChangeListener<>(onChatMessage));
        FriendEvents.READS.addListener(new WeakChangeListener<>(onChatRead));
        updateChatsBadge();
    }

    private final ChangeListener<Number> onFriendsChanged = (obs, old, value) -> loadFriends();

    public void refreshUser() {
        loadCurrentUser();
    }

    private void loadCurrentUser() {
        User user = Session.getCurrentUser();
        if (user == null) {
            return;
        }
        userNameLabel.setText(user.displayName());
        if (user.avatar() != null && user.avatar().image() != null) {
            URL avatarUrl = App.class.getResource(user.avatar().image());
            if (avatarUrl != null) {
                userAvatar.setImage(new Image(avatarUrl.toExternalForm()));
            }
        }
    }

    private void loadFriends() {
        friendsList.getChildren().clear();

        String response = friendService.listFriends();
        if (response.isEmpty()) {
            friendsList.getChildren().add(new Label("No friends yet."));
            return;
        }

        for (String friend : response.split(",")) {
            String[] parts = friend.split(":");
            addFriendItem(Long.parseLong(parts[0]), parts[1], Integer.parseInt(parts[2]),
                    parts.length > 3 && parts[3].equals("1"));
        }
    }

    private void addFriendItem(long friendId, String name, int avatarId, boolean online) {
        String path = "/com/mycompany/iwishclient/images/avatars/avatar-"
                + FindFriendsController.AVATARS[avatarId - 1] + ".png";
        ImageView avatar = new ImageView(new Image(App.class.getResource(path).toExternalForm()));
        avatar.setFitWidth(28);
        avatar.setFitHeight(28);
        avatar.setPreserveRatio(true);
        Button item = new Button(name);
        item.setGraphic(FindFriendsController.withStatus(avatar, online));
        item.setMaxWidth(Double.MAX_VALUE);
        item.setAlignment(Pos.CENTER_LEFT);
        item.getStyleClass().add("friend-item");
        item.setOnAction(e -> openFriendWishList(item, friendId, name));
        friendsList.getChildren().add(item);
    }

    @FXML
    private void openMyWishList() {
        selectNav(myWishListButton);
        navigate("My wish list");
    }

    @FXML
    private void openFindFriends() {
        selectNav(findFriendsButton);
        navigate("Find friends");
    }

    @FXML
    private void openProfile() {
        clearSelection();
        userArea.getStyleClass().add("user-area-selected");
        navigate("Profile");
    }

    @FXML
    private void logout() {
        FriendEvents.stop();
        Session.clear();
        try {
            SceneManager.showSignIn();
        } catch (IOException ex) {
            throw new IllegalStateException(ex);
        }
    }

    public void selectMyWishList() {
        openMyWishList();
    }

    public void clearSelection() {
        myWishListButton.getStyleClass().remove("nav-item-selected");
        findFriendsButton.getStyleClass().remove("nav-item-selected");
        userArea.getStyleClass().remove("user-area-selected");
        chatsButton.getStyleClass().remove("nav-item-selected");
        friendsList.getChildren().forEach(node -> node.getStyleClass().remove("friend-item-selected"));
    }

    private void selectNav(Button button) {
        clearSelection();
        if (!button.getStyleClass().contains("nav-item-selected")) {
            button.getStyleClass().add("nav-item-selected");
        }
    }

    private void navigate(String destination) {
        if (onNavigate != null) {
            onNavigate.accept(destination);
        }
    }

    @FXML
    private void openFriendWishList(Button item, long friendId, String name) {
        clearSelection();
        item.getStyleClass().add("friend-item-selected");
        if (onOpenFriendWishList != null) {
            onOpenFriendWishList.accept(friendId, name);
        }
    }

    public void setOnOpenFriendWishList(BiConsumer<Long, String> handler) {
        this.onOpenFriendWishList = handler;
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/layout/MainController.java
````java
package com.mycompany.iwishclient.layout;

import com.mycompany.iwishclient.App;
import com.mycompany.iwishclient.account.AccountController;
import com.mycompany.iwishclient.audio.Sound;
import com.mycompany.iwishclient.chat.ChatTabsController;
import com.mycompany.iwishclient.feature.catalog.CatalogController;
import com.mycompany.iwishclient.feature.wishlist.MyWishListController;
import com.mycompany.iwishclient.friend.FriendEvents;
import com.mycompany.iwishclient.friend.FriendWishListController;
import com.mycompany.iwishclient.navigation.SceneManager;
import com.mycompany.iwishclient.notification.NotificationService;
import java.io.IOException;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;

public class MainController {

    private static final String MY_WISH_LIST = "My wish list";

    @FXML
    private Label pageTitle;

    @FXML
    private StackPane contentHost;

    @FXML
    private SidebarController sidebarController;

    @FXML
    private ConnectionBannerController connectionBannerController;

    @FXML
    private BorderPane shell;

    @FXML
    private Label bellBadge;

    @FXML
    private void initialize() {
        sidebarController.setOnNavigate(this::navigate);
        sidebarController.setOnOpenFriendWishList(this::showFriendWishList);
        sidebarController.selectMyWishList();

        FriendEvents.CHANGES.addListener(new WeakChangeListener<>(onChange));
        FriendEvents.ONLINE.addListener(new WeakChangeListener<>(onOnline));
        onConnection(FriendEvents.ONLINE.get());
        updateBadge();
    }

    private final NotificationService notificationService = new NotificationService();
    private final ChangeListener<Number> onChange = (obs, old, value) -> updateBadge();
    private final ChangeListener<Boolean> onOnline = (obs, old, online) -> onConnection(online);

    private void onConnection(boolean online) {
        shell.setDisable(!online);
        if (online) {
            connectionBannerController.hide();
        } else {
            connectionBannerController.show();
        }
    }

    private void updateBadge() {
        int count = notificationService.countUnreadNotifications();
        bellBadge.setText(count > 9 ? "9+" : String.valueOf(count));
        bellBadge.setVisible(count > 0);
        bellBadge.setManaged(count > 0);
    }

    public void loadContent(Node content) {
        Sound.stopFriendWishlist();
        contentHost.getChildren().setAll(content);
    }

    public ConnectionBannerController getConnectionBanner() {
        return connectionBannerController;
    }

    @FXML
    private void openNotifications() {
        sidebarController.clearSelection();
        pageTitle.setText("Notifications");
        try {
            loadContent(SceneManager.load("fxml/features/notification/notifications.fxml"));
        } catch (IOException ex) {
            throw new IllegalStateException("Could not load Notifications screen", ex);
        }
    }

    private void navigate(String destination) {
        if (MY_WISH_LIST.equals(destination)) {
            showMyWishList();
        } else if ("Find friends".equals(destination)) {
            pageTitle.setText("Find friends");
            try {
                loadContent(SceneManager.load("fxml/features/friends/friends.fxml"));
            } catch (IOException ex) {
                throw new IllegalStateException("Could not load Find friends screen", ex);
            }
        } else if ("Chats".equals(destination)) {
            pageTitle.setText("Chats");
            FXMLLoader loader = load("chat", "chat-tabs");
            loader.<ChatTabsController>getController().showFriends();

        } else if ("Profile".equals(destination)) {
            pageTitle.setText("Profile");
            FXMLLoader loader = load("account", "account");
            loader.<AccountController>getController().setOnAvatarSaved(sidebarController::refreshUser);

        } else {
            showPlaceholder(destination);
        }
    }

    private void showPlaceholder(String title) {
        pageTitle.setText(title);
        loadContent(new StackPane());
    }

    private void showFriendWishList(long friendId, String friendName) {
        pageTitle.setText(friendName + "'s wish list");
        FXMLLoader loader = load("friends", "friend-wishlist");
        FriendWishListController controller = loader.getController();
        controller.setFriend(friendId, friendName);
    }

    private void showMyWishList() {
        pageTitle.setText(MY_WISH_LIST);
        FXMLLoader loader = load("wishlist", "my-wish-list");
        loader.<MyWishListController>getController().setOnAddWish(this::showCatalog);
    }

    private void showCatalog() {
        pageTitle.setText("Choose a gift to wish for");
        FXMLLoader loader = load("catalog", "catalog");
        loader.<CatalogController>getController().setOnBack(this::showMyWishList);
    }

    private FXMLLoader load(String feature, String name) {
        FXMLLoader loader = new FXMLLoader(
                App.class.getResource("fxml/features/" + feature + "/" + name + ".fxml"));
        try {
            Node content = loader.load();
            loadContent(content);
        } catch (IOException ex) {
            throw new IllegalStateException(ex);
        }
        return loader;
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/ClientHandler.java
````java
package com.mycompany.iwishserver;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

import com.mycompany.iwishserver.auth.AuthActions;
import com.mycompany.iwishserver.auth.AuthHandler;
import com.mycompany.iwishserver.friend.FriendHandler;
import com.mycompany.iwishserver.contribution.ContributionHandler;
import com.mycompany.iwishserver.catalog.CatalogHandler;
import com.mycompany.iwishserver.chat.ChatHandler;
import com.mycompany.iwishserver.chat.GiftChatHandler;
import com.mycompany.iwishserver.notification.NotificationHandler;
import com.mycompany.iwishserver.profile.ProfileHandler;
import com.mycompany.iwishserver.wishlist.WishListHandler;

public class ClientHandler implements Runnable {

    private final Socket clientSocket;
    private final Consumer<String> logger;
    private final Consumer<String> onConnect;
    private final Consumer<String> onDisconnect;
    private final Set<Socket> activeClients;
    private final List<RequestHandler> handlers = List.of(
            new AuthHandler(), new FriendHandler(), new ContributionHandler(),
            new WishListHandler(), new CatalogHandler(), new NotificationHandler(),
            new ChatHandler(), new ProfileHandler(), new GiftChatHandler());
    private BufferedWriter out;
    private long userId;

    public void sendLine(String line) throws IOException {
        BufferedWriter writer = out;
        if (writer != null) {
            synchronized (writer) {
                writer.write(line);
                writer.newLine();
                writer.flush();
            }
        }
    }

    @FunctionalInterface
    public interface LoginListener {

        void onLogin(String clientAddress, String displayName, String avatarImage);
    }

    private final LoginListener onLogin;

    public ClientHandler(Socket clientSocket, Consumer<String> logger, Set<Socket> activeClients) {
        this(clientSocket, logger, activeClients, null, null, null);
    }

    public ClientHandler(Socket clientSocket, Consumer<String> logger, Set<Socket> activeClients,
            Consumer<String> onConnect, Consumer<String> onDisconnect) {
        this(clientSocket, logger, activeClients, onConnect, onDisconnect, null);
    }

    public ClientHandler(Socket clientSocket, Consumer<String> logger, Set<Socket> activeClients,
            Consumer<String> onConnect, Consumer<String> onDisconnect, LoginListener onLogin) {
        this.clientSocket = clientSocket;
        this.logger = logger;
        this.activeClients = activeClients;
        this.onConnect = onConnect;
        this.onDisconnect = onDisconnect;
        this.onLogin = onLogin;
    }

    @Override
    public void run() {
        String clientAddress = clientSocket.getInetAddress().getHostAddress() + ":" + clientSocket.getPort();
         if (onConnect != null) {
            onConnect.accept(clientAddress);
        }
        try (Socket socket = clientSocket; BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8)); BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8))) {

            this.out = out;
            boolean listening = false;
            try {
                String line;
                while ((line = in.readLine()) != null) {
                    if (line.startsWith("SUBSCRIBE|")) {
                        this.userId = Long.parseLong(line.split("\\|")[1]);
                        OnlineClients.register(this.userId, this);
                        Notifier.subscribe(this.userId, out);
                        listening = true;
                        Notifier.broadcast("FRIENDS_CHANGED");
                        continue;
                    }
                    String action = line.split("\\|", 2)[0].trim();
                    String response = dispatch(line);
                    notifyLogin(action, response, clientAddress);
                    sendLine(response);
                    if (changedWishList(action, response)) {
                        Notifier.broadcast("WISHLIST_CHANGED");
                    }
                }
            } finally {
                Notifier.unsubscribe(out);
                if (listening) {
                    Notifier.broadcast("FRIENDS_CHANGED");
                }
            }
        } catch (IOException e) {
            // Connection closed or reset
        } finally {
            OnlineClients.unregister(userId, this);
            if (activeClients != null) {
                activeClients.remove(clientSocket);
            }
             if (onDisconnect != null) {
                onDisconnect.accept(clientAddress);
            }
        }
    }

    private void notifyLogin(String action, String response, String clientAddress) {
        if (response == null) {
            return;
        }
        if (!AuthActions.AUTH_LOGIN.equals(action) && !AuthActions.AUTH_REGISTER.equals(action)) {
            return;
        }
        String[] parts = response.split("\\|", -1);
        if (parts.length >= 3 && "OK".equals(parts[0])) {
            try {
                this.userId = Long.parseLong(parts[1]);
                OnlineClients.register(this.userId, this);
            } catch (NumberFormatException ignored) {
            }
            if (onLogin != null) {
                String displayName = parts[2];
                String avatarImage = parts.length > 5 ? parts[5] : "";
                onLogin.onLogin(clientAddress, displayName, avatarImage);
            }
        }
    }

    private boolean changedWishList(String action, String response) {
        switch (action) {
            case "WISH_LIST_SAVE":
            case "WISH_LIST_DELETE":
            case "WISH_ITEM_ADD":
                return response.startsWith("OK");
            case "WISH_ITEM_REMOVE":
            case "CONTRIBUTION_ADD":
                return response.contains("\"ok\":true");
            default:
                return false;
        }
    }

    private String dispatch(String line) {
        String[] parts = line.split("\\|", 2);
        String action = parts[0].trim();
        String payload = parts.length > 1 ? parts[1] : "";
        long userId = 0L;

        if (!action.startsWith("AUTH_")) {
            String[] rest = payload.split("\\|", 2);
            try {
                userId = Long.parseLong(rest[0]);

            } catch (Exception e) {
                return "INVALID_INPUT";
            }
            payload = rest.length > 1 ? rest[1] : "";
        }

        for (RequestHandler handler : handlers) {
            if (handler.supports(action)) {
                return handler.handle(userId, action, payload);
            }
        }
        return "UNKNOWN_ACTION:" + action;
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/feature/wishlist/MyWishListController.java
````java
package com.mycompany.iwishclient.feature.wishlist;

import com.mycompany.common.model.CatalogItemDto;
import com.mycompany.common.ui.ConfirmDialog;
import com.mycompany.iwishclient.feature.catalog.CatalogClientService;
import com.mycompany.iwishclient.feature.catalog.WishCards;
import com.mycompany.iwishclient.friend.FriendEvents;
import com.mycompany.iwishclient.navigation.SceneManager;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

public class MyWishListController {

    private final WishListService service = new WishListService();
    private final CatalogClientService catalogService = new CatalogClientService();
    private WishListService.WishList currentList;
    private List<WishListService.WishItem> items = List.of();

    @FXML
    private VBox createPane, listPane;
    @FXML
    private TextField titleField;
    @FXML
    private Label title, subtitle, errorLabel, feedbackLabel;
    @FXML
    private Button deleteButton, saveButton;
    @FXML
    private FlowPane cards;
    private Runnable onAddWish;

    public void setOnAddWish(Runnable onAddWish) {
        this.onAddWish = onAddWish;
    }

    private final ChangeListener<Number> onChanged = (obs, old, value) -> {
        boolean renaming = currentList != null && createPane.isVisible();
        if (!renaming) {
            load();
        }
    };

    @FXML
    private void initialize() {
        FriendEvents.WISHLIST_CHANGES.addListener(new WeakChangeListener<>(onChanged));
        titleField.textProperty().addListener((obs, oldV, newV) -> hideError());
        load();
    }

    @FXML
    private void addWish() {
        onAddWish.run();
    }

    @FXML
    private void save() {
        hideFeedback();
        String text = titleField.getText().trim();
        if (text.isEmpty()) {
            showError("Please enter a name for your wish list");
            return;
        }
        String result = service.saveList(text);
        if (!result.startsWith("OK|")) {
            showError("Could not save your wish list Restart the client and try again.");
            return;
        }
        hideError();
        titleField.clear();
        load();
    }

    @FXML
    private void rename() {
        hideFeedback();
        titleField.setText(currentList == null ? "" : currentList.title());
        saveButton.setText("Save name");
        show(createPane, true);
        show(listPane, false);
    }

    @FXML
    private void delete() {
        if (!ConfirmDialog.show(deleteButton.getScene().getWindow(),
                "Delete " + currentList.title() + "?",
                "All wishes will be removed and unfinished gifts will be refunded.", "Delete")) {
            return;
        }
        hideFeedback();
        String result = service.deleteList();
        if ("ERROR".equals(result) || "OFFLINE".equals(result)) {
            showFeedback("Could not delete your wish list. Please try again.", true);
            return;
        }
        titleField.clear();
        hideError();
        load();
    }

    private void load() {
        currentList = service.getList();
        items = service.getItems();
        refresh();
    }

    private void refresh() {
        boolean exists = currentList != null;
        show(createPane, !exists);
        show(listPane, exists);
        deleteButton.setText("Delete list");
        saveButton.setText("Create my wish list");
        if (!exists) {
            return;
        }
        title.setText(currentList.title());
        subtitle.setText(items.isEmpty() ? "No wishes yet. Add your first one."
                : "Wishes: " + items.size() + ". Friends can see this list.");
        cards.getChildren().clear();
        for (WishListService.WishItem item : items) {
            Button remove = new Button("Remove");
            remove.getStyleClass().add("button-secondary");
            remove.setOnAction(e -> {
                if (!ConfirmDialog.show(cards.getScene().getWindow(),
                        "Remove " + item.name() + "?", "It will be removed from your wish list.", "Remove")) {
                    return;
                }
                hideFeedback();
                WishListService.RemoveResult result = service.removeItem(item.wishItemId());
                if (!result.ok()) {
                    String message = (result.message() == null || result.message().isBlank())
                            ? "Could not remove this wish. Please try again."
                            : result.message();
                    showFeedback(message, true);
                    return;
                }
                load();
                String message;
                if (result.refundedCount() > 0) {
                    message = "Wish removed. Refunded " + result.refundedCount() + " contribution"
                            + (result.refundedCount() == 1 ? "" : "s")
                            + " (" + formatRefund(result.refundedAmount()) + " EGP).";
                } else {
                    message = "Wish removed.";
                }
                showFeedback(message, false);
            });
            Node footer = remove;
            if (item.remaining().signum() == 0) {
                Label gift = new Label(giftFrom(item.givers()));
                gift.getStyleClass().add("gift-from");
                gift.setWrapText(true);
                Button watch = new Button("▶ See what's inside");
                watch.getStyleClass().add("button-primary");
                watch.setOnAction(e -> openCelebration(item.wishItemId(), item.name()));
                VBox giftBox = new VBox(8, gift, watch);
                VBox.setMargin(giftBox, new Insets(10, 0, 4, 0));
                footer = giftBox;
            }
            CatalogItemDto dto = catalogService.find(item.itemId());
            if (dto == null) {
                dto = new CatalogItemDto(item.itemId(), item.name(), "", item.category(),
                        item.targetPrice(), null);
            }
            cards.getChildren().add(WishCards.card(dto, footer,
                    catalogService.picture(item.itemId())));
        }
    }

    private void openCelebration(long wishItemId, String itemName) {
        try {
            SceneManager.showCelebrationVideo(wishItemId, itemName);
        } catch (IOException ex) {
            showFeedback("Could not open your surprise. Please try again.", true);
        }
    }

    private void show(VBox pane, boolean visible) {
        pane.setVisible(visible);
        pane.setManaged(visible);
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        errorLabel.setManaged(true);
    }

    private void hideError() {
        errorLabel.setVisible(false);
        errorLabel.setManaged(false);
    }

    private void showFeedback(String message, boolean error) {
        feedbackLabel.setText(message);
        feedbackLabel.setStyle(error ? "-fx-text-fill: #d32f2f;" : "-fx-text-fill: #2e7d32;");
        feedbackLabel.setVisible(true);
        feedbackLabel.setManaged(true);
    }

    private void hideFeedback() {
        if (feedbackLabel != null) {
            feedbackLabel.setVisible(false);
            feedbackLabel.setManaged(false);
        }
    }

    private static String formatRefund(BigDecimal amount) {
        BigDecimal safe = amount == null ? BigDecimal.ZERO : amount;
        return safe.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }

    private static String giftFrom(List<String> givers) {
        if (givers.isEmpty()) {
            return "A gift from your friends";
        }
        List<String> names = givers.stream().map(n -> n.strip().split("\\s+")[0]).toList();
        int last = names.size() - 1;
        String joined = last == 0 ? names.get(0)
                : String.join(", ", names.subList(0, last)) + " and " + names.get(last);
        return "A gift from " + joined;
    }
}
````

## File: IWishClient/src/main/java/com/mycompany/iwishclient/friend/FriendWishListController.java
````java
package com.mycompany.iwishclient.friend;

import com.mycompany.iwishclient.audio.Sound;
import com.mycompany.iwishclient.contribution.ContributionResponse;
import com.mycompany.iwishclient.contribution.ContributionService;
import com.mycompany.iwishclient.feature.catalog.CatalogClientService;
import com.mycompany.iwishclient.feature.catalog.WishCards;
import com.mycompany.iwishclient.feature.wishlist.WishListService;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class FriendWishListController {

    private static final double CARD_WIDTH = 280.0;
    private static final double CARD_HEAD_HEIGHT = 104.0;
    private static final double CARD_HEAD_ARC = 32.0;
    private static final double CARD_BAR_WIDTH = 252.0;
    private static final double DIALOG_BAR_WIDTH = 430.0;
    private static final BigDecimal FIFTY = BigDecimal.valueOf(50);
    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);

    @FXML
    private FlowPane wishCards;
    @FXML
    private Label messageLabel;

    /* ---- Chip in dialog ---- */
    @FXML
    private StackPane chipDialogLayer;
    @FXML
    private Label chipDialogIcon;
    @FXML
    private Label chipDialogTitle;
    @FXML
    private Label chipDialogSubtitle;
    @FXML
    private Label chipDialogNotice;

    @FXML
    private HBox chipDialogProgress;
    @FXML
    private Label chipDialogStatus;

    @FXML
    private TextField chipAmountField;
    @FXML
    private Label chipAmountError;

    @FXML
    private Button chipPreset50;
    @FXML
    private Button chipPreset100;
    @FXML
    private Button chipPayRest;
    @FXML
    private Button chipConfirmButton;

    private final WishListService wishListService = new WishListService();
    private final ContributionService contributionService = new ContributionService();
    private final CatalogClientService catalogService = new CatalogClientService();
    private final ChangeListener<Number> onChanged = (obs, old, value) -> {
        if (this.friendId > 0) {
            load();
        }
    };
    private final List<Wish> wishes = new ArrayList<>();
    private Wish activeWish;
    private long friendId;
    private String friendName = "your friend";

    private static final class Wish {

        final long wishItemId;
        final String title;
        final String icon;
        final BigDecimal targetPrice;
        BigDecimal raised;
        BigDecimal remaining;
        final HBox fillBox;
        final Label status;
        final Region bow;
        final Button chipButton;
        final Label mineLabel = new Label();
        BigDecimal mine = BigDecimal.ZERO;

        Wish(long wishItemId, String title, String icon, BigDecimal targetPrice,
                BigDecimal raised, BigDecimal remaining,
                HBox fillBox, Label status, Region bow, Button chipButton) {
            this.wishItemId = wishItemId;
            this.title = title;
            this.icon = icon;
            this.targetPrice = targetPrice == null ? BigDecimal.ZERO : targetPrice;
            this.raised = raised == null ? BigDecimal.ZERO : raised;
            this.remaining = remaining == null ? BigDecimal.ZERO : remaining;
            this.fillBox = fillBox;
            this.status = status;
            this.bow = bow;
            this.chipButton = chipButton;
        }

        boolean isComplete() {
            return remaining.compareTo(BigDecimal.ZERO) <= 0;
        }
    }

    @FXML
    private void initialize() {
        FriendEvents.WISHLIST_CHANGES.addListener(new WeakChangeListener<>(onChanged));
        hideMessage();
        chipAmountField.textProperty().addListener((obs, oldValue, newValue) -> {
            if (newValue != null && !newValue.matches("\\d*(\\.\\d{0,2})?")) {
                chipAmountField.setText(oldValue == null ? "" : oldValue);
                return;
            }
            validateAmount();
        });
    }

    public void setFriend(long friendId, String friendName) {
        this.friendId = friendId;
        this.friendName = (friendName == null || friendName.isBlank()) ? "your friend" : friendName.trim();
        Sound.friendWishlistOpened();
        load();
    }

    private void load() {
        wishes.clear();
        wishCards.getChildren().clear();
        hideMessage();

        WishListService.FriendWishList list = wishListService.getFriendList(friendId);
        if (list == null) {
            showMessage("This friend doesn't have a wish list yet.");
            return;
        }
        if (list.displayName() != null && !list.displayName().isBlank()) {
            this.friendName = list.displayName();
        }

        List<WishListService.WishItem> items = wishListService.getFriendItems(friendId);
        if (items.isEmpty()) {
            showMessage("No wishes on " + this.friendName + "'s list yet.");
            return;
        }
        for (WishListService.WishItem item : items) {
            wishCards.getChildren().add(buildCard(item));
        }
    }

    private VBox buildCard(WishListService.WishItem item) {
        String iconText = iconFor(item.name());

        StackPane head = new StackPane();
        head.getStyleClass().addAll("wish-card-head", headColorFor(item.category()));
        Image picture = catalogService.picture(item.itemId());
        if (picture == null || picture.isError()
                || picture.getWidth() <= 0 || picture.getHeight() <= 0) {
            picture = WishCards.bundledPicture(catalogService.find(item.itemId()));
        }
        if (picture != null) {
            ImageView view = new ImageView(picture);
            WishCards.fill(view, picture, CARD_WIDTH - 2, CARD_HEAD_HEIGHT, CARD_HEAD_ARC);
            head.getChildren().add(view);
        } else {
            Label iconLabel = new Label(iconText);
            iconLabel.getStyleClass().add("wish-card-icon");
            head.getChildren().add(iconLabel);
        }
        head.setMinHeight(CARD_HEAD_HEIGHT);
        head.setPrefHeight(CARD_HEAD_HEIGHT);
        head.setMaxHeight(CARD_HEAD_HEIGHT);

        VBox body = new VBox(7);
        body.getStyleClass().add("wish-card-body");

        Label titleLabel = new Label(item.name());
        titleLabel.getStyleClass().add("wish-card-title");

        Label priceLabel = new Label(formatAmount(item.targetPrice()) + " EGP");
        priceLabel.getStyleClass().add("wish-card-price");

        StackPane progressArea = new StackPane();
        progressArea.setAlignment(Pos.CENTER_LEFT);
        progressArea.setMinHeight(24);
        progressArea.setPrefHeight(24);
        progressArea.setMaxHeight(24);

        Region track = new Region();
        track.getStyleClass().add("progress-track");
        track.setPrefHeight(8);
        track.setMaxHeight(8);
        track.setMaxWidth(Double.MAX_VALUE);

        HBox fillBox = new HBox();
        fillBox.setAlignment(Pos.CENTER_LEFT);
        fillBox.setMaxWidth(Double.MAX_VALUE);
        Region fill = new Region();
        fill.getStyleClass().add("progress-fill");
        fill.setPrefHeight(8);
        fill.setMaxHeight(8);
        HBox.setHgrow(fill, Priority.ALWAYS);
        fillBox.getChildren().add(fill);
        StackPane.setAlignment(fillBox, Pos.CENTER_LEFT);

        Region bow = new Region();
        bow.getStyleClass().addAll("ribbon-bow", "ribbon-bow-track");
        bow.setPrefSize(24, 20);
        bow.setMinSize(24, 20);
        bow.setMaxSize(24, 20);
        StackPane.setAlignment(bow, Pos.CENTER_RIGHT);

        progressArea.getChildren().addAll(track, fillBox, bow);

        Label statusLabel = new Label();
        statusLabel.getStyleClass().add("wish-card-status");

        HBox actions = new HBox(8);
        Button chip = new Button("Chip in");
        chip.getStyleClass().add("button-accent");
        chip.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(chip, Priority.ALWAYS);

        actions.getChildren().add(chip);

        Wish wish = new Wish(
                item.wishItemId(),
                item.name(),
                iconText,
                item.targetPrice(),
                item.raised(),
                item.remaining(),
                fillBox,
                statusLabel,
                bow,
                chip
        );
        wish.mine = item.mine();
        wish.mineLabel.getStyleClass().add("wish-card-mine");
        wishes.add(wish);
        chip.setOnAction(e -> openChipIn(wish));

        body.getChildren().addAll(titleLabel, priceLabel, progressArea, statusLabel, actions);
        VBox card = new VBox(head, body);
        card.getStyleClass().add("wish-card");

        updateWishCard(wish);
        return card;
    }

    private static String headColorFor(String category) {
        if (category == null) {
            return "wish-head-sun";
        }
        return switch (category) {
            case "Electronics" ->
                "wish-head-sky";
            case "Fashion" ->
                "wish-head-pink";
            case "Home" ->
                "wish-head-sun";
            case "Games" ->
                "wish-head-lilac";
            case "Art" ->
                "wish-head-pink";
            default ->
                "wish-head-sun";
        };
    }

    private static String iconFor(String name) {
        if (name == null) {
            return "🎁";
        }
        String lower = name.toLowerCase(Locale.ROOT);
        if (lower.contains("lamp")) {
            return "💡";
        }
        if (lower.contains("camera")) {
            return "📷";
        }
        if (lower.contains("game") || lower.contains("board")) {
            return "🎲";
        }
        if (lower.contains("backpack") || lower.contains("bag")) {
            return "🎒";
        }
        if (lower.contains("headphone")) {
            return "🎧";
        }
        if (lower.contains("keyboard")) {
            return "⌨️";
        }
        if (lower.contains("book") || lower.contains("reader")) {
            return "📖";
        }
        if (lower.contains("watch")) {
            return "⌚";
        }
        if (lower.contains("coffee")) {
            return "☕";
        }
        if (lower.contains("watercolour") || lower.contains("art")) {
            return "🎨";
        }
        return "🎁";
    }

    @FXML
    private void setAmount50() {
        setAmount("50");
    }

    @FXML
    private void setAmount100() {
        setAmount("100");
    }

    @FXML
    private void payRest() {
        if (activeWish != null && activeWish.remaining.compareTo(BigDecimal.ZERO) > 0) {
            setAmount(activeWish.remaining.stripTrailingZeros().toPlainString());
        }
    }

    @FXML
    private void closeChipDialog() {
        chipDialogLayer.setVisible(false);
        chipDialogLayer.setManaged(false);
        activeWish = null;
    }

    @FXML
    private void confirmChipIn() {
        if (activeWish == null || chipConfirmButton.isDisable()) {
            return;
        }
        BigDecimal amount = parseAmount(chipAmountField.getText());
        if (amount.signum() <= 0 || amount.compareTo(activeWish.remaining) > 0) {
            return;
        }

        Wish wish = activeWish;
        ContributionResponse response = contributionService.contribute(wish.wishItemId, amount.toPlainString());

        if (!response.ok()) {
            validateAmount();
            String message = (response.message() == null || response.message().isBlank())
                    ? "Could not send your contribution. Please try again."
                    : response.message();
            load(); // someone else may have paid in the meantime
            showAmountError(message);
            return;
        }
        wish.mine = wish.mine.add(amount);
        wish.raised = response.raised();
        wish.remaining = response.remaining();
        updateWishCard(wish);
        Sound.chipInSent();

        closeChipDialog();
    }

    private void openChipIn(Wish wish) {
        activeWish = wish;
        BigDecimal remaining = wish.remaining;

        chipDialogIcon.setText(wish.icon);
        chipDialogTitle.setText("Chip in for " + wish.title);
        chipDialogSubtitle.setText("For " + friendName + ", " + formatAmount(wish.targetPrice) + " EGP"
                + (wish.mine.signum() > 0 ? "\nYou already paid " + formatAmount(wish.mine) + " EGP" : ""));
        if (chipDialogNotice != null) {
            chipDialogNotice.setText(friendName + " sees nothing until it's fully paid, and never the amounts.");
        }

        updateDialogProgress();

        boolean hasRemaining = remaining.compareTo(BigDecimal.ZERO) > 0;
        boolean has50 = remaining.compareTo(FIFTY) >= 0;
        boolean has100 = remaining.compareTo(HUNDRED) >= 0;

        chipPayRest.setText("Pay the rest: " + formatAmount(remaining));
        chipPayRest.setVisible(hasRemaining);
        chipPayRest.setManaged(hasRemaining);
        chipPreset50.setVisible(has50);
        chipPreset50.setManaged(has50);
        chipPreset100.setVisible(has100);
        chipPreset100.setManaged(has100);

        setAmount(remaining.min(HUNDRED).stripTrailingZeros().toPlainString());
        validateAmount();

        chipDialogLayer.setVisible(true);
        chipDialogLayer.setManaged(true);
        chipAmountField.requestFocus();
        chipAmountField.selectAll();
    }

    private void setAmount(String value) {
        chipAmountField.setText(value);
        chipAmountField.positionCaret(chipAmountField.getText().length());
    }

    private void validateAmount() {
        if (activeWish == null) {
            return;
        }
        String text = chipAmountField.getText() == null ? "" : chipAmountField.getText().trim();
        BigDecimal amount = parseAmount(text);
        boolean tooMuch = amount.compareTo(activeWish.remaining) > 0;
        boolean valid = amount.signum() > 0 && !tooMuch;

        if (tooMuch) {
            showAmountError("Only " + formatAmount(activeWish.remaining)
                    + " EGP is left. Lower the amount to pay the rest.");
        } else {
            hideAmountError();
        }

        chipConfirmButton.setDisable(!valid);
        chipConfirmButton.setText(valid ? "Chip in " + formatAmount(amount) + " EGP" : "Chip in");
    }

    private void showAmountError(String message) {
        chipAmountError.setText(message);
        chipAmountError.setVisible(true);
        chipAmountError.setManaged(true);
        addStyleClass(chipAmountField, "field-error");
    }

    private void hideAmountError() {
        chipAmountError.setVisible(false);
        chipAmountError.setManaged(false);
        chipAmountField.getStyleClass().remove("field-error");
    }

    private void showMessage(String message) {
        if (messageLabel != null) {
            messageLabel.setText(message);
            messageLabel.setVisible(true);
            messageLabel.setManaged(true);
        }
    }

    private void hideMessage() {
        if (messageLabel != null) {
            messageLabel.setVisible(false);
            messageLabel.setManaged(false);
        }
    }

    private void updateDialogProgress() {
        if (activeWish == null) {
            return;
        }
        Wish wish = activeWish;
        double ratio = wish.targetPrice.signum() == 0
                ? 0
                : wish.raised.doubleValue() / wish.targetPrice.doubleValue();
        double width = DIALOG_BAR_WIDTH * Math.max(0, Math.min(1, ratio));
        chipDialogProgress.setPrefWidth(width);
        chipDialogProgress.setMaxWidth(width);
        boolean started = wish.raised.compareTo(BigDecimal.ZERO) > 0;
        chipDialogProgress.setVisible(started);
        chipDialogProgress.setManaged(started);

        if (wish.isComplete()) {
            chipDialogStatus.setText("Paid in full");
        } else if (!started) {
            chipDialogStatus.setText("Be the first to chip in");
        } else {
            chipDialogStatus.setText(formatAmount(wish.raised) + " paid, "
                    + formatAmount(wish.remaining) + " to go");
        }
    }

    private void updateWishCard(Wish wish) {
        double ratio = wish.targetPrice.signum() == 0
                ? 0
                : wish.raised.doubleValue() / wish.targetPrice.doubleValue();
        double width = CARD_BAR_WIDTH * Math.max(0, Math.min(1, ratio));
        wish.fillBox.setPrefWidth(width);
        wish.fillBox.setMaxWidth(width);
        boolean started = wish.raised.compareTo(BigDecimal.ZERO) > 0;
        wish.fillBox.setVisible(started);
        wish.fillBox.setManaged(started);

        if (wish.isComplete()) {
            wish.status.setText("Paid in full");
            addStyleClass(wish.status, "wish-card-status-done");
            addStyleClass(wish.bow, "ribbon-bow-done");
            wish.chipButton.setText("Fully paid");
            wish.chipButton.setDisable(true);
            wish.chipButton.getStyleClass().remove("button-accent");
            addStyleClass(wish.chipButton, "button-secondary");
        } else if (!started) {
            wish.status.setText("Be the first to chip in");
            wish.status.getStyleClass().remove("wish-card-status-done");
            wish.bow.getStyleClass().remove("ribbon-bow-done");
            wish.chipButton.setText("Chip in");
            wish.chipButton.setDisable(false);
        } else {
            wish.status.setText(formatAmount(wish.raised) + " paid, "
                    + formatAmount(wish.remaining) + " to go");
            wish.status.getStyleClass().remove("wish-card-status-done");
            wish.bow.getStyleClass().remove("ribbon-bow-done");
            wish.chipButton.setText("Chip in");
            wish.chipButton.setDisable(false);
        }
        showMine(wish);
    }

    private static void addStyleClass(Node node, String styleClass) {
        if (!node.getStyleClass().contains(styleClass)) {
            node.getStyleClass().add(styleClass);
        }
    }

    private static BigDecimal parseAmount(String text) {
        if (text == null || text.isBlank() || text.equals(".")) {
            return BigDecimal.ZERO;
        }
        try {
            return new BigDecimal(text.trim());
        } catch (NumberFormatException ex) {
            return BigDecimal.ZERO;
        }
    }

    private static String formatAmount(BigDecimal amount) {
        return new DecimalFormat("#,##0.##", DecimalFormatSymbols.getInstance(Locale.US)).format(amount);
    }

    /**
     * Tells me whether I already paid for this wish, and how much.
     */
    private void showMine(Wish wish) {
        boolean paid = wish.mine.signum() > 0;
        wish.mineLabel.setText(paid ? "✓ You paid " + formatAmount(wish.mine) + " EGP" : "");
        wish.mineLabel.setVisible(paid);
        wish.mineLabel.setManaged(paid);
        if (!wish.isComplete()) {
            wish.chipButton.setText(paid ? "Chip in again" : "Chip in");
        }
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/ServerController.java
````java
package com.mycompany.iwishserver;

import com.mycompany.common.ui.ConfirmDialog;
import com.mycompany.common.model.CatalogItemDto;
import com.mycompany.iwishserver.catalog.CatalogPictureService;
import com.mycompany.iwishserver.catalog.CatalogService;
import com.mycompany.iwishserver.db.Database;
import java.io.File;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.util.Duration;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.SVGPath;
import javafx.stage.FileChooser;
import javafx.stage.Window;

public class ServerController {

    private static final int PORT = TcpServer.PORT;
    private static final DateTimeFormatter MINUTES = DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH);
    private static final String PICTURE_HINT = "Click the picture to choose a photo from this computer.";

    @FXML
    private Button startButton;
    @FXML
    private Button stopButton;
    @FXML
    private StackPane problem;
    @FXML
    private Label problemTitle;
    @FXML
    private Button problemButton;

    // Keeps "Starting..." on screen long enough to be seen, even when the attempt fails at once.
    private final PauseTransition retryDelay = new PauseTransition(Duration.seconds(1));
    @FXML
    private Label problemText;
    @FXML
    private TextField searchField;
    @FXML
    private Label catalogMessage;
    @FXML
    private ListView<CatalogItemDto> catalogList;
    @FXML
    private Label catalogEmpty;

    @FXML
    private TextField nameField;
    @FXML
    private Label nameError;
    @FXML
    private TextField descriptionField;
    @FXML
    private ComboBox<String> categoryBox;
    @FXML
    private Label categoryError;
    @FXML
    private TextField priceField;
    @FXML
    private Label priceError;
    @FXML
    private Button pictureButton;
    @FXML
    private SVGPath pictureIcon;
    @FXML
    private ImageView picturePreview;
    @FXML
    private Label pictureText;
    @FXML
    private Button removePictureButton;
    @FXML
    private Label formMessage;
    @FXML
    private Button addButton;
    @FXML
    private VBox onlineBox;
    @FXML
    private ListView<String> activity;

    private boolean running = false;
    private TcpServer tcpServer;
    private final CatalogService catalogService = new CatalogService();
    private final Set<Long> hidden = new HashSet<>();
    private File selectedPicture;

    private record OnlineClient(HBox row, Label nameLabel, ImageView avatarView) {

    }

    private final Map<String, OnlineClient> onlineClients = new ConcurrentHashMap<>();

    // ===== Lifecycle =====
    @FXML
    private void initialize() {
        categoryBox.getItems().setAll("Electronics", "Home", "Games", "Art", "Fashion", "Beauty");
        // the Add button depends on these fields, so it is checked again whenever one changes
        nameField.textProperty().addListener((o, a, b) -> refresh());
        categoryBox.valueProperty().addListener((o, a, b) -> refresh());
        priceField.textProperty().addListener((o, a, b) -> refresh());
        searchField.textProperty().addListener((o, a, b) -> loadCatalog());
        catalogList.setCellFactory(list -> new CatalogCell());

        // these labels take no space while they are empty
        for (Label label : List.of(catalogMessage, nameError, categoryError, priceError, formMessage)) {
            label.managedProperty().bind(label.textProperty().isNotEmpty());
            label.visibleProperty().bind(label.textProperty().isNotEmpty());
        }
        formMessage.getStyleClass().add("field-error");

        Rectangle clip = new Rectangle(120, 80);
        clip.setArcWidth(20);
        clip.setArcHeight(20);
        picturePreview.setClip(clip);
        refresh();
    }

    public void shutdown() {
        if (tcpServer != null) {
            tcpServer.stop();
        }
        Database.stop();
        running = false;
    }

    // ===== Server start / stop =====
    @FXML
    private void onStart() {
        if (running) {
            return;
        }
        clearFormErrors();
        setShown(problem, false);

        tcpServer = new TcpServer(
                PORT,
                message -> Platform.runLater(() -> addActivity(message, false)),
                client -> Platform.runLater(() -> addClient(client)),
                client -> Platform.runLater(() -> removeClient(client)),
                (client, name, avatarImage) -> Platform.runLater(() -> setClientName(client, name, avatarImage)));
        try {
            Database.start();
            tcpServer.start();
            running = true;
            loadCatalog();
        } catch (Exception e) {
            if (tcpServer != null) {
                tcpServer.stop();
            }
            Database.stop();
            running = false;
            String reason = String.valueOf(e.getMessage()).replace(": bind", "");
            showProblem("Server didn't start",
                    "Could not start server on port " + PORT + ": " + reason, "Try again");
            addActivity("Failed to start server on port " + PORT + ": " + reason, true);
        }
        refresh();
    }

    @FXML
    private void onStop() {
        clearFormErrors();
        setShown(problem, false);
        if (tcpServer != null) {
            tcpServer.stop();
        }
        Database.stop();
        running = false;
        onlineBox.getChildren().clear();
        activity.getItems().clear();
        onlineClients.clear();
        refresh();
    }

    private void refresh() {
        clearFixedErrors();
        startButton.setDisable(running);
        stopButton.setDisable(!running);
        setIcon(startButton, "play", 18, running ? "#5d746d" : "#ffffff");
        setIcon(stopButton, "stop", 16, running ? "#d43a33" : "#5d746d");

        boolean canAdd = running && formIsComplete();
        addButton.getStyleClass().remove("form-inactive");
        if (!canAdd) {
            addButton.getStyleClass().add("form-inactive");
        }
        setIcon(addButton, "plus", 18, canAdd ? "#ffffff" : "#5d746d");
    }

    private void setIcon(Button button, String icon, int size, String color) {
        button.setGraphic(Icons.of(icon, size, color));
        button.setGraphicTextGap(8);
    }

    // ===== Add gift form =====
    @FXML
    private void onAdd() {
        formMessage.setText("");
        if (!running) {
            showProblem("Server is stopped", "Start the server before adding a gift", "Start server");
            return;
        }
        if (!validateForm()) {
            return;
        }
        try {
            CatalogItemDto created = catalogService.add(
                    nameField.getText(),
                    descriptionField.getText(),
                    categoryBox.getValue(),
                    priceField.getText(),
                    null);
            try {
                CatalogPictureService.save(created.itemId(), Files.readAllBytes(selectedPicture.toPath()));
            } catch (Exception e) {
                catalogService.delete(created.itemId());
                throw e;
            }
            resetForm();
            loadCatalog();
            Notifier.broadcast("CATALOG_CHANGED");
            addActivity("Added to catalog: " + created.name(), false);
            showAlert(Alert.AlertType.INFORMATION, "Gift added", null,
                    created.name() + " was added to the catalog.");
        } catch (Exception e) {
            formMessage.setText("Could not add item: " + e.getMessage());
            addActivity("Add item failed: " + e.getMessage(), true);
        }
    }

    private void resetForm() {
        nameField.clear();
        descriptionField.clear();
        categoryBox.getSelectionModel().clearSelection();
        priceField.clear();
        clearPicture();
        clearFormErrors();
    }

    @FXML
    private void choosePicture(ActionEvent event) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choose a gift picture");
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg", "*.gif"));
        Window window = catalogList.getScene().getWindow();
        File file = chooser.showOpenDialog(window);
        if (file == null) {
            return;
        }
        if (file.length() > 8L * 1024 * 1024) {
            setPictureError("Picture is too large (max 8 MB).");
            return;
        }
        Image preview = new Image(file.toURI().toString(), 480, 480, true, true);
        if (preview.isError()) {
            setPictureError("Could not read this image file.");
            return;
        }
        formMessage.setText("");
        selectedPicture = file;
        showPicture(preview);
    }

    @FXML
    private void removePicture(ActionEvent event) {
        clearPicture();
    }

    private void clearPicture() {
        selectedPicture = null;
        showPicture(null);
    }

    /**
     * Shows the chosen picture, or the empty tile when image is null.
     */
    private void showPicture(Image image) {
        picturePreview.setImage(image);
        if (image != null) {
            cropPicture(image);
        }
        setShown(pictureIcon, image == null);
        setShown(removePictureButton, image != null);
        setPictureError(null);
        refresh();
    }

    /**
     * Crops from the centre to the tile's 3:2 shape, so nothing is stretched.
     */
    private void cropPicture(Image image) {
        double w = Math.min(image.getWidth(), image.getHeight() * 1.5);
        double h = w / 1.5;
        picturePreview.setViewport(new Rectangle2D(
                (image.getWidth() - w) / 2, (image.getHeight() - h) / 2, w, h));
    }

    // ===== Catalog list actions =====
    private void loadCatalog() {
        if (!Database.isStarted()) {
            catalogList.getItems().clear();
            catalogMessage.setText("");
            catalogEmpty.setText("Start the server to see the catalog.");
            return;
        }
        try {
            String text = searchField.getText();
            List<CatalogItemDto> items = (text == null || text.isBlank())
                    ? catalogService.findAll()
                    : catalogService.search(text);
            hidden.clear();
            hidden.addAll(catalogService.hiddenIds());
            catalogList.getItems().setAll(items);
            catalogList.refresh();
            catalogMessage.setText("");
            catalogEmpty.setText(items.isEmpty() ? "No gift matches your search." : "");
        } catch (Exception e) {
            catalogMessage.setText("Could not load catalog: " + e.getMessage());
            addActivity("Catalog load failed: " + e.getMessage(), true);
        }
    }

    private void confirmDelete(CatalogItemDto item) {
        if (!ConfirmDialog.show(catalogList.getScene().getWindow(),
                "Delete \"" + item.name() + "\"?",
                "It will be removed from the database. This cannot be undone.", "Delete")) {
            return;
        }
        try {
            catalogService.delete(item.itemId());
            Notifier.broadcast("CATALOG_CHANGED");
            addActivity("Item deleted from catalog: " + item.name(), false);
            loadCatalog();
            showAlert(Alert.AlertType.INFORMATION, "Gift deleted", null,
                    item.name() + " was deleted.");
        } catch (Exception e) {
            boolean inWishList = String.valueOf(e.getMessage()).contains("foreign key constraint");
            showAlert(Alert.AlertType.ERROR, "Delete failed", null, inWishList
                    ? "\"" + item.name() + "\" is used in a wish list, so it cannot be deleted. "
                    + "You can hide it instead."
                    : "Could not delete item: " + e.getMessage());
            addActivity("Delete failed: " + e.getMessage(), true);
        }
    }

    private void setHidden(CatalogItemDto item, boolean hide) {
        if (hide && !ConfirmDialog.show(catalogList.getScene().getWindow(),
                "Hide \"" + item.name() + "\"?",
                "Users will not see it in the catalog.", "Hide")) {
            return;
        }
        try {
            catalogService.setHidden(item.itemId(), hide);
            Notifier.broadcast("CATALOG_CHANGED");
            addActivity(item.name() + (hide ? " hidden" : " shown"), false);
            loadCatalog();
            showAlert(Alert.AlertType.INFORMATION, hide ? "Gift hidden" : "Gift shown", null,
                    item.name() + (hide ? " is now hidden from users."
                    : " is visible to users again."));
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Visibility failed", null,
                    "Could not change visibility: " + e.getMessage());
        }
    }

    // ===== Validation and messages =====
    /**
     * Marks each invalid field; returns true when all are valid.
     */
    private boolean validateForm() {
        String nameMsg = nameField.getText().isBlank() ? "Enter a gift name" : null;
        setFieldError(nameField, nameError, nameMsg);
        String categoryMsg = categoryBox.getValue() == null ? "Choose a category" : null;
        setFieldError(categoryBox, categoryError, categoryMsg);
        setPictureError(selectedPicture == null ? "Choose a picture for the gift" : null);
        setFieldError(priceField, priceError, priceProblem());
        return formIsComplete();
    }

    private boolean formIsComplete() {
        return !nameField.getText().isBlank()
                && categoryBox.getValue() != null
                && selectedPicture != null
                && priceProblem() == null;
    }

    private String priceProblem() {
        String text = priceField.getText().trim();
        if (text.isEmpty()) {
            return "Enter a price in EGP.";
        }
        BigDecimal price;
        try {
            price = new BigDecimal(text);
        } catch (NumberFormatException e) {
            return "Price must be a number (e.g. 120 or 120.50).";
        }
        if (price.compareTo(BigDecimal.ZERO) <= 0) {
            return "Price must be greater than zero.";
        }
        if (price.scale() > 2) {
            return "Price can have at most 2 decimal places.";
        }
        if (price.compareTo(new BigDecimal("99999999.99")) > 0) {
            return "Price is too large (max 99999999.99 EGP).";
        }
        return null;
    }

    /**
     * Removes the errors of fields that the user has fixed.
     */
    private void clearFixedErrors() {
        if (!nameField.getText().isBlank()) {
            setFieldError(nameField, nameError, null);
        }
        if (categoryBox.getValue() != null) {
            setFieldError(categoryBox, categoryError, null);
        }
        if (priceProblem() == null) {
            setFieldError(priceField, priceError, null);
        }
    }

    private void clearFormErrors() {
        setFieldError(nameField, nameError, null);
        setFieldError(categoryBox, categoryError, null);
        setFieldError(priceField, priceError, null);
        setPictureError(null);
        formMessage.setText("");
    }

    private void setFieldError(Control field, Label errorLabel, String message) {
        errorLabel.setText(message == null ? "" : message);
        field.getStyleClass().remove("input-invalid");
        if (message != null) {
            field.getStyleClass().add("input-invalid");
        }
    }

    private void setPictureError(String message) {
        pictureButton.getStyleClass().remove("input-invalid");
        pictureText.getStyleClass().remove("picture-text-error");
        if (message != null) {
            pictureButton.getStyleClass().add("input-invalid");
            pictureText.getStyleClass().add("picture-text-error");
            pictureText.setText(message);
        } else {
            pictureText.setText(selectedPicture == null ? PICTURE_HINT : selectedPicture.getName());
        }
    }

    private void showProblem(String title, String message, String action) {
        problemTitle.setText(title);
        problemText.setText(message);
        problemButton.setText(action);
        problemButton.setDisable(false);
        setShown(problem, true);
        problemButton.requestFocus();
    }

    @FXML
    private void retryStart() {
        problemButton.setDisable(true);
        problemButton.setText("Starting...");
        retryDelay.setOnFinished(e -> {
            onStart();
            if (!running) {
                problemText.setText("Still can't start the server on port " + PORT + ".");
            }
        });
        retryDelay.playFromStart();
    }

    @FXML
    private void closeProblem() {
        retryDelay.stop();
        setShown(problem, false);
    }

    private void setShown(Node node, boolean shown) {
        node.setVisible(shown);
        node.setManaged(shown);
    }

    // ===== Alerts and activity log =====
    /**
     * Success and error dialogs, in the same style as the confirmations.
     */
    private void showAlert(Alert.AlertType type, String title, String header, String message) {
        ConfirmDialog.info(catalogList.getScene().getWindow(), title, message);
    }

    private void addActivity(String text, boolean error) {
        String line = LocalTime.now().format(MINUTES) + "  " + text;
        activity.getItems().add(line);
        activity.scrollTo(activity.getItems().size() - 1);
    }

    // ===== Online clients =====
    private void addClient(String clientAddress) {
        ImageView avatar = new ImageView(loadAvatarImage(null));
        avatar.setFitWidth(32);
        avatar.setFitHeight(32);
        avatar.setPreserveRatio(true);
        avatar.setClip(new Circle(16, 16, 16));

        Label nameLabel = new Label("Guest");
        nameLabel.getStyleClass().add("client-name");

        HBox row = new HBox(12, avatar, nameLabel);
        row.setAlignment(Pos.CENTER_LEFT);
        onlineClients.put(clientAddress, new OnlineClient(row, nameLabel, avatar));
    }

    private void removeClient(String clientAddress) {
        OnlineClient client = onlineClients.remove(clientAddress);
        if (client != null) {
            onlineBox.getChildren().remove(client.row());
        }
    }

    private void setClientName(String clientAddress, String displayName, String avatarImage) {
        OnlineClient client = onlineClients.get(clientAddress);
        if (client != null) {
            client.nameLabel().setText(displayName);
            Image img = loadAvatarImage(avatarImage);
            if (img != null) {
                client.avatarView().setImage(img);
            }
            if (!onlineBox.getChildren().contains(client.row())) {
                onlineBox.getChildren().add(client.row());
            }
            addActivity(displayName + " signed in  ", false);
        }
    }

    private Image loadAvatarImage(String avatarImage) {
        String file = (avatarImage == null || avatarImage.isBlank() || "null".equalsIgnoreCase(avatarImage))
                ? "avatar-gift.svg"
                : avatarImage.trim();
        file = file.substring(file.lastIndexOf('/') + 1).replace(".png", ".svg");

        var url = getClass().getResource("images/avatars/" + file);
        if (url == null) {
            url = getClass().getResource("images/avatars/avatar-gift.svg");
        }
        if (url == null) {
            return null;
        }
        var document = new com.github.weisj.jsvg.parser.SVGLoader().load(url);
        if (document == null) {
            return null;
        }

        int size = 128;
        var buffer = new java.awt.image.BufferedImage(size, size, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        var g = buffer.createGraphics();
        g.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING,
                java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
        document.render((java.awt.Component) null, g,
                new com.github.weisj.jsvg.view.ViewBox(0, 0, size, size));
        g.dispose();
        return javafx.embed.swing.SwingFXUtils.toFXImage(buffer, null);
    }

    // ===== Catalog list cell =====
    /**
     * One gift row: name and details, price, Hide/Show and Delete.
     */
    private final class CatalogCell extends ListCell<CatalogItemDto> {

        private final Label name = new Label();
        private final Label details = new Label();
        private final Label price = new Label();
        private final Button toggle = new Button();
        private final Button delete = new Button("Delete");
        private final HBox row;

        CatalogCell() {
            name.getStyleClass().add("strong");
            details.getStyleClass().add("muted");
            price.getStyleClass().add("strong");
            price.setMinWidth(Label.USE_PREF_SIZE);
            toggle.getStyleClass().add("secondary");
            toggle.setMinWidth(84);
            delete.getStyleClass().add("danger");
            delete.setMinWidth(Button.USE_PREF_SIZE);
            toggle.setOnAction(e -> setHidden(getItem(), !hidden.contains(getItem().itemId())));
            delete.setOnAction(e -> confirmDelete(getItem()));

            VBox text = new VBox(2, name, details);
            text.setMinWidth(0);
            HBox.setHgrow(text, Priority.ALWAYS);
            row = new HBox(14, text, price, toggle, delete);
            row.setAlignment(Pos.CENTER_LEFT);
            row.getStyleClass().add("row");
            setPrefWidth(0);
        }

        @Override
        protected void updateItem(CatalogItemDto item, boolean empty) {
            super.updateItem(item, empty);
            if (empty || item == null) {
                setGraphic(null);
                return;
            }
            name.setText(item.name());
            String category = item.category() == null ? "No category" : item.category();

            boolean isHidden = hidden.contains(item.itemId());
            details.setText(isHidden ? "Hidden from users  \u00b7  " + category : category);
            toggle.setText(isHidden ? "Show" : "Hide");
            price.setText(item.price().toPlainString() + " EGP");
            setGraphic(row);
        }
    }
}
````

## File: IWishServer/src/main/java/com/mycompany/iwishserver/wishlist/WishListService.java
````java
package com.mycompany.iwishserver.wishlist;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mycompany.iwishserver.contribution.CancelResult;
import com.mycompany.iwishserver.contribution.ContributionService;
import com.mycompany.iwishserver.db.Database;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class WishListService {

    private final ContributionService contributionService = new ContributionService();

    public String items(long ownerId) {
        String sql = "SELECT wi.wish_item_id, wi.item_id, c.name, c.category, wi.target_price, "
                + "p.raised, p.remaining "
                + "FROM wish_item wi "
                + "JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                + "JOIN catalog_item c ON c.item_id = wi.item_id "
                + "JOIN wish_item_progress p ON p.wish_item_id = wi.wish_item_id "
                + "WHERE wl.owner_id = ? AND wl.is_active = TRUE AND wi.status IN ('ACTIVE', 'COMPLETED') "
                + "ORDER BY wi.wish_item_id";
        StringBuilder result = new StringBuilder();
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, ownerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    if (result.length() > 0) {
                        result.append(';');
                    }
                    result.append(rs.getLong("wish_item_id")).append('|')
                            .append(rs.getLong("item_id")).append('|')
                            .append(escape(rs.getString("name"))).append('|')
                            .append(escape(rs.getString("category"))).append('|')
                            .append(rs.getBigDecimal("target_price").toPlainString()).append('|')
                            .append(rs.getBigDecimal("raised").toPlainString()).append('|')
                            .append(rs.getBigDecimal("remaining").toPlainString());
                    if (rs.getBigDecimal("remaining").signum() == 0) {
                        // "mine" is always 0 for the owner, then the names of the givers
                        result.append("|0|").append(givers(conn, rs.getLong("wish_item_id")));
                    }
                }
            }
            return result.length() == 0 ? "EMPTY" : "OK|" + result;
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load wish items: " + e.getMessage(), e);
        }
    }

//      Names of everyone who paid for this gift, in order of first contribution.
    private List<String> giverNames(Connection conn, long wishItemId) throws SQLException {
        String sql = "SELECT u.display_name FROM contribution co "
                + "JOIN user_app u ON u.user_id = co.contributor_id "
                + "WHERE co.wish_item_id = ? AND co.status = 'ACTIVE' "
                + "GROUP BY u.user_id, u.display_name ORDER BY MIN(co.contribution_id)";
        List<String> names = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, wishItemId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String name = rs.getString(1);
                    names.add(name == null ? "" : name.trim());
                }
            }
        }
        return names;
    }

    // Names of everyone who paid for this gift, tab separated, for the protocol.
    private String givers(Connection conn, long wishItemId) throws SQLException {
        List<String> escaped = new ArrayList<>();
        for (String name : giverNames(conn, wishItemId)) {
            escaped.add(escape(name).replace("\t", " "));
        }
        return String.join("\t", escaped);
    }

    /** Celebration details for the owner of a fully funded wish item. */
    public String celebration(long userId, long wishItemId) {
        if (userId <= 0) {
            return celebrationError("UNAUTHENTICATED", "Sign in first.");
        }
        if (wishItemId <= 0) {
            return celebrationError("VALIDATION", "wishItemId must be a positive number.");
        }
        String sql = "SELECT wl.owner_id, wi.status, ci.name "
                + "FROM wish_item wi "
                + "JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                + "JOIN catalog_item ci ON ci.item_id = wi.item_id "
                + "WHERE wi.wish_item_id = ?";
        try (Connection conn = Database.getConnection()) {
            long ownerId;
            String status;
            String itemName;
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, wishItemId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        return celebrationError("NOT_FOUND", "This gift could not be found.");
                    }
                    ownerId = rs.getLong("owner_id");
                    status = rs.getString("status");
                    itemName = rs.getString("name");
                }
            }
            if (ownerId != userId) {
                return celebrationError("FORBIDDEN", "Only the owner of this wish can open its celebration.");
            }
            if (!"COMPLETED".equals(status)) {
                return celebrationError("CONFLICT", "This gift is not fully funded yet.");
            }
            JsonArray givers = new JsonArray();
            for (String name : giverNames(conn, wishItemId)) {
                if (!name.isBlank()) {
                    givers.add(name);
                }
            }
            JsonObject out = new JsonObject();
            out.addProperty("ok", true);
            out.addProperty("wishItemId", wishItemId);
            out.addProperty("itemName", itemName == null ? "" : itemName);
            out.add("givers", givers);
            return out.toString();
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load celebration: " + e.getMessage(), e);
        }
    }

    private static String celebrationError(String errorCode, String message) {
        JsonObject out = new JsonObject();
        out.addProperty("ok", false);
        out.addProperty("errorCode", errorCode);
        out.addProperty("message", message);
        return out.toString();
    }

    public String addItem(long ownerId, long itemId) {
        if (itemId <= 0) {
            return "INVALID_INPUT";
        }
        try (Connection conn = Database.getConnection()) {
            long listId = activeListId(conn, ownerId);
            if (listId == 0L) {
                return "NO_LIST";
            }
            BigDecimal price;
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT price, is_hidden FROM catalog_item WHERE item_id = ?")) {
                ps.setLong(1, itemId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next() || rs.getBoolean("is_hidden")) {
                        return "NOT_FOUND";
                    }
                    price = rs.getBigDecimal("price");
                }
            }
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT wish_item_id FROM wish_item "
                    + "WHERE wish_list_id = ? AND item_id = ? AND status = 'ACTIVE'")) {
                ps.setLong(1, listId);
                ps.setLong(2, itemId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return "ALREADY_ADDED";
                    }
                }
            }
            String sql = "INSERT INTO wish_item (wish_list_id, item_id, target_price, status) "
                    + "VALUES (?, ?, ?, 'ACTIVE')";
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setLong(1, listId);
                ps.setLong(2, itemId);
                ps.setBigDecimal(3, price);
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    long wishItemId = keys.next() ? keys.getLong(1) : 0L;
                    return "OK|" + wishItemId + "|" + itemId + "|" + price.toPlainString();
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not add wish item: " + e.getMessage(), e);
        }
    }

    public CancelResult removeItem(long ownerId, long wishItemId) {
        CancelResult result = contributionService.cancelWishItem(ownerId, wishItemId);
        if (!result.ok()) {
            return result;
        }
        try (Connection conn = Database.getConnection()) {
            conn.setAutoCommit(false);
            try {
                purgeItem(conn, wishItemId);
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not remove wish item: " + e.getMessage(), e);
        }
        return result;
    }

    public String get(long ownerId) {
        String sql = "SELECT wish_list_id, title FROM wish_list WHERE owner_id = ? AND is_active = TRUE";
        try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, ownerId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return "NONE";
                }
                return "OK|" + rs.getLong("wish_list_id") + "|" + rs.getString("title");
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load wish list: " + e.getMessage(), e);
        }
    }

    public String save(long ownerId, String title) {
        if (title == null || title.isBlank() || title.trim().length() > 80) {
            return "INVALID_INPUT";
        }
        String cleanTitle = title.trim();
        try (Connection conn = Database.getConnection()) {
            long id = 0L;
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT wish_list_id FROM wish_list WHERE owner_id = ?")) {
                ps.setLong(1, ownerId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        id = rs.getLong(1);
                    }
                }
            }
            if (id == 0L) {
                try (PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO wish_list (owner_id, title, is_active) VALUES (?, ?, TRUE)",
                        Statement.RETURN_GENERATED_KEYS)) {
                    ps.setLong(1, ownerId);
                    ps.setString(2, cleanTitle);
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        id = keys.next() ? keys.getLong(1) : 0L;
                    }
                }
            } else {
                try (PreparedStatement ps = conn.prepareStatement(
                        "UPDATE wish_list SET title = ?, is_active = TRUE WHERE wish_list_id = ?")) {
                    ps.setString(1, cleanTitle);
                    ps.setLong(2, id);
                    ps.executeUpdate();
                }
            }
            return "OK|" + id + "|" + cleanTitle;
        } catch (SQLException e) {
            throw new IllegalStateException("Could not save wish list: " + e.getMessage(), e);
        }
    }

    public String delete(long ownerId) {
        String select = "SELECT wi.wish_item_id, wi.status FROM wish_item wi "
                + "JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                + "WHERE wl.owner_id = ?";
        try (Connection conn = Database.getConnection()) {
            List<Long> allIds = new ArrayList<>();
            List<Long> activeIds = new ArrayList<>();
            try (PreparedStatement ps = conn.prepareStatement(select)) {
                ps.setLong(1, ownerId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        allIds.add(rs.getLong("wish_item_id"));
                        if ("ACTIVE".equals(rs.getString("status"))) {
                            activeIds.add(rs.getLong("wish_item_id"));
                        }
                    }
                }
            }
            for (long wishItemId : activeIds) {
                if (!contributionService.cancelWishItem(ownerId, wishItemId).ok()) {
                    return "ERROR";
                }
            }
            conn.setAutoCommit(false);
            try {
                for (long wishItemId : allIds) {
                    purgeItem(conn, wishItemId);
                }
                int deleted;
                try (PreparedStatement ps = conn.prepareStatement(
                        "DELETE FROM wish_list WHERE owner_id = ?")) {
                    ps.setLong(1, ownerId);
                    deleted = ps.executeUpdate();
                }
                conn.commit();
                return deleted > 0 ? "OK" : "NONE";
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not delete wish list: " + e.getMessage(), e);
        }
    }

    private void purgeItem(Connection conn, long wishItemId) throws SQLException {
        String[] statements = {
            "DELETE FROM contribution WHERE wish_item_id = ?",
            "UPDATE notification SET wish_item_id = NULL WHERE wish_item_id = ?",
            "DELETE FROM message WHERE conversation_id IN "
            + "(SELECT conversation_id FROM conversation WHERE wish_item_id = ?)",
            "DELETE FROM conversation_member WHERE conversation_id IN "
            + "(SELECT conversation_id FROM conversation WHERE wish_item_id = ?)",
            "DELETE FROM conversation WHERE wish_item_id = ?",
            "DELETE FROM wish_item WHERE wish_item_id = ?"
        };
        for (String sql : statements) {
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, wishItemId);
                ps.executeUpdate();
            }
        }
    }

    private boolean areFriends(Connection conn, long userId, long otherUserId) throws SQLException {
        String sql = "SELECT 1 FROM friendship WHERE status = 'ACCEPTED' "
                + "AND ((user_low_id = ? AND user_high_id = ?) "
                + "OR  (user_low_id = ? AND user_high_id = ?))";
        long low = Math.min(userId, otherUserId);
        long high = Math.max(userId, otherUserId);
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, low);
            ps.setLong(2, high);
            ps.setLong(3, low);
            ps.setLong(4, high);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public String friendList(long userId, long friendUserId) {
        if (friendUserId <= 0 || friendUserId == userId) {
            return "INVALID_INPUT";
        }
        String sql = "SELECT wl.title, u.display_name FROM wish_list wl "
                + "JOIN user_app u ON u.user_id = wl.owner_id "
                + "WHERE wl.owner_id = ? AND wl.is_active = TRUE";
        try (Connection conn = Database.getConnection()) {
            if (!areFriends(conn, userId, friendUserId)) {
                return "NOT_FRIEND";
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, friendUserId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        return "NONE";
                    }
                    return "OK|" + friendUserId + "|" + escape(rs.getString("display_name"))
                            + "|" + escape(rs.getString("title"));
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load friend wish list: " + e.getMessage(), e);
        }
    }

    public String friendItems(long userId, long friendUserId) {
        if (friendUserId <= 0 || friendUserId == userId) {
            return "INVALID_INPUT";
        }
        String sql = "SELECT wi.wish_item_id, wi.item_id, c.name, c.category, wi.target_price, "
                + "p.raised, p.remaining, "
                + "(SELECT COALESCE(SUM(co.amount), 0) FROM contribution co "
                + "WHERE co.wish_item_id = wi.wish_item_id AND co.contributor_id = ? "
                + "AND co.status = 'ACTIVE') AS mine "
                + "FROM wish_item wi "
                + "JOIN wish_list wl ON wl.wish_list_id = wi.wish_list_id "
                + "JOIN catalog_item c ON c.item_id = wi.item_id "
                + "JOIN wish_item_progress p ON p.wish_item_id = wi.wish_item_id "
                + "WHERE wl.owner_id = ? AND wl.is_active = TRUE AND wi.status IN ('ACTIVE', 'COMPLETED') " + "ORDER BY wi.wish_item_id";
        try (Connection conn = Database.getConnection()) {
            if (!areFriends(conn, userId, friendUserId)) {
                return "NOT_FRIEND";
            }
            StringBuilder result = new StringBuilder();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setLong(1, userId);
                ps.setLong(2, friendUserId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        if (result.length() > 0) {
                            result.append(';');
                        }
                        result.append(rs.getLong("wish_item_id")).append('|')
                                .append(rs.getLong("item_id")).append('|')
                                .append(escape(rs.getString("name"))).append('|')
                                .append(escape(rs.getString("category"))).append('|')
                                .append(rs.getBigDecimal("target_price").toPlainString()).append('|')
                                .append(rs.getBigDecimal("raised").toPlainString()).append('|')
                                .append(rs.getBigDecimal("remaining").toPlainString()).append('|')
                                .append(rs.getBigDecimal("mine").toPlainString());
                    }
                }
            }
            return result.length() == 0 ? "EMPTY" : "OK|" + result;
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load friend wish items: " + e.getMessage(), e);
        }
    }

    private long activeListId(Connection conn, long ownerId) throws SQLException {
        String sql = "SELECT wish_list_id FROM wish_list WHERE owner_id = ? AND is_active = TRUE";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, ownerId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0L;
            }
        }
    }

    private String escape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("|", " ").replace(";", " ")
                .replace("\r", " ").replace("\n", " ").trim();
    }
}
````

## File: IWishClient/src/main/resources/com/mycompany/iwishclient/css/style.css
````css
/*
 * Tokens from the i-Wish desktop Figma file.
 * ink #16312c, canvas #eef5f1, mint #dcefe6, paper #ffffff,
 * line #d3e1db, primary #0e6b57, primary-dark #0a4f40,
 * ribbon #d43a33, ribbon-dark #a82a25, sun #ffc53d,
 * muted #546b65, wrap-pink #f8cfd8, wrap-sun #ffe08f, wrap-sky #c4e2f5,
 * night #232046, night-panel #312d5e, night-bubble #47418a,
 * night-text #f4f2ff, night-muted #bdb8e3.
 */

@font-face {
    font-family: "Rubik";
    src: url("../fonts/Rubik-Regular.ttf");
}

@font-face {
    font-family: "Rubik Medium";
    src: url("../fonts/Rubik-Medium.ttf");
}

@font-face {
    font-family: "Baloo Bhaijaan 2";
    src: url("../fonts/BalooBhaijaan2-Bold.ttf");
}

@font-face {
    font-family: "Baloo Bhaijaan 2 SemiBold";
    src: url("../fonts/BalooBhaijaan2-SemiBold.ttf");
}

@font-face {
    font-family: "Baloo Bhaijaan 2 ExtraBold";
    src: url("../fonts/BalooBhaijaan2-ExtraBold.ttf");
}

.root {
    -fx-font-family: "Rubik", "Segoe UI", sans-serif;
    -fx-font-size: 15px;
    -fx-background-color: #eef5f1;
}

.label {
    -fx-text-fill: #16312c;
    -fx-font-family: "Rubik";
}

.app-shell {
    -fx-background-color: #eef5f1;
}

.heading {
    -fx-font-family: "Baloo Bhaijaan 2";
    -fx-font-size: 30px;
    -fx-text-fill: #16312c;
}

.heading-small {
    -fx-font-family: "Baloo Bhaijaan 2 SemiBold";
    -fx-font-size: 21px;
    -fx-text-fill: #16312c;
}

.button-primary {
    -fx-background-color: #0e6b57;
    -fx-background-insets: 0;
    -fx-background-radius: 10;
    -fx-border-color: transparent;
    -fx-text-fill: white;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 15px;
    -fx-pref-height: 44;
    -fx-min-height: 44;
    -fx-padding: 11 20 11 20;
    -fx-cursor: hand;
}

.button-primary:hover {
    -fx-background-color: #0a4f40;
}

.button-secondary {
    -fx-background-color: white;
    -fx-background-insets: 0;
    -fx-background-radius: 10;
    -fx-border-color: #d3e1db;
    -fx-border-radius: 10;
    -fx-border-width: 1;
    -fx-text-fill: #16312c;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 15px;
    -fx-pref-height: 44;
    -fx-min-height: 44;
    -fx-padding: 11 20 11 20;
    -fx-cursor: hand;
}

.button-secondary:hover {
    -fx-background-color: #eef5f1;
}

.button-danger {
    -fx-background-color: white;
    -fx-background-insets: 0;
    -fx-background-radius: 10;
    -fx-border-color: #d43a33;
    -fx-border-radius: 10;
    -fx-border-width: 1;
    -fx-text-fill: #d43a33;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 15px;
    -fx-pref-height: 44;
    -fx-min-height: 44;
    -fx-padding: 11 20 11 20;
    -fx-cursor: hand;
}

.button-danger:hover {
    -fx-border-color: #a82a25;
    -fx-text-fill: #a82a25;
}

.button-accent {
    -fx-background-color: #d43a33;
    -fx-background-insets: 0;
    -fx-background-radius: 10;
    -fx-border-color: transparent;
    -fx-text-fill: white;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 15px;
    -fx-pref-height: 44;
    -fx-min-height: 44;
    -fx-padding: 11 20 11 20;
    -fx-cursor: hand;
}

.button-accent:hover {
    -fx-background-color: #a82a25;
}

.card {
    -fx-background-color: white;
    -fx-background-radius: 16;
    -fx-border-color: #d3e1db;
    -fx-border-radius: 16;
    -fx-border-width: 1;
    -fx-padding: 16;
}

.badge {
    -fx-background-color: #d43a33;
    -fx-background-radius: 10;
    -fx-text-fill: white;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 13px;
    -fx-padding: 1 6 1 6;
    -fx-alignment: center;
}

.secret-surface {
    -fx-background-color: #232046;
    -fx-background-radius: 16;
}

.secret-surface .label {
    -fx-text-fill: #f4f2ff;
}

.sidebar {
    -fx-background-color: white;
    -fx-pref-width: 264;
    -fx-min-width: 264;
    -fx-max-width: 264;
    -fx-padding: 20 16 20 16;
    -fx-spacing: 4;
}

.logo {
    -fx-spacing: 8;
    -fx-alignment: center-left;
}

.logo-space {
    -fx-min-height: 12;
    -fx-pref-height: 12;
    -fx-max-height: 12;
}

.logo-word {
    -fx-font-family: "Baloo Bhaijaan 2";
    -fx-font-size: 30px;
    -fx-text-fill: #16312c;
}

.nav-list {
    -fx-spacing: 4;
}

.nav-item {
    -fx-background-color: transparent;
    -fx-background-insets: 0;
    -fx-background-radius: 10;
    -fx-border-width: 0;
    -fx-text-fill: #16312c;
    -fx-font-family: "Rubik";
    -fx-font-size: 15px;
    -fx-alignment: center-left;
    -fx-content-display: left;
    -fx-padding: 10;
    -fx-min-height: 44;
    -fx-pref-height: 44;
    -fx-max-height: 44;
    -fx-graphic-text-gap: 12;
    -fx-cursor: hand;
}

.nav-item:hover {
    -fx-background-color: #eef5f1;
}

.nav-item-selected,
.nav-item-selected:hover {
    -fx-background-color: #dcefe6;
    -fx-font-family: "Rubik Medium";
}

.sidebar-section {
    -fx-spacing: 4;
}

.section-label {
    -fx-text-fill: #546b65;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 13px;
    -fx-padding: 16 10 16 10;
}

.empty-hint {
    -fx-text-fill: #546b65;
    -fx-font-family: "Rubik";
    -fx-font-size: 13px;
    -fx-padding: 0 10 0 10;
}

.user-area {
    -fx-background-color: #eef5f1;
    -fx-background-radius: 10;
    -fx-spacing: 10;
    -fx-padding: 10;
    -fx-cursor: hand;
    -fx-alignment: center-left;
}

.user-area:hover {
    -fx-background-color: #dcefe6;
}

.user-area-selected,
.user-area-selected:hover {
    -fx-background-color: #dcefe6;
}

.avatar {
    -fx-background-color: #f8cfd8;
    -fx-background-radius: 16;
    -fx-min-width: 32;
    -fx-min-height: 32;
    -fx-pref-width: 32;
    -fx-pref-height: 32;
    -fx-max-width: 32;
    -fx-max-height: 32;
}

.user-name {
    -fx-text-fill: #16312c;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 15px;
}

.profile-trigger {
    -fx-cursor: hand;
}

.icon-button {
    -fx-background-color: transparent;
    -fx-background-insets: 0;
    -fx-background-radius: 10;
    -fx-border-width: 0;
    -fx-padding: 7;
    -fx-alignment: center;
    -fx-min-width: 32;
    -fx-min-height: 32;
    -fx-pref-width: 32;
    -fx-pref-height: 32;
    -fx-max-width: 32;
    -fx-max-height: 32;
    -fx-content-display: graphic-only;
    -fx-cursor: hand;
}

.icon-button:hover {
    -fx-background-color: #dcefe6;
}

.content-area,
.content-column {
    -fx-background-color: #eef5f1;
}

.content-column {
    -fx-padding: 32 40 40 40;
    -fx-spacing: 28;
}

.top-bar {
    -fx-alignment: center-left;
    -fx-spacing: 12;
    -fx-min-height: 44;
}

.connection-banner {
    -fx-background-color: #ffc53d;
    -fx-background-radius: 12;
    -fx-padding: 12 18 12 18;
    -fx-spacing: 12;
    -fx-alignment: center-left;
}

.banner-text {
    -fx-text-fill: #16312c;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 15px;
}

.bell-button {
    -fx-background-color: white;
    -fx-background-insets: 0;
    -fx-background-radius: 22;
    -fx-border-color: #d3e1db;
    -fx-border-radius: 22;
    -fx-border-width: 1;
    -fx-min-width: 44;
    -fx-min-height: 44;
    -fx-pref-width: 44;
    -fx-pref-height: 44;
    -fx-max-width: 44;
    -fx-max-height: 44;
    -fx-padding: 0;
    -fx-content-display: graphic-only;
    -fx-cursor: hand;
}

.bell-button:hover {
    -fx-background-color: #eef5f1;
}

.bell-badge {
    -fx-translate-x: 5;
    -fx-translate-y: -5;
    -fx-min-width: 20;
    -fx-min-height: 20;
    -fx-max-height: 20;
    -fx-padding: 0 4 0 4;
    -fx-font-size: 11px;
    -fx-background-radius: 10;
    -fx-border-color: white;
    -fx-border-width: 2;
    -fx-border-radius: 10;
}

.display {
    -fx-font-family: "Baloo Bhaijaan 2 ExtraBold";
    -fx-font-size: 44px;
    -fx-text-fill: white;
    -fx-text-alignment: center;
    -fx-alignment: center;
    -fx-wrap-text: true;
}

.auth-screen {
    -fx-background-color: white;
}

.welcome-panel {
    -fx-background-color: #0e6b57;
    -fx-alignment: center;
    -fx-spacing: 40;
    -fx-padding: 56;
    -fx-pref-width: 520;
    -fx-min-width: 520;
    -fx-max-width: 520;
}

.gift {
    -fx-pref-width: 300;
    -fx-pref-height: 330;
    -fx-min-width: 300;
    -fx-min-height: 330;
    -fx-max-width: 300;
    -fx-max-height: 330;
}

.gift-box {
    -fx-background-color: #ffc53d;
    -fx-background-radius: 14;
    -fx-min-width: 260;
    -fx-min-height: 190;
    -fx-pref-width: 260;
    -fx-pref-height: 190;
    -fx-max-width: 260;
    -fx-max-height: 190;
}

.gift-ribbon {
    -fx-background-color: #d43a33;
    -fx-min-width: 40;
    -fx-min-height: 190;
    -fx-pref-width: 40;
    -fx-pref-height: 190;
    -fx-max-width: 40;
    -fx-max-height: 190;
}

.gift-lid {
    -fx-background-color: #ffe08f;
    -fx-background-radius: 12;
    -fx-min-width: 300;
    -fx-min-height: 62;
    -fx-pref-width: 300;
    -fx-pref-height: 62;
    -fx-max-width: 300;
    -fx-max-height: 62;
}

.gift-lid-ribbon {
    -fx-background-color: #d43a33;
    -fx-min-width: 40;
    -fx-min-height: 62;
    -fx-pref-width: 40;
    -fx-pref-height: 62;
    -fx-max-width: 40;
    -fx-max-height: 62;
}

.auth-scroll {
    -fx-background-color: white;
    -fx-background: white;
    -fx-border-width: 0;
    -fx-padding: 0;
}

.auth-scroll > .viewport {
    -fx-background-color: white;
}

.auth-form-area {
    -fx-background-color: white;
    -fx-alignment: center;
    -fx-padding: 32 40 32 40;
}

.auth-form {
    -fx-spacing: 20;
    -fx-alignment: top-left;
    -fx-pref-width: 380;
    -fx-max-width: 380;
}

.auth-form-tight {
    -fx-spacing: 18;
}

.field {
    -fx-spacing: 4;
}

.field-label {
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 13px;
    -fx-text-fill: #16312c;
}

.text-field,
.password-field {
    -fx-background-color: white;
    -fx-background-insets: 0;
    -fx-background-radius: 10;
    -fx-border-color: #d3e1db;
    -fx-border-radius: 10;
    -fx-border-width: 1;
    -fx-pref-height: 46;
    -fx-min-height: 46;
    -fx-font-family: "Rubik";
    -fx-font-size: 15px;
    -fx-text-fill: #16312c;
    -fx-prompt-text-fill: #546b65;
    -fx-padding: 11 14 11 14;
    -fx-focus-color: transparent;
    -fx-faint-focus-color: transparent;
    -fx-highlight-fill: #dcefe6;
    -fx-highlight-text-fill: #16312c;
}

.text-field:focused,
.password-field:focused {
    -fx-border-color: #0e6b57;
    -fx-border-width: 2;
}

.text-field.field-error,
.text-field.field-error:focused,
.password-field.field-error,
.password-field.field-error:focused {
    -fx-border-color: #d43a33;
    -fx-border-width: 2;
}

.field-help {
    -fx-font-family: "Rubik";
    -fx-font-size: 13px;
    -fx-text-fill: #546b65;
}

.field-help-error {
    -fx-text-fill: #d43a33;
}

.link-row {
    -fx-spacing: 6;
    -fx-alignment: center-left;
}

.link-muted {
    -fx-text-fill: #546b65;
    -fx-font-family: "Rubik";
    -fx-font-size: 15px;
}

.link-action {
    -fx-text-fill: #0e6b57;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 15px;
    -fx-cursor: hand;
}

.muted {
    -fx-text-fill: #546b65;
    -fx-font-family: "Rubik";
    -fx-font-size: 13px;
}

.server-card {
    -fx-background-color: #eef5f1;
    -fx-background-radius: 10;
    -fx-padding: 10 14 10 14;
    -fx-spacing: 10;
    -fx-alignment: center-left;
}

.server-host {
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 15px;
    -fx-text-fill: #16312c;
}

.avatar-row {
    -fx-spacing: 8;
    -fx-alignment: center-left;
}

.avatar-choice {
    -fx-background-color: transparent;
    -fx-background-insets: 0;
    -fx-background-radius: 22;
    -fx-border-color: transparent;
    -fx-border-radius: 22;
    -fx-border-width: 2;
    -fx-min-width: 44;
    -fx-min-height: 44;
    -fx-pref-width: 44;
    -fx-pref-height: 44;
    -fx-max-width: 44;
    -fx-max-height: 44;
    -fx-padding: 2;
    -fx-cursor: hand;
}

.avatar-choice:selected {
    -fx-background-color: transparent;
    -fx-border-color: #0e6b57;
}

.avatar-check {
    -fx-alignment: center;
    -fx-mouse-transparent: true;
}

.avatar-check-badge {
    -fx-background-color: #0e6b57;
    -fx-background-radius: 9;
    -fx-border-color: white;
    -fx-border-radius: 9;
    -fx-border-width: 2;
    -fx-min-width: 18;
    -fx-min-height: 18;
    -fx-pref-width: 18;
    -fx-pref-height: 18;
    -fx-max-width: 18;
    -fx-max-height: 18;
}

.button,
.toggle-button {
    -fx-focus-color: transparent;
    -fx-faint-focus-color: transparent;
    -fx-cursor: hand;
}

.small {
    -fx-font-family: "Rubik";
    -fx-font-size: 13px;
    -fx-text-fill: #546b65;
}

.small-strong {
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 13px;
    -fx-text-fill: #16312c;
}

.body-strong {
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 15px;
    -fx-text-fill: #16312c;
}

.text-primary {
    -fx-text-fill: #0e6b57;
}

.text-ribbon {
    -fx-text-fill: #d43a33;
}

.surface-paper {
    -fx-background-color: white;
    -fx-background-radius: 16;
}

.surface-canvas {
    -fx-background-color: #eef5f1;
    -fx-background-radius: 16;
}

.surface-mint {
    -fx-background-color: #dcefe6;
    -fx-background-radius: 16;
}

.surface-sun {
    -fx-background-color: #ffc53d;
    -fx-background-radius: 16;
}

.surface-wrap-sun {
    -fx-background-color: #ffe08f;
}

.surface-wrap-pink {
    -fx-background-color: #f8cfd8;
}

.surface-wrap-sky {
    -fx-background-color: #c4e2f5;
}

/* The picture tile follows the rounded top of the card it sits in. */
.gift-picture {
    -fx-background-radius: 15 15 0 0;
}

/* Scrolls normally, but the bar itself is invisible. */
.hidden-scroll, .hidden-scroll > .viewport {
    -fx-background-color: transparent;
    -fx-background: transparent;
    -fx-background-insets: 0;
    -fx-padding: 0;
    -fx-border-width: 0;
}
.hidden-scroll .scroll-bar {
    -fx-opacity: 0;
    -fx-pref-width: 0;
    -fx-pref-height: 0;
    -fx-min-width: 0;
    -fx-max-width: 0;
    -fx-min-height: 0;
    -fx-max-height: 0;
    -fx-padding: 0;
    -fx-border-width: 0;
}
.hidden-scroll .scroll-bar .increment-button,
.hidden-scroll .scroll-bar .decrement-button,
.hidden-scroll .scroll-bar .increment-arrow,
.hidden-scroll .scroll-bar .decrement-arrow {
    -fx-pref-width: 0;
    -fx-pref-height: 0;
    -fx-padding: 0;
    -fx-shape: "";
}

.surface-night {
    -fx-background-color: #232046;
    -fx-background-radius: 16;
}

.surface-night-panel {
    -fx-background-color: #312d5e;
    -fx-background-radius: 16;
}

.surface-night-bubble {
    -fx-background-color: #47418a;
    -fx-background-radius: 16;
}

.surface-night .label,
.surface-night-panel .label,
.surface-night-bubble .label {
    -fx-text-fill: #f4f2ff;
}

.text-night-muted {
    -fx-text-fill: #bdb8e3;
}

.friend-item {
    -fx-background-color: transparent;
    -fx-background-radius: 10;
    -fx-alignment: center-left;
    -fx-spacing: 12;
    -fx-padding: 10;
    -fx-min-height: 44;
    -fx-pref-height: 44;
    -fx-cursor: hand;
}

.friend-item:hover {
    -fx-background-color: #eef5f1;
}

.progress-track {
    -fx-background-color: #d3e1db;
    -fx-background-radius: 4;
    -fx-pref-height: 8;
    -fx-min-height: 8;
    -fx-max-height: 8;
}

.progress-fill {
    -fx-background-color: #d43a33;
    -fx-background-radius: 4;
    -fx-pref-height: 8;
    -fx-min-height: 8;
    -fx-max-height: 8;
}

.dialog {
    -fx-background-color: white;
    -fx-background-radius: 16;
    -fx-border-color: #d3e1db;
    -fx-border-radius: 16;
    -fx-border-width: 1;
    -fx-padding: 24;
}

.scrim {
    -fx-background-color: rgba(22, 49, 44, 0.45);
}

.placeholder {
    -fx-alignment: center;
}

.auth-scroll .scroll-bar:vertical {
    -fx-background-color: transparent;
    -fx-pref-width: 8;
}

.auth-scroll .scroll-bar:vertical .thumb {
    -fx-background-color: #d3e1db;
    -fx-background-radius: 4;
}

.auth-scroll .scroll-bar:horizontal,
.auth-scroll .corner {
    -fx-background-color: transparent;
    -fx-pref-height: 0;
}

.friend-item-selected,
.friend-item-selected:hover {
    -fx-background-color: #dcefe6;
}

.muted-body {
    -fx-text-fill: #546b65;
    -fx-font-family: "Rubik";
    -fx-font-size: 15px;
}

.page-scroll,
.page-scroll > .viewport {
    -fx-background-color: transparent;
    -fx-background: transparent;
    -fx-border-width: 0;
    -fx-padding: 0;
}

.tab-pill,
.tab-pill-selected {
    -fx-background-radius: 20;
    -fx-border-radius: 20;
    -fx-border-width: 1;
    -fx-padding: 6 16;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 13px;
    -fx-cursor: hand;
}

.wish-card {
    -fx-background-color: white;
    -fx-background-radius: 16;
    -fx-border-color: #d3e1db;
    -fx-border-radius: 16;
    -fx-border-width: 1;
    -fx-padding: 0;
    -fx-min-width: 280;
    -fx-pref-width: 280;
    -fx-max-width: 280;
}

.person-card {
    -fx-background-color: white;
    -fx-background-radius: 16;
    -fx-border-color: #d3e1db;
    -fx-border-radius: 16;
    -fx-border-width: 1;
    -fx-padding: 12 16;
    -fx-spacing: 12;
    -fx-alignment: center-left;
}
.wish-card-head {
    -fx-background-radius: 16 16 0 0;
    -fx-min-height: 104;
    -fx-pref-height: 104;
    -fx-max-height: 104;
}

.wish-card-mine {
    -fx-background-color: #e3f4ea;
    -fx-text-fill: #1f6b42;
    -fx-background-radius: 999;
    -fx-padding: 3 10;
    -fx-font-size: 12px;
    -fx-font-weight: bold;
}

.wish-head-sun {
    -fx-background-color: #ffe08f;
}

.wish-head-sky {
    -fx-background-color: #c4e2f5;
}

.wish-head-lilac {
    -fx-background-color: #e3d5f8;
}

.wish-head-pink {
    -fx-background-color: #f8cfd8;
}

.wish-card-body {
    -fx-padding: 14 14 16 14;
    -fx-spacing: 7;
}

.wish-card-icon {
    -fx-font-size: 34px;
    -fx-text-fill: #16312c;
}

.wish-card-title {
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 16px;
    -fx-text-fill: #16312c;
}

.wish-card-price {
    -fx-font-family: "Rubik";
    -fx-font-size: 13px;
    -fx-text-fill: #546b65;
}

.wish-card-status {
    -fx-font-family: "Rubik";
    -fx-font-size: 12.5px;
    -fx-text-fill: #546b65;
}

.wish-card-status-done {
    -fx-text-fill: #d43a33;
    -fx-font-family: "Rubik Medium";
}

.gift-from {
    -fx-text-fill: #0e5746;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 14px;
}
.ribbon-bow {
    -fx-shape: "M13 11L7 22L11 21L13 23.5L15 12L13 11Z M15 11L21 22L17 21L15 23.5L13 12L15 11Z M14 10C10.5 2 1.5 0 1 6.5C0.5 13 9.5 16 14 10Z M14 10C17.5 2 26.5 0 27 6.5C27.5 13 18.5 16 14 10Z M11 9C11 8.17157 11.6716 7.5 12.5 7.5H15.5C16.3284 7.5 17 8.17157 17 9V11.5C17 12.3284 16.3284 13 15.5 13H12.5C11.6716 13 11 12.3284 11 11.5V9Z";
    -fx-scale-shape: true;
}

.ribbon-bow-track {
    -fx-background-color: #d3e1db;
}

.ribbon-bow-done {
    -fx-background-color: #d43a33;
}


/* ===== Chip in dialog ===== */

.chip-dialog {
    -fx-spacing: 14;
    -fx-effect: dropshadow(gaussian, rgba(22, 49, 44, 0.20), 24, 0, 0, 8);
}

.chip-dialog-icon {
    -fx-background-color: #ffe08f;
    -fx-background-radius: 12;
}

.chip-dialog-icon-glyph {
    -fx-font-size: 20px;
}

.chip-dialog-title {
    -fx-font-family: "Baloo Bhaijaan 2 SemiBold";
    -fx-font-size: 18px;
    -fx-text-fill: #16312c;
}

.chip-dialog-subtitle {
    -fx-font-family: "Rubik";
    -fx-font-size: 13px;
    -fx-text-fill: #546b65;
}

.dialog-close {
    -fx-background-color: transparent;
    -fx-background-insets: 0;
    -fx-border-color: transparent;
    -fx-padding: 4 8;
    -fx-font-size: 16px;
    -fx-text-fill: #546b65;
    -fx-cursor: hand;
}

.dialog-close:hover {
    -fx-text-fill: #16312c;
}

.chip-amount-error {
    -fx-font-family: "Rubik";
    -fx-font-size: 12.5px;
    -fx-text-fill: #d43a33;
}

.chip-preset {
    -fx-background-color: #dcefe6;
    -fx-background-insets: 0;
    -fx-background-radius: 10;
    -fx-border-color: transparent;
    -fx-text-fill: #16312c;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 13px;
    -fx-padding: 9 14;
    -fx-cursor: hand;
}

.chip-preset:hover {
    -fx-background-color: #c9e6d8;
}

.chip-notice {
    -fx-background-color: #eef5f1;
    -fx-background-radius: 10;
    -fx-padding: 10 12;
}

.chip-notice-icon {
    -fx-font-size: 13px;
}

.chip-notice-text {
    -fx-font-family: "Rubik";
    -fx-font-size: 12.5px;
    -fx-text-fill: #546b65;
}

/* ===== Celebration video ===== */

.celebration-screen {
    -fx-background-color: #fff2ce;
}

.celebration-confetti {
    -fx-background-radius: 2;
}

.confetti-ribbon {
    -fx-background-color: #d43a33;
}

.confetti-sun {
    -fx-background-color: #ffc53d;
}

.confetti-primary {
    -fx-background-color: #0e6b57;
}

.confetti-lilac {
    -fx-background-color: #dcd1f6;
}

.confetti-pink {
    -fx-background-color: #f8cfd8;
}

.confetti-sky {
    -fx-background-color: #c4e2f5;
}

.celebration-title {
    -fx-font-family: "Baloo Bhaijaan 2 ExtraBold";
    -fx-font-size: 44px;
    -fx-text-fill: #16312c;
    -fx-text-alignment: center;
}

.celebration-subtitle {
    -fx-font-family: "Baloo Bhaijaan 2 SemiBold";
    -fx-font-size: 21px;
    -fx-text-fill: #546b65;
    -fx-text-alignment: center;
}

.celebration-video {
    -fx-background-color: #0e6b57;
    -fx-background-radius: 20;
    -fx-min-width: 640;
    -fx-pref-width: 640;
    -fx-max-width: 640;
    -fx-min-height: 360;
    -fx-pref-height: 360;
    -fx-max-height: 360;
}

.celebration-gift-box {
    -fx-background-color: #ffc53d;
    -fx-background-radius: 12;
    -fx-min-width: 210;
    -fx-pref-width: 210;
    -fx-max-width: 210;
    -fx-min-height: 190;
    -fx-pref-height: 190;
    -fx-max-height: 190;
}

.celebration-gift-ribbon {
    -fx-background-color: #d43a33;
    -fx-min-width: 32;
    -fx-pref-width: 32;
    -fx-max-width: 32;
    -fx-min-height: 190;
    -fx-pref-height: 190;
    -fx-max-height: 190;
}

.celebration-gift-lid {
    -fx-background-color: #ffe08f;
    -fx-background-radius: 10;
    -fx-min-width: 240;
    -fx-pref-width: 240;
    -fx-max-width: 240;
    -fx-min-height: 50;
    -fx-pref-height: 50;
    -fx-max-height: 50;
}

.celebration-gift-lid-ribbon {
    -fx-background-color: #d43a33;
    -fx-min-width: 32;
    -fx-pref-width: 32;
    -fx-max-width: 32;
    -fx-min-height: 50;
    -fx-pref-height: 50;
    -fx-max-height: 50;
}

.celebration-play-button {
    -fx-background-color: white;
    -fx-background-insets: 0;
    -fx-background-radius: 38;
    -fx-border-width: 0;
    -fx-min-width: 76;
    -fx-pref-width: 76;
    -fx-max-width: 76;
    -fx-min-height: 76;
    -fx-pref-height: 76;
    -fx-max-height: 76;
    -fx-padding: 0;
    -fx-content-display: graphic-only;
    -fx-cursor: hand;
}

.celebration-play-button:hover {
    -fx-background-color: #eef5f1;
}

.celebration-video-time {
    -fx-background-color: #16312c;
    -fx-background-radius: 12;
    -fx-padding: 4 10 4 10;
    -fx-text-fill: white;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 13px;
}
.person-name {
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 15px;
    -fx-text-fill: #16312c;
}

.person-sub {
    -fx-text-fill: #546b65;
    -fx-font-family: "Rubik";
    -fx-font-size: 13px;
}

.notice,
.notice-unread {
    -fx-background-color: white;
    -fx-background-insets: 0;
    -fx-background-radius: 14;
    -fx-border-color: #d3e1db;
    -fx-border-radius: 14;
    -fx-padding: 14 18 14 18;
    -fx-alignment: center-left;
}

.notice-unread {
    -fx-background-color: #fff2ce;
    -fx-border-color: #ffc53d;
}

.notice-icon {
    -fx-background-color: #eef5f1;
    -fx-background-radius: 22;
    -fx-min-width: 44;
    -fx-min-height: 44;
    -fx-max-width: 44;
    -fx-max-height: 44;
    -fx-alignment: center;
}

.notice-unread .notice-icon {
    -fx-background-color: #ffc53d;
}

.tab,
.tab-selected {
    -fx-background-color: white;
    -fx-background-insets: 0;
    -fx-background-radius: 19;
    -fx-border-color: #d3e1db;
    -fx-border-radius: 19;
    -fx-text-fill: #16312c;
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 15px;
    -fx-padding: 8 18 8 18;
}

.tab-selected {
    -fx-background-color: #16312c;
    -fx-border-color: #16312c;
    -fx-text-fill: white;
}

.bubble {
    -fx-padding: 10 14 10 14;
    -fx-background-color: white;
    -fx-background-radius: 4 16 16 16;
}

.bubble-author {
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 13px;
    -fx-text-fill: #546b65;
}

.bubble-text {
    -fx-font-size: 15px;
}

.bubble-time {
    -fx-font-size: 13px;
    -fx-text-fill: #546b65;
}

.bubble-mine {
    -fx-background-color: #0e6b57;
    -fx-background-radius: 16 4 16 16;
}

.bubble-mine .label {
    -fx-text-fill: white;
}

.bubble-mine .bubble-author,
.bubble-mine .bubble-time {
    -fx-text-fill: #dcefe6;
}

.night,
.night .page-scroll {
    -fx-background-color: #232046;
}

.night .label {
    -fx-text-fill: #f4f2ff;
}

.night .muted-body,
.night .text-night-muted,
.night .bubble-author,
.night .bubble-time {
    -fx-text-fill: #bdb8e3;
}

.night .bubble {
    -fx-background-color: #312d5e;
}

.night .bubble-mine {
    -fx-background-color: #47418a;
}

.night .text-field {
    -fx-background-color: #312d5e;
    -fx-border-color: #47418a;
    -fx-text-fill: #f4f2ff;
    -fx-prompt-text-fill: #bdb8e3;
}

.night .text-field:focused {
    -fx-border-color: #bdb8e3;
}

.night-lock {
    -fx-background-color: #312d5e;
    -fx-background-radius: 22;
    -fx-min-width: 44;
    -fx-min-height: 44;
    -fx-max-width: 44;
    -fx-max-height: 44;
}

.card-roomy {
    -fx-padding: 36 40 36 40;
}

.avatar-choice-large {
    -fx-background-color: transparent;
    -fx-background-insets: 0;
    -fx-border-color: transparent;
    -fx-border-radius: 44;
    -fx-background-radius: 44;
    -fx-border-width: 3;
    -fx-padding: 4;
}
.avatar-choice-large:selected {
    -fx-border-color: #0e6b57;
}

.profile-preview {
    -fx-background-color: #eef5f1;
    -fx-background-radius: 85;
    -fx-min-width: 170;
    -fx-min-height: 170;
    -fx-pref-width: 170;
    -fx-pref-height: 170;
    -fx-max-width: 170;
    -fx-max-height: 170;
}

.profile-preview .image-view {
    -fx-effect: dropshadow(gaussian, rgba(22, 49, 44, 0.12), 8, 0, 0, 2);
}

.profile-info-value {
    -fx-background-color: #f6faf8;
    -fx-background-radius: 10;
    -fx-border-color: #d3e1db;
    -fx-border-radius: 10;
    -fx-border-width: 1;
    -fx-min-height: 46;
    -fx-padding: 11 14 11 14;
    -fx-font-family: "Rubik";
    -fx-font-size: 15px;
    -fx-text-fill: #16312c;
}

.page-scroll .scroll-bar:vertical {
    -fx-background-color: transparent;
    -fx-pref-width: 8;
}
.page-scroll .scroll-bar:vertical .track {
    -fx-background-color: transparent;
}
.page-scroll .scroll-bar:vertical .thumb {
    -fx-background-color: #a9bfb6;
    -fx-background-radius: 4;
}
.page-scroll .scroll-bar .increment-button,
.page-scroll .scroll-bar .decrement-button {
    -fx-padding: 0;
    -fx-pref-height: 0;
}
.page-scroll .scroll-bar .increment-arrow,
.page-scroll .scroll-bar .decrement-arrow {
    -fx-padding: 0;
    -fx-shape: "";
}

.friend-tabs > .tab-header-area {
    -fx-padding: 0;
}
.friend-tabs > .tab-header-area > .tab-header-background {
    -fx-background-color: transparent;
}
.friend-tabs .tab {
    -fx-background-color: transparent;
    -fx-background-radius: 10;
    -fx-padding: 8 18 8 18;
    -fx-cursor: hand;
}
.friend-tabs .tab:selected {
    -fx-background-color: #dcefe6;
}
.friend-tabs .tab .focus-indicator {
    -fx-border-color: transparent;
}
.friend-page {
    -fx-padding: 16 0 0 0;
}
.chat-list {
    -fx-background-color: white;
    -fx-background-radius: 14;
    -fx-border-color: #d3e1db;
    -fx-border-radius: 14;
    -fx-padding: 6;
}
.chat-list .list-cell {
    -fx-background-color: transparent;
    -fx-padding: 2 0 2 0;
}
.chat-row,
.chat-row-selected {
    -fx-padding: 8 10 8 10;
    -fx-background-radius: 10;
    -fx-cursor: hand;
}
.chat-row:hover {
    -fx-background-color: #eef5f1;
}
.chat-row-selected,
.chat-row-selected:hover {
    -fx-background-color: #dcefe6;
}
.chat-name {
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 18px;
}
.chat-row-unread {
    -fx-padding: 8 10 8 10;
    -fx-background-radius: 10;
    -fx-cursor: hand;
    -fx-background-color: #fff2ce;
}
.chat-friend {
    -fx-font-family: "Rubik Medium";
}
.chat-preview,
.chat-time {
    -fx-font-size: 12px;
    -fx-text-fill: #546b65;
}
.chat-row-unread .chat-preview {
    -fx-text-fill: #16312c;
    -fx-font-family: "Rubik Medium";
}
.chat-count {
    -fx-min-width: 20;
    -fx-min-height: 20;
    -fx-alignment: center;
    -fx-padding: 0 5 0 5;
    -fx-font-size: 11px;
    -fx-text-fill: white;
    -fx-background-color: #d43a33;
    -fx-background-radius: 10;
}

.chat-panel {
    -fx-background-color: white;
    -fx-background-radius: 16;
    -fx-border-color: #d3e1db;
    -fx-border-radius: 16;
    -fx-padding: 14;
}
.chat-side .chat-list {
    -fx-background-color: transparent;
    -fx-border-color: transparent;
    -fx-padding: 0;
}
.chat-header {
    -fx-border-color: transparent transparent #d3e1db transparent;
    -fx-padding: 0 4 12 4;
}
.chat-messages {
    -fx-padding: 4 12 4 4;
}
.chat-messages .bubble {
    -fx-background-color: #eef5f1;
}
.chat-messages .bubble-mine {
    -fx-background-color: #0e6b57;
}
.chat-messages .bubble-time {
    -fx-font-size: 11px;
}
.chat-messages .chat-day {
    -fx-background-color: #fff2ce;
    -fx-background-radius: 10;
    -fx-padding: 3 12 3 12;
    -fx-font-size: 12px;
    -fx-text-fill: #546b65;
}
.chat-composer .text-field {
    -fx-background-color: #eef5f1;
    -fx-background-radius: 23;
    -fx-border-radius: 23;
    -fx-padding: 11 18 11 18;
}
.chat-composer .button-primary {
    -fx-background-radius: 23;
}

.chat-empty-icon {
    -fx-background-color: #dcefe6;
    -fx-background-radius: 40;
    -fx-min-width: 80;
    -fx-min-height: 80;
}
.chat-row,
.chat-row-selected,
.chat-row-unread {
    -fx-min-height: 58;
}
.chat-composer .button-primary:disabled {
    -fx-opacity: 0.55;
}
.chat-composer .text-field:focused {
    -fx-background-color: white;
}

.gift-night {
    -fx-background-color: #232046;
    -fx-background-radius: 16;
    -fx-padding: 16;
}
.night .chat-composer .text-field {
    -fx-background-color: #312d5e;
    -fx-border-color: #47418a;
}
.gift-row,
.gift-row-selected {
    -fx-padding: 10;
    -fx-min-height: 58;
    -fx-background-radius: 10;
    -fx-cursor: hand;
}
.gift-row:hover {
    -fx-background-color: #eef5f1;
}
.gift-row-selected {
    -fx-background-color: #e3d5f8;
}
.gift-chat-item {
    -fx-font-size: 13px;
}
.night .button-accent:disabled {
    -fx-opacity: 0.7;
}

.status-dot {
    -fx-min-width: 10;
    -fx-min-height: 10;
    -fx-max-width: 10;
    -fx-max-height: 10;
    -fx-background-radius: 5;
    -fx-border-color: white;
    -fx-border-width: 1.5;
    -fx-border-radius: 5;
}
.status-online {
    -fx-background-color: #2e9e5b;
}
.status-offline {
    -fx-background-color: #d43a33;
}
.night .chat-messages .bubble {
    -fx-background-color: #312d5e;
}
.night .chat-messages .bubble-mine {
    -fx-background-color: #47418a;
}

.offline-overlay {
    -fx-background-color: rgba(22, 49, 44, 0.72);
}
.offline-card {
    -fx-background-color: white;
    -fx-background-radius: 20;
    -fx-padding: 36 36 24 36;
    -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.25), 30, 0, 0, 10);
}
.offline-icon {
    -fx-background-color: #ffc53d;
    -fx-background-radius: 999;
    -fx-min-width: 68;
    -fx-min-height: 68;
    -fx-max-height: 68;
}
.offline-title {
    -fx-font-family: "Baloo Bhaijaan 2";
    -fx-font-size: 24px;
}
.offline-text {
    -fx-text-fill: #5c6f68;
}
.offline-hint {
    -fx-text-fill: #5c6f68;
    -fx-font-size: 12px;
}
.chat-list .scroll-bar:vertical {
    -fx-background-color: transparent;
    -fx-pref-width: 8;
    -fx-padding: 4 0 4 0;
}
.chat-list .scroll-bar:horizontal {
    -fx-pref-height: 0;
    -fx-opacity: 0;
}
.chat-list .scroll-bar .track,
.chat-list .corner {
    -fx-background-color: transparent;
}
.chat-list .scroll-bar .thumb {
    -fx-background-color: #c5d8d0;
    -fx-background-radius: 4;
    -fx-background-insets: 0 1 0 1;
}
.chat-list .scroll-bar .thumb:hover {
    -fx-background-color: #a9bfb6;
}
.chat-list .scroll-bar .increment-button,
.chat-list .scroll-bar .decrement-button,
.chat-list .scroll-bar .increment-arrow,
.chat-list .scroll-bar .decrement-arrow {
    -fx-padding: 0;
    -fx-pref-height: 0;
    -fx-shape: "";
}

.notif-section {
    -fx-font-family: "Rubik Medium";
    -fx-font-size: 13px;
    -fx-text-fill: #546b65;
    -fx-padding: 8 0 0 4;
}
.notif {
    -fx-background-color: white;
    -fx-background-radius: 14;
    -fx-border-color: #d3e1db;
    -fx-border-radius: 14;
    -fx-padding: 14 12 14 16;
    -fx-alignment: top-left;
}
.notif:hover {
    -fx-effect: dropshadow(gaussian, rgba(22, 49, 44, 0.10), 14, 0, 0, 4);
}
.notif-new {
    -fx-background-color: #fffbf0;
    -fx-border-color: #ffc53d;
}
.notif-icon {
    -fx-background-color: #dcefe6;
    -fx-background-radius: 22;
    -fx-min-width: 44;
    -fx-min-height: 44;
    -fx-max-width: 44;
    -fx-max-height: 44;
}
.notif-friend-accepted {
    -fx-background-color: #0e6b57;
}
.notif-gift-funded {
    -fx-background-color: #f8cfd8;
}
.notif-gift-received {
    -fx-background-color: #ffe08f;
}
.notif-gift-contributed {
    -fx-background-color: #dcefe6;
}
.notif-contribution-refunded {
    -fx-background-color: #c4e2f5;
}
.notif-dot {
    -fx-background-color: #d43a33;
    -fx-background-radius: 4;
    -fx-min-width: 8;
    -fx-min-height: 8;
    -fx-max-width: 8;
    -fx-max-height: 8;
}
.notif-body {
    -fx-text-fill: #546b65;
    -fx-font-size: 14px;
}
.notif-time {
    -fx-text-fill: #7d918b;
    -fx-font-size: 12px;
    -fx-padding: 3 0 0 0;
}
.notif-actions {
    -fx-padding: 8 0 0 0;
}
.notif-actions .notif-action {
    -fx-font-size: 13px;
    -fx-min-height: 34;
    -fx-pref-height: 34;
    -fx-padding: 6 18;
}
.notif-delete {
    -fx-background-color: transparent;
    -fx-background-radius: 14;
    -fx-text-fill: #7d918b;
    -fx-font-size: 12px;
    -fx-min-width: 28;
    -fx-min-height: 28;
    -fx-padding: 0;
    -fx-cursor: hand;
}
.notif-delete:hover {
    -fx-background-color: #fbe3e1;
    -fx-text-fill: #d43a33;
}
````
