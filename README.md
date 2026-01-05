# ✈️ WanderLust - Online Travel Booking Platform

A professional and elegant Online Travel Booking Platform built with **Spring Boot** and **Vanilla JavaScript**. This application enables Users to book Flights, Hotels, and Rental Cars, while providing robust dashboards for Travel Agents and Administrators.

![License](https://img.shields.io/badge/license-MIT-blue.svg)
![Java](https://img.shields.io/badge/Java-17%2B-orange.svg)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green.svg)

## 🌟 Features

*   **Role-Based Access Control**:
    *   **Admin**: User management, Listing approvals, System settings.
    *   **Travel Agent**: Create and manage listings (Flight, Hotel, Car).
    *   **Traveler**: Browse approved listings, Book trips, View booking history.
*   **Dynamic Listings**: Support for multiple listing types using JPA Inheritance strategies.
*   **Modern UI**: "Glassmorphism" design aesthetic, responsive layout, and interactive dashboards.
*   **RESTful API**: Fully documented API endpoints for frontend-backend communication.

## 🛠️ specific Tech Stack

*   **Backend**: Java, Spring Boot (Web, Data JPA), MySQL
*   **Frontend**: HTML5, CSS3 (Modern features), Vanilla JavaScript (ES6+)
*   **Build Tool**: Maven

## 📂 Project Structure

```bash
travel-booking/
├── src/
│   ├── main/
│   │   ├── java/com/travel/travel_booking/
│   │   │   ├── config/          # Security & App Config
│   │   │   ├── controller/      # REST Controllers
│   │   │   ├── model/           # JPA Entities (User, Listing, Booking)
│   │   │   ├── repository/      # Data Access Layer
│   │   │   └── service/         # Business Logic
│   │   └── resources/
│   │       ├── static/          # Frontend Assets
│   │       │   ├── css/         # Stylesheets
│   │       │   ├── js/          # Application Logic
│   │       │   └── *.html       # Views (Dashboards, Login, etc.)
│   │       └── application.properties
└── pom.xml                      # Maven Dependencies
```

## 🚀 Getting Started

Follow these instructions to get a copy of the project up and running on your local machine.

### Prerequisites

*   [Java JDK 17+](https://www.oracle.com/java/technologies/downloads/)
*   [MySQL Server](https://dev.mysql.com/downloads/mysql/)
*   [Git](https://git-scm.com/)

### Installation

1.  **Clone the repository**
    ```bash
    git clone https://github.com/yourusername/travel-booking.git
    cd travel-booking
    ```

2.  **Configure Database**
    *   Create a MySQL database named `travel_booking`.
    *   Open `src/main/resources/application.properties` and update your MySQL credentials:
        ```properties
        spring.datasource.url=jdbc:mysql://localhost:3306/travel_booking?createDatabaseIfNotExist=true
        spring.datasource.username=root
        spring.datasource.password=root
        ```

3.  **Build and Run**
    *   **Using Windows (CMD/PowerShell)**:
        ```bash
        ./mvnw spring-boot:run
        ```
    *   **Using Linux/Mac**:
        ```bash
        chmod +x mvnw
        ./mvnw spring-boot:run
        ```

4.  **Access the Application**
    *   Open your browser and navigate to: [http://localhost:8080](http://localhost:8080)

## 📖 Usage Guide

1.  **Launch**: Open the landing page.
2.  **Register**: Create an account. Select **Agent** to create listings or **Traveler** to book.
3.  **Agent Workflow**: Log in -> Agent Dashboard -> "New Flight/Hotel/Car".
4.  **Admin Workflow**: Log in (as Admin role) -> Admin Dashboard -> Approve pending listings.
5.  **Traveler Workflow**: Log in -> Browse -> Book Now -> View "My Bookings".

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1.  Fork the Project
2.  Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3.  Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4.  Push to the Branch (`git push origin feature/AmazingFeature`)
5.  Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
