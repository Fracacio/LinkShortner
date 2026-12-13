[JAVA_BADGE]:https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white
[SPRING_BADGE]: https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white
[POSTGRES_BADGE]: https://img.shields.io/badge/postgres-%23316192.svg?style=for-the-badge&logo=postgresql&logoColor=white


<h1 align="center" style="font-weight: bold;">Link Shortner</h1>

![spring][SPRING_BADGE]
![java][JAVA_BADGE]
![postgres][POSTGRES_BADGE]

<details open="open">
<summary>Table of Contents</summary>

- [🚀 Getting started](#started)
- [📍 API Endpoints](#routes)
- [🤝 Collaborators](#colab)
- [📫 Contribute](#contribute)

</details>

<p align="center">
  <b>A link shortner with a Java/Spring Boot REST API and a web frontend, both in the same repository.</b>
</p>

<h2 id="started">🚀 Getting started</h2>

The project has two parts: the **backend** (Spring Boot API) and the **frontend** (web client). Run the backend first.

<h3>Prerequisites</h3>

- [Java 17+](https://adoptium.net/)
- [PostgreSQL](https://www.postgresql.org/download/)
- [Git](https://git-scm.com/)
- [VS Code](https://code.visualstudio.com/) with the Live Server extension (or any static server on port 5500)

<h3>Cloning</h3>

```bash
git clone https://github.com/Fracacio/LinkShortner.git
```

<h3>Database and configuration</h3>

Create the database:

```sql
CREATE DATABASE linkshortner;
```

The backend's `src/main/resources/application.properties` reads the database settings from environment variables:

```properties
server.port=8060

spring.datasource.url=jdbc:postgresql://${DB_HOST}/${DB_NAME}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=org.postgresql.Driver
hibernate.dialect=org.hibernate.dialect.HSQLDialect

spring.jpa.hibernate.ddl-auto=update

spring.jpa.show-sql=true
spring.jpa.format-sql=true
```

<h3>Environment Variables</h3>

| variable | description | example |
|---|---|---|
| `DB_HOST` | database host and port | `localhost:5432` |
| `DB_NAME` | database name | `linkshortner` |
| `DB_USER` | database user | `postgres` |
| `DB_PASSWORD` | database password | `your-password` |

Set them in the same terminal you use to start the backend.

Linux / macOS:

```bash
export DB_HOST=localhost:5432
export DB_NAME=linkshortner
export DB_USER=postgres
export DB_PASSWORD=your-password
```

Windows (PowerShell):

```powershell
$env:DB_HOST="localhost:5432"
$env:DB_NAME="linkshortner"
$env:DB_USER="postgres"
$env:DB_PASSWORD="your-password"
```

<h3>Starting the backend</h3>

From the backend folder:

```bash
./mvnw spring-boot:run
```

The API runs at `http://localhost:8060`.

<h3>Starting the frontend</h3>

Open the frontend folder in VS Code and start Live Server. Access it at `http://127.0.0.1:5500`.

> CORS only allows `http://127.0.0.1:5500`. Opening the page at `http://localhost:5500` will be blocked.

<h2 id="routes">📍 API Endpoints</h2>

| route | description |
|---|---|
| <kbd>GET /base/{id}</kbd> | returns the destination URL of a link, see [details](#get-link-detail) |

<h3 id="get-link-detail">GET /base/{id}</h3>

**REQUEST**

```bash
curl http://localhost:8060/base/1
```

**RESPONSE**

```json
{
  "id": null,
  "urlRedirect": "https://example.com"
}
```

If the ID does not exist, the API currently returns `200 OK` with an empty body.

<h3>Adding links</h3>

There is no creation endpoint yet. Insert links directly into the database (after the backend has started once and created the table):

```sql
INSERT INTO link (url_redirect) VALUES ('https://example.com');
```

<h2 id="contribute">📫 Contribute</h2>

1. `git clone https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git`
2. `git checkout -b feature/NAME`
3. Follow the commit pattern
4. Open a Pull Request explaining the problem solved or feature made. Add screenshots for visual changes and wait for review.

<h3>Documentation that might help</h3>

[📝 How to create a Pull Request](https://www.atlassian.com/br/git/tutorials/making-a-pull-request)

[💾 Commit pattern](https://gist.github.com/joshbuchea/6f47e86d2510bce28f8e7f42ae84c716)
