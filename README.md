# Quarkus Kafka Microservices Workspace

IT`S NOT A AI PROJECT >O< D (não é um projeto feito por AI)

This repository contains three Quarkus microservice projects that demonstrate Kafka-based integration and common backend patterns:

- `contrato` — quotation service (producer/consumer, scheduled fetch)
- `proposal` — proposal management service
- `report` — reporting and opportunity service

**Key files**

- File: [quarkus-realm.json](quarkus-realm.json) — sample Keycloak realm export used by the included Docker Compose setup.
- Module folders: `contrato/`, `proposal/`, `report/`

**Requirements**

- Java 17+ (as required by Quarkus version used)
- Maven (or use the included Maven Wrapper)
- Docker & Docker Compose (optional — for Keycloak)

Getting started
-----------------

1. Run Keycloak (optional)

If you want to use the included Keycloak realm for local auth, start Keycloak with Docker Compose:

```bash
docker compose up -d
```

The compose file exposes Keycloak on `http://localhost:8090` (see `docker-compose.yml`). The example uses bootstrap admin credentials `admin` / `admin`.

2. Run a module in dev mode

Each module includes a Maven wrapper. From the module root run:

On Linux/macOS:
```bash
./mvnw quarkus:dev
```

On Windows (PowerShell / Cmd):
```powershell
mvnw.cmd quarkus:dev
```

This will start the Quarkus application in developer mode with live reload.

3. Build a runnable JAR

From the module root:

```bash
./mvnw package -DskipTests
```

The resulting artifact will be in the module `target/` folder.

4. Running tests

Run unit and integration tests with:

```bash
./mvnw test
```

Notes & Tips
-----------

- Each module is standalone and follows a typical Quarkus project layout under `src/main/*` and `src/test/*`.
- Use the module `application.properties` files to configure Kafka brokers, DBs, and other external dependencies.
- The repository includes `import.sql` files for quick bootstrapping of in-memory DBs when applicable.

Keycloak realm import
---------------------

If you run Keycloak in the container you can import the provided realm using the admin console or Keycloak CLI. The realm file is `quarkus-realm.json` at repository root.

Contributing
------------

1. Create an issue describing the feature or bug.
2. Open a branch and submit a pull request with clear description and tests when applicable.

License
-------
This workspace does not include a license file. Add a `LICENSE` if you plan to make the code public.

Questions?
---------
If you want, I can:

- Add module-specific README sections with endpoints and examples.
- Add quickstart scripts to start all services together.

