<div align="center">

# i-Wish

**A desktop wish list and group gifting application**

Create a wish list, share it with friends, and fund gifts together.

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![JavaFX](https://img.shields.io/badge/JavaFX-21-blue)
![MySQL](https://img.shields.io/badge/MySQL-8%2B-4479A1)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36)
[![Ask DeepWiki](https://deepwiki.com/badge.svg)](https://deepwiki.com/iYoussefAdly/i-Wish)

<p><a href="#screenshots">Screenshots</a> · <a href="#features">Features</a> · <a href="#system-architecture">Architecture</a> · <a href="#database-design">Database</a> · <a href="#setup-and-run">Setup</a> · <a href="#contributors">Contributors</a></p>

</div>

## Table of Contents

- [Screenshots](#screenshots)
- [Overview](#overview)
- [Features](#features)
- [System Architecture](#system-architecture)
- [Database Design](#database-design)
- [Repository Structure](#repository-structure)
- [Setup and Run](#setup-and-run)
- [Contributors](#contributors)

## Screenshots

_Click a group to open it._

<details open>
<summary><b>Sign in and wish list</b></summary>
<br>

| Sign in | My wish list |
| --- | --- |
| <img src="docs/screenshots/sign-in.png" alt="Sign in" width="100%"> | <img src="docs/screenshots/my-wish-list.png" alt="My wish list" width="100%"> |

</details>

<details>
<summary><b>Catalog and friend's wish list</b></summary>
<br>

| Gift catalog | Friend's wish list |
| --- | --- |
| <img src="docs/screenshots/catalog.png" alt="Gift catalog" width="100%"> | <img src="docs/screenshots/friend-wish-list.png" alt="Friend's wish list" width="100%"> |

</details>

<details>
<summary><b>Friends and notifications</b></summary>
<br>

| Friends and requests | Notifications |
| --- | --- |
| <img src="docs/screenshots/friends.png" alt="Friends and requests" width="100%"> | <img src="docs/screenshots/notifications.png" alt="Notifications" width="100%"> |

</details>

<details>
<summary><b>Chats</b></summary>
<br>

| Direct chat | Secret gift chat |
| --- | --- |
| <img src="docs/screenshots/chat.png" alt="Direct chat" width="100%"> | <img src="docs/screenshots/secret-gift-chat.png" alt="Secret gift chat" width="100%"> |

</details>

<details>
<summary><b>Server Manager</b></summary>
<br>

<img src="docs/screenshots/server-catalog.png" alt="Server Manager catalog" width="70%">

</details>

<p align="right"><a href="#i-wish">↑ Back to top</a></p>

## Overview

i-Wish is a desktop application for wish lists and group gifting. Each user builds a wish list from a shared gift catalog. Friends can see the list and pay part of a gift until its full price is reached, and can plan the surprise in a chat that the owner cannot see.

The system has two programs: a JavaFX client used by people, and a server with a management window that owns the MySQL database.

<p align="right"><a href="#i-wish">↑ Back to top</a></p>

## Features

| Area | What you can do |
| --- | --- |
| **Accounts** | Register, sign in, and choose an avatar. |
| **Wish list** | Create a list and add gifts from the catalog, each with a picture and a fixed price. |
| **Friends** | Search for people, send, accept or decline requests, remove friends, and see who is online. |
| **Group gifting** | Pay part of a friend's wish. The wish is completed when the full price is reached. |
| **Refunds** | Contributions are refunded when a funded wish is cancelled or two people stop being friends. |
| **Chat** | Chat with friends, and plan surprises in a secret gift chat that the wish owner cannot see. |
| **Notifications** | Friend requests, new contributions, funded gifts, and refunds. |
| **Celebration** | The owner of a completed gift can open a celebration video. |
| **Live updates** | The server pushes changes to open clients, so screens refresh without polling. |
| **Server Manager** | Start and stop the server, manage the catalog, and see who is online. |

<p align="right"><a href="#i-wish">↑ Back to top</a></p>

## System Architecture

<a href="docs/architecture-diagram.jpg">
  <img src="docs/architecture-diagram.jpg" alt="i-Wish component diagram: client, transport, server and MySQL" width="100%">
</a>

_Component diagram generated with [GitDiagram](https://gitdiagram.com/iyoussefadly/i-wish). Click the image to enlarge it. For a guided tour of the code, see [DeepWiki](https://deepwiki.com/iYoussefAdly/i-Wish)._

```mermaid
flowchart LR
    A[JavaFX client] -- "requests over TCP :5005" --> S[i-Wish server]
    S -- "live events" --> A
    S -- "JDBC (HikariCP)" --> D[(MySQL)]
```

The clients never access the database directly. Every operation goes through the server.

<details>
<summary><b>Modules</b></summary>
<br>

| Module | Description |
| --- | --- |
| `Common` | Shared models (`User`, `Avatar`, `CatalogItemDto`) |
| `IWishServer` | Server Manager (JavaFX) + TCP server on port `5005`; MySQL access through HikariCP |
| `IWishClient` | JavaFX desktop client |
| `db` | Database schema and catalog/avatar seed scripts |

</details>

<details>
<summary><b>Wire protocol</b></summary>
<br>

- Requests are single UTF-8 lines.
- Authenticated actions: `ACTION|userId|payload`
- Auth actions: `AUTH_ACTION|payload` (for example `AUTH_LOGIN|email|password`)
- Responses are single lines; most are plain text and newer actions return JSON.
- `CATALOG_LIST` returns rows formatted as `itemId|name|description|category|price|hasPicture|imagePath`.
- `PROFILE_UPDATE_AVATAR|userId|{"avatar":"lion"}` updates the avatar and returns `{"ok":true,"avatarId":8,"avatarName":"Lion","avatarImage":"avatar-lion.png"}` or `{"ok":false,"errorCode":"...","message":"..."}`.
- Error codes used by newer actions include `VALIDATION`, `UNAUTHENTICATED`, `INVALID_CREDENTIALS`, `NOT_FOUND`, `CONFLICT`, `AMOUNT_EXCEEDS_REMAINING`, and `INTERNAL`.

</details>

<p align="right"><a href="#i-wish">↑ Back to top</a></p>

## Database Design

MySQL database `iwish`, defined in [`db/01_schema.sql`](db/01_schema.sql): 12 tables and one view.

```mermaid
erDiagram
    avatar ||--o{ user_app : "used by"
    user_app ||--o| wish_list : owns
    wish_list ||--o{ wish_item : contains
    catalog_item ||--o{ wish_item : "chosen as"
    catalog_item ||--o| catalog_picture : has
    wish_item ||--o{ contribution : receives
    user_app ||--o{ contribution : makes
    user_app ||--o{ friendship : joins
    user_app ||--o{ notification : receives
    wish_item |o--o{ notification : "is about"
    wish_item |o--o| conversation : "secret chat"
    conversation ||--o{ conversation_member : has
    user_app ||--o{ conversation_member : is
    conversation ||--o{ message : contains
    user_app ||--o{ message : sends
```

<details>
<summary><b>Table descriptions</b></summary>
<br>

| Table | Purpose |
| --- | --- |
| `user_app` | Accounts: email, password, display name, birth date, avatar |
| `avatar` | Available avatars |
| `friendship` | Friend requests and friendships (`PENDING`, `ACCEPTED`) |
| `catalog_item` | Gifts that can be wished for, with price and visibility |
| `catalog_picture` | Pictures uploaded from the Server Manager |
| `wish_list` | One wish list per user |
| `wish_item` | A catalog gift on a wish list, with its fixed target price and status |
| `contribution` | Payments toward a wish (`ACTIVE`, `REFUNDED`) |
| `conversation` | A direct chat between two users or a secret gift chat for a wish |
| `conversation_member` | Members of a conversation and their last read message |
| `message` | Chat messages |
| `notification` | Notifications and their read state |

</details>

The `wish_item_progress` view reports the funding progress of each wish.

Design notes:

- A friendship is stored once per pair of users, keyed by the lower and higher user ID.
- A unique request key on each contribution prevents the same payment from being recorded twice.
- The target price is copied to the wish when it is added, so later catalog price changes do not affect it.

<p align="right"><a href="#i-wish">↑ Back to top</a></p>

## Repository Structure

<details>
<summary><b>Show the folder tree</b></summary>
<br>

```
i-Wish/
├── Common/                 shared model classes
├── IWishServer/
│   └── src/main/
│       ├── java/…/iwishserver/
│       │   ├── auth/  profile/  friend/  wishlist/  catalog/
│       │   ├── contribution/  chat/  notification/  db/
│       │   └── TcpServer, ClientHandler, ServerController, App
│       └── resources/      Server Manager FXML, CSS, images
├── IWishClient/
│   └── src/main/
│       ├── java/…/iwishclient/
│       │   ├── auth/  account/  layout/  navigation/  network/
│       │   ├── friend/  feature/  contribution/  chat/  notification/
│       │   └── celebration/  audio/
│       └── resources/      FXML, CSS, fonts, images, video
├── db/                     schema and seed scripts
├── docs/screenshots/       images used in this README
└── pom.xml                 parent Maven project
```

</details>

<p align="right"><a href="#i-wish">↑ Back to top</a></p>

## Setup and Run

_Follow the steps in order. Click a step to open it._

<details>
<summary><b>Prerequisites</b></summary>
<br>

- JDK 17 or newer
- Maven 3.9+
- MySQL 8+

</details>

<details>
<summary><b>1. Set up the database</b></summary>
<br>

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

</details>

<details>
<summary><b>2. Build</b></summary>
<br>

From the repository root:

```bash
mvn clean install -DskipTests
```

This builds `Common`, `IWishServer`, and `IWishClient`. In NetBeans you can also open the project and run **Clean and Build**.

</details>

<details>
<summary><b>3. Run</b></summary>
<br>

#### Server

Run `com.mycompany.iwishserver.App` (the Server Manager window) and press **Start**, or run it from the command line:

```bash
mvn -pl IWishServer javafx:run
```

The TCP server starts when you press **Start** in the Server Manager window and listens on port `5005`.

#### Client

```bash
mvn -pl IWishClient javafx:run
```

The client connects to `127.0.0.1 : 5005` by default. To use another server address:

```bash
IWISH_HOST=192.168.1.20 IWISH_PORT=5005 mvn -pl IWishClient javafx:run
```

You can also set `-Diwish.host=... -Diwish.port=...` as JVM options, or use the **Change** button next to the server address on the sign-in screen to update it for the current run.

</details>

<details>
<summary><b>4. Packaged jars</b></summary>
<br>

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

</details>

<details>
<summary><b>Connecting two computers</b></summary>
<br>

1. Connect both computers to the same network.
2. On the server computer, start MySQL, open the Server Manager and press **Start**.
3. Find the server computer's IP address: `ipconfig getifaddr en0` on macOS, `ipconfig` on Windows.
4. On the other computer, open the client, press **Change** on the sign-in screen, and enter that IP address and port `5005`.

Only the server computer needs MySQL. If the client cannot connect, allow Java through the server computer's firewall. Some public or campus networks block traffic between devices; a phone hotspot works around this.

</details>

<details>
<summary><b>Troubleshooting</b></summary>
<br>

| Problem | What to check |
| --- | --- |
| `UnsupportedClassVersionError` | Run the jar with Java 17 or newer (`java -version`). |
| `Communications link failure` when pressing **Start** | MySQL is not running, or the database URL is wrong. |
| Port `5005` is already in use | Another copy of the server is still running. |
| The client cannot reach the server | The server is started, the IP address is correct, and the firewall allows Java. |
| The celebration video does not play on Windows N | Install the Media Feature Pack. |

</details>

<p align="right"><a href="#i-wish">↑ Back to top</a></p>

## Contributors

<table>
<tr>
<td align="center"><a href="https://github.com/Rana2113"><img src="https://github.com/Rana2113.png?size=100" width="100" alt="Rana Mustafa"><br><b>Rana Mustafa</b></a><br>@Rana2113</td>
<td align="center"><a href="https://github.com/marina-habib-boshra"><img src="https://github.com/marina-habib-boshra.png?size=100" width="100" alt="Marina Habib"><br><b>Marina Habib</b></a><br>@marina-habib-boshra</td>
<td align="center"><a href="https://github.com/iYoussefAdly"><img src="https://github.com/iYoussefAdly.png?size=100" width="100" alt="Youssef Adly"><br><b>Youssef Adly</b></a><br>@iYoussefAdly</td>
<td align="center"><a href="https://github.com/Aldsouki"><img src="https://github.com/Aldsouki.png?size=100" width="100" alt="Ahmed Aldsouki"><br><b>Ahmed Aldsouki</b></a><br>@Aldsouki</td>
</tr>
</table>

<p align="right"><a href="#i-wish">↑ Back to top</a></p>
