# Sinis

---

## Description

This project is a web application for managing club Sincoolka.

---

## How to run

Start the database and build aplication using the file `docker-compose.yaml` with the following command:

`docker-compose up -d --build`

Stop the Spring application:

`docker-compose down`

Run without build the Spring application:

`docker-compose up -d`


If you want you can check logs:

`docker-compose logs -f`

Check log file

1. login to docker: 
`docker exec -it sinis-20-spring-app-1 /bin/bash`
2. display to docker: 
`cat logs/sinis.log`
 

---

## How to test

Sinis is tested by Postman application.

1. Import the collection. You can import the collection file `Sinis.postman_collection.json` into Postman. Here's how to
   do it: https://learning.postman.com/docs/getting-started/importing-and-exporting/importing-data/

2. Run the collection: https://learning.postman.com/docs/collections/running-collections/intro-to-collection-runs/

3. Check the results.


docker compose up -d postgres


docker compose down -v
