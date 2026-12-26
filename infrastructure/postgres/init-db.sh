
#!/bin/bash
set -e

psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "$POSTGRES_DB" <<-EOSQL
    CREATE USER lipms_app WITH PASSWORD '${LIPMS_DB_PASSWORD}';
    CREATE DATABASE lipms_db OWNER lipms_app;

    CREATE USER admin WITH PASSWORD '${KEYCLOAK_DB_PASSWORD}';
    CREATE DATABASE keycloak_db OWNER admin;
EOSQL
