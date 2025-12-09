# 📦 Streamoid Product Upload & Filtering Backend

A backend system for uploading, validating, storing, and querying product catalog data for online marketplace sellers.  
Built as part of Streamoid’s Backend Internship Take-Home Assignment.

---

## 🔰 Badges

![Java](https://img.shields.io/badge/Java-17-red)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.0-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue)
![Build](https://img.shields.io/badge/Build-Maven-orange)

---

## 🚀 Features

- Upload CSV file  
- Validate each row  
- Store valid products in PostgreSQL  
- List products with pagination  
- Search by brand, color, or price range  
- Handles malformed CSV rows gracefully  
- Layered architecture (Controller → Service → Repository)

---

## 📑 CSV Format
```
sku,name,brand,color,size,mrp,price,quantity
TSHIRT-RED-001,Classic Cotton T-Shirt,StreamThreads,Red,M,799,499,20
TSHIRT-BLK-002,Classic Cotton T-Shirt,StreamThreads,Black,L,799,549,12
```


---

## 🧱 Architecture Overview

             +------------------------+
             |      Client (UI)       |
             +-----------+------------+
                         |
                         ↓
             +------------------------+
             |   ProductController    |
             +-----------+------------+
                         |
                         ↓
             +------------------------+
             |       CsvService       |
             | - CSV validation       |
             | - Parsing using OpenCSV|
             | - Transform to entity  |
             +-----------+------------+
                         |
                         ↓
             +------------------------+
             |   ProductRepository    |
             |  (Spring Data JPA)     |
             +-----------+------------+
                         |
                         ↓
             +------------------------+
             |     PostgreSQL DB      |
             +------------------------+

---

## 🧬 ER Diagram
```
+--------------------+
| PRODUCT |
+--------------------+
| id (PK) |
| sku |
| name |
| brand |
| color |
| size |
| mrp |
| price |
| quantity |
+--------------------+

```
---

## 🛠 Tech Stack

- Java 17  
- Spring Boot 3  
- PostgreSQL  
- Hibernate JPA  
- OpenCSV  
- Maven  

---

# ⚙️ Setup Instructions (Ubuntu)

## 1. Clone the Repository
```
git clone https://github.com/Abhaytomar2004/streamoid-backend.git

cd streamoid-backend

```
## 2. Install PostgreSQL
```
sudo apt install postgresql postgresql-contrib -y
```


## 3. Create Database
```
sudo -u postgres psql -c "CREATE DATABASE streamoid_products;"
```

## 4. Set Postgres Password
```
sudo -u postgres psql -c "ALTER USER postgres WITH PASSWORD 'your_password';"
```

---

# 🧾 application.properties

_File: src/main/resources/application.properties_
```

spring.datasource.url=jdbc:postgresql://localhost:5432/streamoid_products
spring.datasource.username=postgres
spring.datasource.password=your_password
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

server.port=8000
```

---

# ▶️ Build and Run

## Build
```
mvn clean install
```

## Run
```
mvn spring-boot:run
```

Server starts at:
```
http://localhost:8000
```


---

# 📘 API Documentation

## 1. Upload CSV  
**POST /upload**

### Example curl
```
curl -X POST -F "file=@products.csv" http://localhost:8000/upload
```
### Example Response
```
{
"stored": 15,
"failed": [
{
"row": 3,
"reason": "Validation failed"
}
]
}
```
---

## 2. List Products  
GET /products?page=0&limit=10
---

## 3. Search Products

### By Brand  
```
/products/search?brand=StreamThreads
```
### By Color  
```
/products/search?color=Red
```
### By Price Range  
```
/products/search?minPrice=500&maxPrice=2000
``` 
---

# 🗂 Project Structure
```
📦 streamoid-backend
└── src/main/java/com/streamoid/products
├── controller
│ └── ProductController.java
├── service
│ └── CsvService.java
├── repository
│ └── ProductRepository.java
├── model
│ └── Product.java
└── dto
└── UploadResult.java
```

---

# 📝 Notes

- Invalid CSV rows are skipped & returned in response  
- Valid rows stored in PostgreSQL  
- Pagination prevents large response loads  
- Search supports multiple flexible filters  

---

# 🎯 Future Improvements

- JWT-based authentication  
- Docker & Docker Compose support  
- Unit tests + integration tests  
- Product update & delete APIs  
- Admin dashboard UI

---

