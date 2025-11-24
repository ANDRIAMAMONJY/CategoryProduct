package main.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Cart {
    private List<CartItem> items = new ArrayList<>();


    public void addProduct(Product product, int quantity) {
        for (CartItem item : items) {
            if (item.getProduct().getName().equalsIgnoreCase(product.getName())) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        items.add(new CartItem(product, quantity));
    }


    public void removeProduct(String productName) {
        items.removeIf(i -> i.getProduct().getName().equalsIgnoreCase(productName));
    }


    public void updateQuantity(String productName, int newQuantity) {
        for (CartItem item : items) {
            if (item.getProduct().getName().equalsIgnoreCase(productName)) {
                item.setQuantity(newQuantity);
                return;
            }
        }
    }


    public double getTotal() {
        return items.stream().mapToDouble(CartItem::getTotalPrice).sum();
    }


    public List<CartItem> getItems() { return items; }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cart cart = (Cart) o;
        return Objects.equals(items, cart.items);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(items);
    }


    @Override
    public String toString() {
        return "Cart{" +
                "items=" + items +
                '}';
    }
}
