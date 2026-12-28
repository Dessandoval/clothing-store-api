# Clothing Store

A Spring Boot e-commerce backend application that lets shoppers browse products and place orders while giving administrators role-protected catalog management (`@PreAuthorize`).

## Features

- **Users:** Browse categories, filter and search products, view category product listings, and create orders.
- **Admins:** Create, update, and delete categories and products (including pricing and stock updates), guarded by role-based access control.

## How to run it

1. **Configure MySQL:** Create the database schema and update your datasource properties (`url`, `username`, `password`) and active Spring profile.
2. **Run the Application:** Start the Spring Boot app from IntelliJ.
3. **Verify Endpoints:** Test read, search, admin mutations, and error responses (`400`/`404`) in Insomnia, and cross-check counts/rows in MySQL Workbench.

## Screenshots

![Screenshot 2026-12-28 112311.png](images/Screenshot%202026-12-28%20112311.png)

![Another screen](images/[another-screen].png)

## Interesting code

[One piece of code you're proud of, and a sentence about why.]

```java
[your code here]
```

## Author

Destiny Sandoval, Year Up Java Academy