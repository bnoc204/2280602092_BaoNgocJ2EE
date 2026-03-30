# Product Management System - J2EE Spring Boot Application

## Project Overview
This is a Spring Boot J2EE application that implements a product management system with search, filtering, sorting, and pagination features as per requirements in flow.md.

## Features Implemented

### 1. **Search by Product Name (Keyword)** ✅
- Users can search for products by entering a keyword in the search box
- Search is case-insensitive
- Results are displayed with pagination
- **Location**: Search form in the main interface

### 2. **Pagination** ✅
- Each page displays 5 products
- Previous/Next buttons for navigation
- Page number buttons for direct navigation
- Current page indicator
- **Location**: Bottom of the product list

### 3. **Sorting** ✅
- Sort by Price (Ascending/Descending)
- Sort by Name (Ascending/Descending)
- Sort by Default (by ID)
- **Location**: "Sort By" and "Order" dropdowns in the filter section

### 4. **Category Filtering** ✅
- Dropdown menu to select categories
- Displays all available categories
- Shows only products from the selected category
- **Location**: "Filter by Category" dropdown in the filter section

### 5. **User Interface** ✅
- Modern, responsive HTML5 interface
- Beautiful CSS3 styling with gradients and animations
- Mobile-friendly design
- Professional product grid layout
- Smooth hover effects and transitions

## Project Structure

```
lebaongoc2092J2EE/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/lebaongoc2092J2EE/
│   │   │       ├── entity/           # Entity classes
│   │   │       │   ├── User.java
│   │   │       │   ├── Category.java
│   │   │       │   ├── Product.java
│   │   │       │   ├── Order.java
│   │   │       │   └── OrderItem.java
│   │   │       ├── repository/       # Repository interfaces
│   │   │       │   ├── UserRepository.java
│   │   │       │   ├── CategoryRepository.java
│   │   │       │   ├── ProductRepository.java
│   │   │       │   ├── OrderRepository.java
│   │   │       │   └── OrderItemRepository.java
│   │   │       ├── service/          # Service classes
│   │   │       │   ├── ProductService.java
│   │   │       │   └── CategoryService.java
│   │   │       ├── controller/       # Controller classes
│   │   │       │   └── ProductController.java
│   │   │       ├── Lebaongoc2092J2EeApplication.java
│   │   │       └── DataInitializer.java
│   │   ├── resources/
│   │   │   ├── application.properties # Database configuration
│   │   │   ├── templates/
│   │   │   │   └── index.html        # Main template
│   │   │   └── static/
│   │   │       └── css/
│   │   │           └── style.css     # Styling
│   │   └── test/
│   │       └── java/...
│   ├── pom.xml                       # Maven dependencies
│   └── schema.sql                    # Database schema
```

## Technologies Used

- **Framework**: Spring Boot 4.0.5
- **Language**: Java 21
- **Database**: MySQL
- **ORM**: Spring Data JPA / Hibernate
- **Template Engine**: Thymeleaf
- **Frontend**: HTML5, CSS3
- **Build Tool**: Maven

## Dependencies

```xml
- spring-boot-starter-data-jpa
- spring-boot-starter-thymeleaf
- spring-boot-starter-webmvc
- mysql-connector-j
```

## Setup and Installation

### Prerequisites
- Java 21 installed
- MySQL Server installed and running
- Maven installed

### Steps

1. **Create Database**
   ```sql
   CREATE DATABASE j2ee_kiemtra;
   USE j2ee_kiemtra;
   ```

2. **Update application.properties** (Already configured)
   - Database URL: `jdbc:mysql://localhost:3306/j2ee_kiemtra`
   - Username: `root`
   - Password: (empty or adjust as needed)

3. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```
   Or compile and run:
   ```bash
   mvn clean install
   java -jar target/lebaongoc2092J2EE-0.0.1-SNAPSHOT.jar
   ```

4. **Access the Application**
   - Open your browser and go to: `http://localhost:8080/`

## Features Details

### Search Functionality
- Type a product name keyword
- Click "Search & Filter" button
- Results update with pagination

### Category Filter
- Select a category from dropdown
- View only products from that category
- Combine with search for advanced filtering

### Sorting
- Choose sort field (Price, Name, Default)
- Choose sort order (Ascending, Descending)
- Results re-arrange immediately

### Pagination
- Each page shows exactly 5 products
- Use Next/Previous buttons to navigate
- Use page numbers for direct access
- Current page is highlighted

### Reset Filters
- Click "Reset" button to clear all filters
- Returns to showing all products

## Database Schema

### Users Table
- id (INT, PK, Auto)
- name (VARCHAR)
- email (VARCHAR, UNIQUE)
- password (VARCHAR)

### Categories Table
- id (INT, PK, Auto)
- name (VARCHAR)

### Products Table
- id (INT, PK, Auto)
- name (VARCHAR)
- price (DOUBLE)
- image (VARCHAR)
- description (TEXT)
- category_id (INT, FK)

### Orders Table
- id (INT, PK, Auto)
- user_id (INT, FK)
- total_price (DOUBLE)
- created_at (TIMESTAMP)

### OrderItems Table
- id (INT, PK, Auto)
- order_id (INT, FK)
- product_id (INT, FK)
- name (VARCHAR)
- price (DOUBLE)
- quantity (INT)

## Sample Data

The application automatically initializes 20 sample products across 4 categories:
- **Electronics**: Laptops, phones, accessories
- **Clothing**: T-shirts, jeans, jackets, shoes
- **Books**: Programming and development books
- **Furniture**: Tables, chairs, beds, shelves

## API Endpoints

### Main Endpoint
```
GET / 
Parameters:
  - page: Page number (default: 0)
  - pageSize: Items per page (default: 5)
  - keyword: Search keyword
  - categoryId: Category filter ID
  - sortBy: Sort field (id, price, name) (default: id)
  - sortDirection: asc or desc (default: asc)
```

## Responsive Design

The application is fully responsive:
- Desktop view: Multi-column grid layout
- Tablet view: 2-3 column layout
- Mobile view: Single column layout

## Styling Features

- Gradient background colors
- Smooth animations and transitions
- Card-based product layout
- Professional color scheme (purple/blue)
- Hover effects on products and buttons
- Clear visual hierarchy

## Future Enhancements

- User authentication and registration
- Shopping cart functionality
- Order management
- Product reviews and ratings
- Admin panel for product management
- Payment integration

## Troubleshooting

### Database Connection Issues
- Ensure MySQL is running
- Check database credentials in application.properties
- Verify database exists

### Port Already in Use
- Default port is 8080
- Change in application.properties: `server.port=8081`

### No Products Displayed
- Check database connection
- Verify DataInitializer ran successfully
- Check database has data

## Author
LebaOngoc2092

## License
MIT

---

**Status**: ✅ All requirements completed successfully
