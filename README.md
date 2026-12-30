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

![Screenshot 2026-12-29 130800.png](images/Screenshot%202026-12-29%20130800.png)

![Screenshot 2026-12-30 085918.png](images/Screenshot%202026-12-30%20085918.png)

![Screenshot 2026-12-30 085946.png](images/Screenshot%202026-12-30%20085946.png)

![Screenshot 2026-12-30 090120.png](images/Screenshot%202026-12-30%20090120.png)

![Screenshot 2026-12-30 090148.png](images/Screenshot%202026-12-30%20090148.png)

## Interesting code

This was a simple code that took my awhile to get due the check failing. this code checks if the item is already in the cart, either adds it or bumps the count by one, and then hands back the whole updated cart.

```java
  public ShoppingCart addProduct(int userId, int productId) {
    CartItem existing = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

    if (existing == null)
    {
        CartItem newItem = new CartItem();
        newItem.setUserId(userId);
        newItem.setProductId(productId);
        newItem.setQuantity(1);
        shoppingCartRepository.save(newItem);
    }
    else
    {
        existing.setQuantity(existing.getQuantity() + 1);
        shoppingCartRepository.save(existing);
    }

    return getByUserId(userId);
}
```

## Author

Destiny Sandoval, Year Up Java Academy