package main.service;

import main.model.Cart;
import main.model.Product;

public class CartService {
    private final Cart cart = new Cart();


    public void addProduct(Product product, int quantity) {
        cart.addProduct(product, quantity);
    }

    public void removeProduct(String name) {
        cart.removeProduct(name);
    }

    public void updateProduct(String name, int qty) {
        cart.updateQuantity(name, qty);
    }

    public void displayCart() {
        System.out.println(cart);
    }

    public double getTotalPrice() {
        if ( cart.getTotal() < 1 ) {
            return 0L;
        } else {
            return cart.getTotal();
        }
    }

    public void displayTotalPrice() {
        System.out.printf("Total price: $%.2f%n\n", getTotalPrice());
    }
}
