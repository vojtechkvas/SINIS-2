# Sinis Backend: Club Management Information System

This project provides the **backend services** for **Sincoolka's club management information system**. It is designed to handle core functionalities such as member registration, payments, system access and network management.

 
---

## Documentation & Related Systems

Detailed information, analyses, and documentation for the full system are available through the following links:

| Component | Description | Link |
| :--- | :--- | :--- |
| **Backend Analysis** | Detailed analysis and documentation for this backend project. | [dspace.cvut.cz/handle/10467/115963](https://dspace.cvut.cz/handle/10467/115963?locale-attribute=en) |
| **Frontend System** | Update of requirements and documentation for the frontend. | [dspace.cvut.cz/handle/10467/123225](https://dspace.cvut.cz/handle/10467/123225?locale-attribute=en) |
| **Card Reader System** | Documentation for the hardware and software managing card readers. | [dspace.cvut.cz/handle/10467/123674](https://dspace.cvut.cz/handle/10467/123674?locale-attribute=en) |

The **data model** and **API specifications** are detailed in the `documentation` folder.

---

## 🧩 System Modules

The system is architecturally split into multiple functional modules:
 
 - election
 - email sinis alias
 - fitness
 - member
 - network
 - payment
 - printer - (**Note**: This module is deprecated as new printer hardware has been acquired and integration is pending/unnecessary).
 - session
 - stuff

---

## How to run

The application relies on a **PostgreSQL database** and the **Sinis backend application**. Both are managed via Docker Compose.



### Starting the Full Application Stack

Use the following command to start both the **database** and build/run the **backend application** as defined in `docker-compose.yaml`:

```bash
docker compose up -d --build
```

The **`-d` flag** runs the containers in **detached mode** (in the background).

### Stopping and Removing Containers

To stop and remove the running containers, networks, and (optionally) associated volumes for a clean slate:

| Command | Description |
| :--- | :--- |
| `docker compose down` | Stops and removes containers and networks. |
| `docker compose down -v` | **Stops and removes containers, networks, and all named volumes** (including the database data). Use this for a **complete reset**. |





### Viewing Logs

To stream the combined logs from all running services:

```bash
docker compose logs -f
```

 
### Development with IDE (IntelliJ IDEA)

If you prefer to run or build the application directly in your IDE (like IntelliJ IDEA) for easier debugging, you can start only the database service in Docker:

```bash
docker compose up -d postgres
```



### Accessing Logs Inside the Container

1. Log into the application container: 

```bash
docker exec -it sinis-20-spring-app-1 /bin/bash
```

2. Display the log file: 

```bash
cat logs/sinis.log
```

---

## How to test

### API Testing (Postman)
 
1. Import the collection. You can import the collection file `postman/Sinis.postman_collection.json` into Postman. Here's how to
   do it: https://learning.postman.com/docs/getting-started/importing-and-exporting/importing-data/

2. Run the collection: https://learning.postman.com/docs/collections/running-collections/intro-to-collection-runs/

3. Check the results.

### Unit Testing (Java):
Execute the project's internal Java tests using the Gradle wrapper:

```bash
./gradlew test
```