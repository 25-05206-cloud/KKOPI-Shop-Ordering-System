# KKOPI Shop Ordering and Management System

Console-based Java application (no internet needed).

## Compile and run
    javac *.java
    java Kkopimain

## Default staff accounts (for testing)
| Role     | Username | Password |
|----------|----------|----------|
| Admin    | admin    | admin123 |
| Employee | employee | emp123   |

Customers do not need to log in: choose [1] Customer Order from the main menu.

## Flow
Customer places order (Pending) -> Employee sets it to Preparing -> Employee
processes payment (stock deducted, receipt printed, order Completed).
Admin manages products, inventory, sales, transactions, and accounts.

Note: data is kept in memory only; it resets when the program closes.
