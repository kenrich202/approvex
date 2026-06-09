# ApproveX - University Digital Approval System

ApproveX is a modern, high-performance web application designed to digitalize and automate university approval workflows. It replaces paper-routing delays for leaves, permissions, sponsorships, and certificates with a secure, multi-tier digital signature ledger.

---

## 🌟 Key Features

* **Multi-Role Dashboards**: Custom interfaces with specific action centers for **Students**, **Faculty Advisors**, **Heads of Departments (HOD)**, and **Administrators**.
* **Dynamic Visual Timelines**: Real-time linear steppers tracking request statuses from submission to final approval, with remarks displayed dynamically on hover.
* **Interactive Statistics**: Beautiful dashboard metrics featuring a Chart.js-powered live application ratios doughnut chart.
* **Granular Role Security**: Endpoint authorization constraints powered by Spring Security to prevent unauthorized approvals.
* **Approval Audit Log**: Chronological database ledger recording every decision timestamp, author, status, and comment.
* **Dynamic Workflow Routing**: 
  * *Leave Requests*: Auto-closes at Faculty level.
  * *Lab Access/Certificates*: Auto-closes at HOD level.
  * *Event/Sponsorships*: Passes through the full Student ➔ Faculty ➔ HOD ➔ Admin sequence.
* **Multi-Tenant Scoping**: Faculty and HODs only see and review requests belonging to students within their matching department.

---

## 🛠️ Technology Stack

* **Backend**: Java (Spring Boot, Spring Security, Spring Data JPA)
* **Frontend**: HTML5, Thymeleaf, Tailwind CSS (CDN-configured), Chart.js
* **Database**: MySQL (with automatic schema creation and migrations)
* **Build System**: Maven

---

## 🚀 Local Setup Instructions

### Prerequisites
* Java JDK 17 or higher
* MySQL Server running locally
* Maven installed

### 1. Database Setup
Create a schema named `approvex` in your local MySQL instance:
```sql
CREATE DATABASE approvex;
```
Verify the credentials in `src/main/resources/application.properties` match your local MySQL configuration.

### 2. Run the Application
Open a terminal in the root folder and run:
```bash
mvn spring-boot:run
```
The application will launch on [http://localhost:8080](http://localhost:8080).

### 3. Demo Accounts
You can register new users or sign in using default accounts seeded in the database.
