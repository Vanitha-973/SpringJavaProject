# Book Store Management System

A comprehensive Spring Boot web application for managing book inventory with a modern, responsive UI built using Thymeleaf, Bootstrap 5, and Font Awesome.

## 🚀 Features

### Core Functionality
- **Dashboard**: Overview with statistics, recent books, and low stock alerts
- **Book Management**: Complete CRUD operations (Create, Read, Update, Delete)
- **Inventory Tracking**: Real-time stock level monitoring
- **Search Functionality**: Search books by title, author, or ISBN
- **Stock Alerts**: Automatic detection of low stock and out-of-stock items
- **Responsive Design**: Modern UI that works on all devices

### Key Features
- **Real-time Statistics**: Total books, inventory value, stock levels
- **Low Stock Monitoring**: Books with quantity ≤ 5 are highlighted
- **Available Books View**: Filter to show only in-stock items
- **Search Results**: Comprehensive search with statistics
- **Stock Management**: Easy quantity updates and stock tracking
- **Validation**: Form validation with user-friendly error messages

## 🛠️ Technology Stack

- **Backend**: Spring Boot 3.2.0
- **Database**: MySQL 8.0
- **ORM**: Spring Data JPA with Hibernate
- **Template Engine**: Thymeleaf
- **Frontend**: Bootstrap 5, Font Awesome 6.4.0
- **Build Tool**: Maven
- **Java Version**: 17

## 📁 Project Structure

```
bookstore-management/
├── src/
│   ├── main/
│   │   ├── java/com/bookstore/
│   │   │   ├── BookstoreManagementApplication.java
│   │   │   ├── controller/
│   │   │   │   └── BookController.java
│   │   │   ├── entity/
│   │   │   │   └── Book.java
│   │   │   ├── repository/
│   │   │   │   └── BookRepository.java
│   │   │   └── service/
│   │   │       └── BookService.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── templates/
│   │           ├── index.html
│   │           └── books/
│   │               ├── form.html
│   │               ├── list.html
│   │               ├── show.html
│   │               ├── search.html
│   │               ├── available.html
│   │               ├── low-stock.html
│   │               └── search-results.html
│   └── test/
└── pom.xml
```

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6+

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd bookstore-management
   ```

2. **Configure Database**
   - Create a MySQL database named `bookstore`
   - Update `application.properties` with your database credentials:
   ```properties
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the Application**
   - Open your browser and go to `http://localhost:8080`
   - The application will automatically create the database tables

## 📊 Database Schema

### Book Entity
```sql
CREATE TABLE books (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    isbn VARCHAR(50) UNIQUE NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    quantity INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

## 🎯 API Endpoints

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/books` | GET | Dashboard |
| `/books/list` | GET | List all books |
| `/books/new` | GET | Add new book form |
| `/books/add` | POST | Add new book |
| `/books/{id}` | GET | View book details |
| `/books/{id}/edit` | GET | Edit book form |
| `/books/{id}/update` | POST | Update book |
| `/books/{id}/delete` | POST | Delete book |
| `/books/search` | GET | Search books |
| `/books/low-stock` | GET | Low stock books |
| `/books/available` | GET | Available books |
| `/books/{id}/quantity` | GET | Update quantity form |

## 🎨 UI Features

### Dashboard
- Overview statistics (total books, inventory value, stock levels)
- Recent books table
- Low stock alerts
- Quick action buttons

### Book Management
- Responsive table with book information
- Action buttons for view, edit, delete
- Stock level progress bars
- Status badges (In Stock, Low Stock, Out of Stock)

### Search Functionality
- Search by title, author, or ISBN
- Search results with statistics
- No results handling with helpful tips

### Stock Management
- Low stock monitoring (≤ 5 items)
- Available books filtering
- Quantity update forms
- Stock level visual indicators

## 🔧 Configuration

### Application Properties
```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/bookstore?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

# Thymeleaf Configuration
spring.thymeleaf.cache=false
spring.thymeleaf.prefix=classpath:/templates/
spring.thymeleaf.suffix=.html

# Server Configuration
server.port=8080
```

## 🎯 Key Features Implementation

### 1. Entity-Repository-Service-Controller Architecture
- **Entity**: JPA entity with validation annotations
- **Repository**: Spring Data JPA repository with custom queries
- **Service**: Business logic layer with transaction management
- **Controller**: Web layer handling HTTP requests

### 2. Advanced Search
- Custom repository methods for searching
- Case-insensitive search
- Multiple field search (title, author, ISBN)

### 3. Stock Management
- Automatic stock level calculation
- Low stock detection
- Inventory value calculation

### 4. Responsive UI
- Bootstrap 5 for responsive design
- Font Awesome icons
- Modern card-based layout
- Progress bars for stock levels

## 🚀 Deployment

### Local Development
```bash
mvn spring-boot:run
```

### Production Build
```bash
mvn clean package
java -jar target/bookstore-management-0.0.1-SNAPSHOT.jar
```

## 📱 Screenshots

The application features a modern, responsive interface with:
- Clean dashboard with statistics cards
- Responsive tables with action buttons
- Search functionality with results
- Low stock monitoring
- Available books filtering

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is licensed under the MIT License.

## 🙏 Acknowledgments

- Inspired by similar projects like [bookstore_spring_boot_project](https://github.com/Kirti-salunkhe/bookstore_spring_boot_project.git)
- Built with Spring Boot, Thymeleaf, and Bootstrap
- Icons provided by Font Awesome

## 📞 Support

For support and questions, please open an issue in the repository.

---

**Happy Book Managing! 📚✨** 