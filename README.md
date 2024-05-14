# Sinis

---
## Description
This project is a web application for managing club Sincoolka.

---
## How to run

1. Start the database using the file `docker-compose.yaml` with the following command:

`docker-compose up -d`

2. Compile the Spring application:

`./gradlew clean build`


3. Run the Spring application:

`./gradlew bootRun`

---
## How to test

Sinis is tested by Postman application.

1. Import the collection. You can import the collection file `Sinis.postman_collection.json` into Postman. Here's how to do it: https://learning.postman.com/docs/getting-started/importing-and-exporting/importing-data/

2. Run the collection: https://learning.postman.com/docs/collections/running-collections/intro-to-collection-runs/

3. Check the results.
