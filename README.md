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
