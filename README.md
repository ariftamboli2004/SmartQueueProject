Smart Queue Management System

A console-based Smart Queue Management System built using Core Java, JDBC, and MySQL.
This project manages customer queues using a priority-based system instead of a normal first-come-first-serve approach.

The system allows users to add customers, generate tokens automatically, assign priorities, and display the queue in the correct serving order.

Features
Add customer to queue
Automatic token generation
Priority-based queue management
FIFO handling for same priority customers
Show current queue
MySQL database integration using JDBC
Menu-driven console interface
How it Works
Each customer gets a unique token number
Customers can have:
Normal Priority (1)
Urgent Priority (2)
Urgent customers are served first
If priorities are same, customers are served based on arrival time

Example:
If:

Aman → Priority 1
Arif → Priority 2
Rahul → Priority 1

Then queue order becomes:
Arif → Aman → Rahul

Technologies Used
Core Java
JDBC
MySQL
VS Code
Database

The project uses MySQL database with tables for:

Customer details
Queue status
Arrival time tracking
Concepts Used
JDBC Connectivity
SQL Queries
PreparedStatement
ResultSet
Priority Queue Logic
CRUD Operations
Menu-driven programming
OOP concepts
Challenges Faced

While building the project, I faced issues related to:

JDBC driver loading
MySQL connector setup
Classpath configuration

These issues were solved by correctly configuring the MySQL Connector/J library and runtime classpath.

Future Improvements
Waiting time estimation
GUI interface
Multiple service counters
Web-based version
Admin dashboard
Learning Outcome

This project helped me understand:

Java and MySQL integration
Real-world queue handling logic
SQL query execution using JDBC
Project structure and debugging
Author

Arif Tamboli
