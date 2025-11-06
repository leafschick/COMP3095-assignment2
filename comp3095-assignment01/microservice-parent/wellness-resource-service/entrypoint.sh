#!/bin/sh

# Wait for Postgres to be ready using pg_isready
until pg_isready -h postgres -p 5432 -U "$POSTGRES_USER" > /dev/null 2>&1; do
  echo "Waiting for Postgres..."
  sleep 2
done

echo "Postgres is up - launching application"
exec java -jar /app/wellness-resource-service.jar