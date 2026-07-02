# CRUD Spring Boot MongoDB Atlas

A RESTful CRUD application built with **Spring Boot 4** and **MongoDB Atlas** using **Spring Data MongoDB**. This project demonstrates Create, Read, Update, and Delete (CRUD) operations on student records following a clean layered architecture.

## 🚀 Features

* Spring Boot 4
* MongoDB Atlas integration
* Spring Data MongoDB
* RESTful CRUD APIs
* Lombok to reduce boilerplate code
* Automatic registration number generation
* Unique email validation
* Layered architecture (Controller → Service → Repository)
* Maven project
* Bruno API collection included for testing

## 🛠️ Technologies

* Java 25
* Spring Boot 4
* Spring Data MongoDB
* MongoDB Atlas
* Lombok
* Maven

## 📁 Project Structure

```text
src
├── controller
├── model
├── repository
├── service
└── resources

bruno_curdSpringBootMongoDbAtlas/
└── Bruno API Collection
```

## ⚙️ Configuration

Configure your MongoDB Atlas connection in `application.properties`:

```properties
spring.mongodb.uri=mongodb+srv://<username>:<password>@<cluster-name>.mongodb.net/<database-name>
```

## 📌 Student Model

```json
{
  "registrationNumber": "STU000001",
  "name": "John Doe",
  "email": "john@example.com"
}
```

> **Note:** The `registrationNumber` is generated automatically when a new student is created.

## 📚 REST API Endpoints

| Method | Endpoint                         | Description                          |
| ------ |----------------------------------| ------------------------------------ |
| POST   | `/students`                      | Create a student                     |
| GET    | `/students`                      | Get all students                     |
| GET    | `/students/{registrationNumber}` | Get a student by registration number |
| PUT    | `/students`                      | Update a student                     |
| DELETE | `/students/{registrationNumber}` | Delete a student                     |

## 🧪 API Testing with Bruno

A ready-to-use **Bruno** collection is included in this repository.

Location:

```text
bruno_curdSpringBootMongoDbAtlas/
```

Open this folder in Bruno to test all CRUD endpoints without creating requests manually.

## ▶️ Run the Application

```bash
git clone https://github.com/<your-username>/curdSpringBootMongoDbAtlas.git
cd curdSpringBootMongoDbAtlas
mvn spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

## 🤝 Contributing

Contributions are welcome! Feel free to fork the repository and submit a pull request.

## 📄 License

This project is licensed under the MIT License.
