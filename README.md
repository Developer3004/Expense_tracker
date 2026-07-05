# Expense Tracker Application

A professional, full-stack web application designed to help users track their daily income and expenses efficiently. This application offers a secure environment for financial management and provides insightful analytics through visual data representation.

## 🚀 Key Features

* **User Authentication**: Secure registration and login system ensuring user data privacy.
* **Transaction Management**: Users can easily add, view, and categorize financial records.
* **Financial Analytics**: 
    * **Visual Data**: Real-time Pie charts visualizing Income and Expense distribution using Chart.js.
    * **Advanced Filtering**: Easily filter transactions by specific categories and date ranges.
    * **Comparative Insight**: A 2x2 grid layout providing a comprehensive view of both filtered search results and overall financial history.
* **Modern UI**: Sleek, dark-themed dashboard featuring Glassmorphism design principles for a premium user experience.

## 🛠 Tech Stack

* **Backend**: Java, Spring Boot 3.5.16
* **Database**: MySQL
* **ORM**: Spring Data JPA/Hibernate
* **Frontend**: JavaServer Pages (JSP), JSTL, Chart.js
* **Styling**: Custom CSS with Glassmorphism effects
* **Dependencies**: Lombok (boilerplate reduction), Jakarta Validation (input security)

## 📋 Prerequisites

* **Java**: JDK 17 or higher
* **Database**: MySQL Server
* **Build Tool**: Maven

## ⚙️ Setup Instructions

1.  **Clone the repository**:
    ```bash
    git clone <your-repo-url>
    ```

2.  **Configure Database**:
    Update `src/main/resources/application.properties` with your MySQL credentials:
    ```properties
    spring.datasource.username=your_username
    spring.datasource.password=your_password
    ```

3.  **Build and Run**:
    Run the application using Maven:
    ```bash
    mvn spring-boot:run
    ```

4.  **Access the App**:
    Open your browser and navigate to `http://localhost:8080/login`.

## 📈 Architecture Overview
The application follows the Model-View-Controller (MVC) pattern, ensuring a clean separation between the database layer, service logic, and the UI, which facilitates scalability and maintainability.



## 🤝 Contributing
Contributions are welcome! Please feel free to submit a Pull Request or open an issue if you encounter any bugs.

---
*Developed by Karan.*
