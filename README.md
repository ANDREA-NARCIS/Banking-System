**Banking System**

Banking System is a Java Maven project that simulates a basic banking application. It allows users to create customers, create accounts, deposit/withdraw money, check balances, and view transaction history. The project uses JPA/Hibernate for persistence, so all data is stored in a MySQL database.

**Features**
Create Customer – Add new customers with name and email.
Create Account – Create bank accounts for customers with initial balance 0.
Deposit Money – Add funds to an account.
Withdraw Money – Withdraw funds from an account with balance check.
Check Balance – View the current balance of any account.
Transaction History – See a full list of deposits and withdrawals with timestamps.
Persistent Storage – Data is saved in MySQL using JPA/Hibernate, tables are auto-generated.
Interactive Menu – Console-based menu for easy interaction.

**Project Structure**
banking-system/
├─ src/
│  ├─ main/
│  │  ├─ java/
│  │  │  └─ com/banking/
│  │  │     ├─ models/       # Customer, Account, Transaction entities
│  │  │     ├─ services/     # BankService logic
│  │  │     ├─ utils/        # DB utility classes
│  │  │     └─ Main.java     # Entry point with interactive menu
│  └─ resources/
│     └─ META-INF/
│        └─ persistence.xml  # JPA persistence configuration
├─ pom.xml
└─ README.md

**Database Setup**
Create an empty MySQL database, e.g.:
CREATE DATABASE banking_db;
Configure persistence.xml:

**Update username, password, and database URL if needed:**
<property name="jakarta.persistence.jdbc.url" value="jdbc:mysql://localhost:3306/banking_db"/>
<property name="jakarta.persistence.jdbc.user" value="root"/>
<property name="jakarta.persistence.jdbc.password" value="yourpassword"/>

**Run the application. Hibernate will automatically create tables:**
Customer
Account
Transaction

**How to Run**
Clone the repository:
git clone https://github.com/ANDREA-NARCIS/Banking-System.git

Navigate to project folder:
cd Banking-System/banking-system

Build with Maven:
mvn clean install

Run the application:
mvn exec:java -Dexec.mainClass="com.banking.Main"

Use the interactive menu to perform banking operations.

<img width="783" height="425" alt="image" src="https://github.com/user-attachments/assets/32dedf0a-cac6-4a4f-93b2-261316f5f2c7" />


**Technologies Used**
Java 17
Maven
JPA / Hibernate
MySQL
Console-based Interactive Menu
Future Enhancements
Add auto-generated Customer and Account IDs.
Implement user authentication.
Add fund transfer between accounts.
Create a GUI version using JavaFX or Swing.
