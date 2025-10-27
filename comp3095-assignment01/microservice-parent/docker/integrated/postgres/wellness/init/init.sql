DO
$do$
BEGIN
   IF NOT EXISTS (SELECT FROM pg_catalog.pg_roles WHERE rolname = 'admin') THEN
      CREATE USER admin WITH PASSWORD 'password';
END IF;
END
$do$;

CREATE DATABASE "wellness-service";
GRANT ALL PRIVILEGES ON DATABASE "wellness-service" TO admin;