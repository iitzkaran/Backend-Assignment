# UndoSchool Backend Assignment

**Candidate:** Karan Singh Bala
**Tech Stack:** Spring Boot, Elasticsearch, Java 17, Docker, Maven

---

## 🚀 About This Project

This project is a simple backend service that lets users search courses using Elasticsearch.
I focused on writing clean code, proper structure, and making the API easy to test.

Main features:

* Course search with filters
* Sorting and pagination
* Data loaded from JSON on startup
* Autocomplete suggestions (bonus)
* Fuzzy search for typos (bonus)
* Swagger UI for testing APIs

---

## 📂 Project Structure

```
config / document / repository / service / controller
```

Each layer has a clear responsibility, following standard backend design.

---

## 🛠️ How to Run

### 1. Start Elasticsearch

```
docker run -p 9200:9200 -e discovery.type=single-node elasticsearch:8.11.0
```

### 2. Run the App

```
mvn spring-boot:run
```

On startup, the app loads 60 courses from `sample-courses.json` into Elasticsearch.

---

## 📊 Test the API

Open Swagger:

```
http://localhost:8080/swagger-ui/index.html
```

Example searches:

```
/api/search?q=Math
/api/search?category=Science
/api/search?minPrice=200&maxPrice=300
/api/search?sort=priceAsc
/api/search?page=1&size=5
```

Autocomplete:

```
/api/search/suggest?q=Mat
```

Fuzzy search example:

```
/api/search?q=Codng   → still finds "Coding"
```

---

## 📌 Notes

* Clean package structure was followed.
* Elasticsearch mappings are recreated on startup.
* Swagger makes testing easy for reviewers.

---


Thank you for reviewing my assignment 🙂
