package main.service;

import main.model.Product;

import java.util.ArrayList;
import java.util.List;


public class ProductService {
    private final List<Product> products = new ArrayList<>();


    public void addProduct(Product p) {
        products.add(p);
    }

    public void removeProduct(String name) {
        products.removeIf(p -> p.getName().equalsIgnoreCase(name));
    }

    public Product findProduct(String name) {
        return products.stream().filter(p -> p.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public List<Product> getAll() { return products; }
}
