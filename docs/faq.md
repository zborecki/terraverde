# FAQ

## 1. How to set up a PostgreSQL connection in pgAdmin?
To manage the Terraverde database through pgAdmin, you first need to register a new server connection. The connection must use the database credentials and configuration defined in the project's .env file. After logging in to pgAdmin, navigate to the left-hand panel, right-click **Servers**, and select **Register → Server....**

In the **General tab**, enter Terraverde as the server name. Then switch to the **Connection tab** and configure the connection using the following settings:

| Field                | Value                                    |
| -------------------- | ---------------------------------------- |
| Host name/address    | `postgres`                               |
| Port                 | `5432`                                   |
| Maintenance database | `terraverde`                             |
| Username             | Value of `POSTGRES_USER` from `.env`     |
| Password             | Value of `POSTGRES_PASSWORD` from `.env` |
| Save password        | `Enabled`                                |

Once all fields have been configured, click **Save** to register the server and establish the connection.

**Important:** Since pgAdmin and PostgreSQL run within the same Docker network, the hostname must be set to postgres. This refers to the PostgreSQL service name in the docker compose config and allows pgAdmin to resolve and connect to the database through the internal docker network.