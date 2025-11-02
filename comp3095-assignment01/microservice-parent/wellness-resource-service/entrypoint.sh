#!/bin/sh
# Wait for Postgres TCP port to be open
while ! (echo > /dev/tcp/postgres/5432) 2>/dev/null; do
  echo "Waiting for Postgres..."
  sleep 2
done

echo "Postgres is up - launching application"
exec java -jar /app/wellness-resource-service.jar
