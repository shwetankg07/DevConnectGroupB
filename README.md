# DevConnect (Group B)

REST API for developer profiles and projects. Spring Boot, Spring Data JPA, PostgreSQL.

## Setup

You need Java 17 or later and PostgreSQL.

1. Create the database user and database:

   ```bash
   sudo -u postgres psql -c "CREATE USER devconnect_b PASSWORD 'scaler123'"
   sudo -u postgres psql -c 'CREATE DATABASE "devconnectB" OWNER devconnect_b'
   ```

   With Docker, this one command does the same:

   ```bash
   docker run -d --name devconnect-db -p 5432:5432 -e POSTGRES_USER=devconnect_b -e POSTGRES_PASSWORD=scaler123 -e POSTGRES_DB=devconnectB postgres:17
   ```

2. Start the app:

   ```bash
   ./mvnw spring-boot:run
   ```

The app runs on `http://localhost:8080`. Hibernate creates the tables, and `data.sql` adds the skills.

If you have a database from an older version of this project, create a new one. Hibernate does not widen existing columns.

## Skills

Requests use skill IDs. Responses use skill names. On a new database:

| ID | Name |
|----|------|
| 1 | Java |
| 2 | Spring Boot |
| 3 | PostgreSQL |
| 4 | React |
| 5 | Docker |

## Endpoints

| Method | Path | Action | Success |
|--------|------|--------|---------|
| POST | `/api/v1/developers` | Create a developer | 201 |
| GET | `/api/v1/developers` | List developers | 200 |
| GET | `/api/v1/developers/{id}` | Get one developer | 200 |
| PUT | `/api/v1/developers/{id}` | Full update | 200 |
| PATCH | `/api/v1/developers/{id}` | Partial update | 200 |
| GET | `/api/v1/developers/search?skill=Java` | Search by skill | 200 |
| GET | `/api/v1/developers/{id}/projects` | Projects a developer owns or is a member of | 200 |
| POST | `/api/v1/projects` | Create a project | 201 |
| GET | `/api/v1/projects` | List projects | 200 |
| GET | `/api/v1/projects/{id}` | Get one project | 200 |
| PUT | `/api/v1/projects/{id}` | Full update | 200 |
| PATCH | `/api/v1/projects/{id}` | Partial update | 200 |
| GET | `/api/v1/projects/search?skill=Java` | Search by skill | 200 |
| GET | `/health` | Health text | 200 |
| GET | `/api/v1/status` | Service status | 200 |

Skill search matches the full skill name and ignores case. A search or list with no results returns `200` and `[]`.

| Error | When |
|-------|------|
| 400 | A field is missing or invalid |
| 404 | The developer, project, owner or skill ID does not exist |
| 409 | The email, phone number, GitHub URL or LinkedIn URL belongs to another developer |

## Developer fields

Request body for POST and PUT. They share one DTO because the rules are the same.

| Field | Type | Required | Rule |
|-------|------|----------|------|
| `name` | string | yes | 2 to 100 characters |
| `email` | string | yes | valid email, unique |
| `phoneNumber` | string | yes | up to 20 characters, unique |
| `bio` | string | yes | up to 2000 characters |
| `city` | string | no | up to 100 characters |
| `yearsOfExperience` | number | yes | 0 to 60 |
| `githubUrl` | string | no | unique |
| `linkedinUrl` | string | no | unique |
| `skillIds` | number array | no | existing skill IDs |

The response has `id`, all the fields above with `skills` (names) in place of `skillIds`, `createdAt` and `updatedAt`.

## Project fields

Request body for POST and PUT.

| Field | Type | Required | Rule |
|-------|------|----------|------|
| `title` | string | yes | up to 255 characters |
| `description` | string | yes | up to 2000 characters |
| `status` | string | yes | `OPEN`, `IN_PROGRESS`, `COMPLETED` or `CANCELLED` |
| `ownerId` | number | yes | existing developer ID |
| `skillIds` | number array | no | existing skill IDs |

The response has `id`, `title`, `description`, `status`, `owner` (`id` and `name`), `skills` (names), `createdAt` and `updatedAt`.

## PUT and PATCH

The server sets `id`, `createdAt` and `updatedAt`. It ignores them in a request.

PUT replaces every field. An optional field that you leave out becomes `null`, and `skillIds` becomes empty.

PATCH changes only the fields that you send. A field that you leave out stays the same. A field that you send as `null` also stays the same. To remove all skills, send `"skillIds": []`. To clear `city`, `githubUrl` or `linkedinUrl`, use PUT.

## Checks

| Check | Result |
|-------|--------|
| `./mvnw -DskipTests package` | Passed |
| API requests in the Postman collection | Not run yet |
| Data is still there after an app restart | Not checked yet |

The collection is in `postman/DevConnect.postman_collection.json`. Import it into Postman and run it in order on a new database, or run:

```bash
npx newman run postman/DevConnect.postman_collection.json
```

It covers create, read, list, PUT, PATCH, skill search, projects by developer, unknown IDs, invalid input and duplicates.

To check persistence, run the collection, restart the app, then call `GET /api/v1/developers` and `GET /api/v1/projects`.

## Incomplete work

- The API has not been run against a database yet. See Checks.
- No endpoint adds project members or creates skills.
- No authentication, pagination or global exception handler. The lab does not ask for them.
- Two requests at the same moment with the same email can return `500` in place of `409`.
