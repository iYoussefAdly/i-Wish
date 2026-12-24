# i-Wish

i-Wish is a Java 21 desktop wishlist and gift-funding application built with JavaFX, MySQL, and a custom TCP protocol. Users create wish lists, add gifts from a catalog, share lists with friends, chip in on friends' wishes, chat, and receive notifications when gifts are funded, completed, or refunded.

## Modules

| Module | Description |
| --- | --- |
| `Common` | Shared models (`User`, `Avatar`, `CatalogItemDto`) |
| `IWishServer` | Server Manager (JavaFX) + TCP server on port `5005`; MySQL access through HikariCP |
| `IWishClient` | JavaFX desktop client |
| `db` | Database schema and catalog/avatar seed scripts |

## Prerequisites

- JDK 21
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

For a headless server, run `com.mycompany.iwishserver.TcpServer` from the IDE (or with the project classpath). It starts the database pool, listens on port `5005`, and stops when you press Enter.

### Client

```bash
mvn -pl IWishClient javafx:run
```

The client connects to `127.0.0.1 : 5005` by default. To use another server address:

```bash
IWISH_HOST=192.168.1.20 IWISH_PORT=5005 mvn -pl IWishClient javafx:run
```

You can also set `-Diwish.host=... -Diwish.port=...` as JVM options, or use the **Change** button next to the server address on the sign-in screen to update it for the current run.

## 4. Features

- **Accounts:** register and sign in with an avatar.
- **Profile:** open it from the user area at the bottom of the sidebar, choose an avatar, and save it; the sidebar updates immediately.
- **Wish list & catalog:** create a wish list, browse/search the catalog, and add gifts. Wish cards show gift images.
- **Friends:** search users, send/accept friend requests, and open a friend's wish list.
- **Chip in:** contribute to a friend's wish. When a wish is completed, the owner and contributors are notified.
- **Refunds:** removing a wish with active contributions cancels it, refunds contributors, and sends refund notifications.
- **Chats & notifications:** direct chat with friends plus unread badges and a notifications badge/panel.

## 5. Wire protocol overview

- Requests are single UTF-8 lines.
- Authenticated actions: `ACTION|userId|payload`
- Auth actions: `AUTH_ACTION|payload` (for example `AUTH_LOGIN|email|password`)
- Responses are single lines; most are plain text and newer actions return JSON.
- `CATALOG_LIST` returns rows formatted as `itemId|name|description|category|price|hasPicture|imagePath`.
- `PROFILE_UPDATE_AVATAR|userId|{"avatar":"lion"}` updates the avatar and returns `{"ok":true,"avatarId":8,"avatarName":"Lion","avatarImage":"avatar-lion.png"}` or `{"ok":false,"errorCode":"...","message":"..."}`.
- Error codes used by newer actions include `VALIDATION`, `UNAUTHENTICATED`, `INVALID_CREDENTIALS`, `NOT_FOUND`, `CONFLICT`, `AMOUNT_EXCEEDS_REMAINING`, and `INTERNAL`.

## 6. Project layout

```
Common/        shared model classes
IWishServer/   server GUI, TCP server, handlers, services, SQL access
IWishClient/   JavaFX client (FXML, controllers, CSS, images)
db/            schema and seed scripts
```
