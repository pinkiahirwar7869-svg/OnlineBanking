
# Online Banking Web Application

Java, JDBC, Servlets, JSP, MySQL | MVC pattern

## Features
- Account creation, login, logout
- Deposit, withdrawal, fund transfer, transaction history
- Fund transfer uses JDBC transactions (commit/rollback) with row locking
- Security: PreparedStatements, BCrypt password hashing, session management, CSRF tokens, HttpOnly cookies

## Tech Stack
Java 17, Servlets 4.0, JSP/JSTL, MySQL 8, Maven, Tomcat 9, NetBeans

## Setup
1. Run `schema.sql` in MySQL.
2. Set your DB password in `com.bank.util.DBConnection`.
3. Build with Maven and deploy the WAR on Tomcat 9.
4. Open http://localhost:8080/OnlineBanking/

## Project Structure
model, dao, service, controller, filter, util + JSP views in WEB-INF/views