# Online Bidding System (Basic)
Simple Java (JSP + Servlets) web app skeleton ready for Tomcat + MySQL.

## Project structure
- src/com/obs/dao/DBConnection.java
- src/com/obs/dao/UserDAO.java
- src/com/obs/dao/ProductDAO.java
- src/com/obs/model/Product.java
- src/com/obs/model/User.java
- WebContent/*.jsp
- WebContent/WEB-INF/web.xml
- sql/schema.sql

## Database
- Database name: bidding_system
- MySQL user: root
- MySQL password: (empty)

To setup:
1. Create the database and tables:
   - Run `sql/schema.sql` in your MySQL (e.g., via XAMPP phpMyAdmin or mysql CLI).
2. Import project into Eclipse as a Dynamic Web Project (or use IntelliJ).
3. Configure Tomcat (9+), build, and run.
4. Access: http://localhost:8080/online-bidding-system-basic/

## Notes
- This is a minimal academic-level skeleton intended for demonstration.
- Passwords are stored in plain text for simplicity; do not use in production.
