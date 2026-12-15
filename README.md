

# All Staff

Welcome to **All Staff**!

All Staff is a full-stack employee management system designed to streamline employee management, scheduling, time tracking, and payroll calculations.

The application provides administrative functionality for managing employee records, monitoring working hours, enforcing schedule-based clock-in and clock-out restrictions, and calculating weekly payroll. It also features a database-backed time simulation system that allows time to progress at accelerated speeds for testing scheduling and time-tracking functionality.

This repository contains the source code and documentation for the All Staff application.

---

## Table of Contents

- [Features](#features)
  - [Employee Management](#employee-management)
  - [Employee Scheduling & Time Tracking](#employee-scheduling-and-time-tracking)
  - [Weekly Payroll](#weekly-payroll)
  - [Time Simulation](#time-simulation)
  - [Security](#security)
- [Technologies Used](#technologies-used)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Installation](#installation)
- [Application Overview](#application-overview)
- [Screenshots](#screenshots)
- [Future Improvements](#future-improvements)
- [Author](#author)

---

## Features

##### Employee Management

- Create and manage employee records.
- Update employee information, including job positions and hourly pay rates.
- Temporarily deactivate employees.

##### Employee Scheduling and Time Tracking

- Manage employee work schedules.
- Enforce schedule-based clock-in and clock-out restrictions.
- Track employee working hours through clock-in and clock-out functionality.

##### Weekly Payroll

- Calculate weekly payroll based on employee hours worked and individual hourly pay rates.
- Use recorded time-tracking data to determine employee earnings.

##### Time Simulation

- Implement a database-backed time simulation system using PostgreSQL as the authoritative time source.
- Support accelerated time progression at 4x and 8x speeds.
- Allow scheduling and time-tracking functionality to operate using simulated time.

##### Security

- Secure administrative access using Spring Security.
- Protect user credentials through BCrypt password hashing.

---

## Technologies Used

- **Java:** Backend application development.
- **Spring Boot:** Backend application framework.
- **Spring Security:** Authentication and access control.
- **Thymeleaf:** Server-side rendering.
- **PostgreSQL:** Relational database management and time simulation.
- **JavaScript:** Client-side functionality.
- **HTML:** Web page structure.
- **CSS:** Styling and presentation.

---

## Getting Started

Before running the application, ensure that all required software and dependencies are installed and properly configured.

### Prerequisites

The following software is required to run the application:

- Java JDK
- PostgreSQL
- Maven 
- Spring Tools Eclipse (STS)

### Installation

To get started, follow the step-by-step instructions in the installation guide. It covers the installation of required software, database setup, and initial environment configuration.

**[Read the Installation Guide](INSTALLATION.md)**

---

## Application Overview

All Staff brings together employee management, scheduling, time tracking, and payroll functionality into one application.

The system uses PostgreSQL to manage employee information and provide a centralized time source for its scheduling and time simulation features. Spring Boot and Thymeleaf handle server-side application functionality and page rendering, while Spring Security provides administrative access control.

---

## Screenshots 
<img src="docs/images/app/login.png" width="450">
<img src="docs/images/app/dash.png" width="450"> 



#### Employee Management

<img src="docs/images/app/manage3.png" width="450"> 
<img src="docs/images/app/manage4.png" width="450">  
<img src="docs/images/app/manage1.png" width="450">
<img src="docs/images/app/manage2.png" width="450"> 



#### Employee Scheduling & Time Tracking

<img src="docs/images/app/sched1.png" width="450">
<img src="docs/images/app/sched2.png" width="450"> 
<img src="docs/images/app/sched3.png" width="450"> 
<img src="docs/images/app/sched4.png" width="450" height="250"> 
<img src="docs/images/app/sched5.png" width="450"> 
<img src="docs/images/app/sched6.png" width="450" height="250">  

#### Payroll

<img src="docs/images/app/pay1.png" width="450"> 
<img src="docs/images/app/pay2.png" width="450"> 

---

## Future Improvements

Potential areas for future development include:

- Enhanced authentication throughout the entire app.
- Expanded employee scheduling and shift management capabilities.
- Enhanced employee management functionality.
- Further improvements to the application interface and user experience.



---

## Author

Developed as a full-stack software development project.

