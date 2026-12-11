# GoTrip Ticket Web App

A Spring Boot and Thymeleaf web application for booking tickets and viewing confirmed ticket details through the Ticket Booking REST API.

## Features

- Responsive GoTrip booking interface
- Passenger and journey booking form
- Ticket registration through a backend REST API
- Ticket lookup by Ticket ID
- Confirmed boarding-pass view
- Invalid-ticket display
- Bootstrap 5 and Bootstrap Icons UI

## Technology Stack

- Java 21
- Spring Boot 4.2.0
- Spring MVC
- Thymeleaf
- Spring WebFlux `WebClient`
- Bootstrap 5
- Maven

## Project Structure

```text
src/main/java/com/telusko/ticketWebApp/
├── web/                 MVC controllers
├── service/             REST API communication
└── model/               Passenger and Ticket models

src/main/resources/
├── application.properties
└── templates/
    ├── index.html       Booking page
    ├── ticket-form.html Ticket search page
    └── ticket-info.html Ticket details/error page
```

## Prerequisites

- JDK 21
- Maven 3.9 or a newer compatible version
- The Ticket Booking REST API project running on port `8585`
- MySQL configured for the REST API project

## Start the Backend API

This web application depends on the `SpringRestApi005TicketBooking` REST API.

Start the backend API first. It should be available at:

```text
http://localhost:8585/TicketBookingApp
```

See the backend API README for MySQL setup and API configuration.

## Run the Web Application

From this project directory, run:

```powershell
.\mvnw.cmd spring-boot:run
```

Or, if Maven is installed:

```powershell
mvn spring-boot:run
```

The web application runs at:

```text
http://localhost:8283
```

## Application Pages

### Booking Page

```text
http://localhost:8283/telusko/passenger-form
```

Enter:

- Ticket ID
- Passenger name
- Departure city
- Arrival city
- Journey date
- Ticket price

Submitting the form sends the passenger details to:

```text
POST http://localhost:8585/TicketBookingApp/Ticket-Booking-App/register-passenger
```

After a successful booking, the page displays the returned Ticket ID.

### Ticket Search Page

```text
http://localhost:8283/telusko/ticket-form
```

Enter the Ticket ID to retrieve ticket information.

The lookup calls:

```text
GET http://localhost:8585/TicketBookingApp/Ticket-Booking-App/get-ticket/{ticketNumber}
```

### Ticket Information Page

The ticket page shows:

- Ticket number
- Ticket status
- Passenger name
- Departure city
- Arrival city
- Journey date
- Ticket price

If a Ticket ID is not found, the application displays a ticket-not-found page with the entered number.

## REST API Integration

The REST API URLs are configured in `ITicketImp`:

```text
POST http://localhost:8585/TicketBookingApp/Ticket-Booking-App/register-passenger
GET  http://localhost:8585/TicketBookingApp/Ticket-Booking-App/get-ticket/{ticketNumber}
```

The service uses `WebClient` for synchronous communication with the backend API:

```java
.retrieve()
.bodyToMono(Integer.class)
.block();
```

## Configuration

The web application's current configuration is in `src/main/resources/application.properties`:

```properties
server.port=8283
spring.thymeleaf.prefix=classpath:/templates/
spring.thymeleaf.suffix=.html
spring.thymeleaf.cache=false
```

To use a different Ticket Booking REST API host or port, update the URL values in `ITicketImp`.

## Running Both Applications

Run the projects in separate terminals:

1. Start MySQL.
2. Start the Ticket Booking REST API on port `8585`.
3. Start this GoTrip web application on port `8283`.
4. Open `http://localhost:8283/telusko/passenger-form`.
