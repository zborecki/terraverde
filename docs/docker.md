# Docker

## Overview
The project uses docker compose to define, configure, manage containerized application components and supporting infrastructure services. It provides a consistent, isolated and reproducible runtime environment across different deployment stages, including local development and production.

## Development Environment
The development environment consists of the following infrastructure services:
- **PostgreSQL 17** – relational database.
- **pgAdmin 4** – PostgreSQL administration interface.
- **Caddy** – reverse proxy and web server.

**Note:** Docker automatically creates the required `terraverde-network` network if it does not already exist.

### Backend
The Spring Boot application itself is not containerized in the local development environment. It is started directly on the developer's machine using the local Java development environment. This approach allows developers to use Spring Boot DevTools, hot reload, debugging, and other IDE integration features without requiring container rebuilds or restarts after code changes.

**To start all backend infrastructure services,** execute the following command from the project root directory:  
```bash
make docker_dev_start
```

After the infrastructure services are running, start the Spring Boot application locally using your preferred IDE or the project's configured build tool.

**To stop all backend infrastructure services**, execute:  
```bash
make docker_dev_stop
```

**Note:** Stopping the environment does not remove persistent database volumes. PostgreSQL and pgAdmin data are preserved between environment restarts.

### Frontend
The frontend application runs locally on the developer's machine, independently of Docker, using the project's configured Next.js development environment. The Next.js development server handles application rendering, including Server-Side Rendering (SSR), while providing built-in Fast Refresh, debugging capabilities and immediate feedback during development.

For instructions on installing dependencies and starting the frontend development server, refer to the frontend documentation.

## Test Environment
`Coming soon :)`

## Production Environment
At this stage, deploying a production environment is not part of the project scope. However, the system architecture should be designed in a way that allows a production environment to be easily set up in the future, based on the configuration and settings established for the test environment.