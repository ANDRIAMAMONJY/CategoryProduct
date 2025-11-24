package main.launcher;

import main.model.Category;
import main.model.Product;
import main.service.CartService;
import main.service.CategoryService;
import main.service.ProductService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ProductService productService = new ProductService();
        CategoryService categoryService = new CategoryService();


        // Produits
        Product p1 = new Product("Laptop", 1200.0, 5);
        Product p2 = new Product("Souris", 25.0, 50);


        // Catégories
        Category c1 = new Category("Informatique", "Tout le matériel informatique");
        Category c2 = new Category("Accessoires", "Périphériques et accessoires");


        // Ajouts
        c1.addProduct(p1);
        c1.addSubCategory(c2);
        c2.addProduct(p2);


        categoryService.addCategory(c1);
        categoryService.addCategory(c2);


        System.out.println("=== Catalogue ===");
        categoryService.getAll().forEach(System.out::println);

        System.out.println("\n=== Cart ===");

        CartService cartService = new CartService();


        cartService.addProduct(p1, 1);
        cartService.addProduct(p2, 2);
        cartService.displayCart();
        cartService.displayTotalPrice();


        cartService.updateProduct("Souris", 3);
        cartService.displayCart();
        cartService.displayTotalPrice();


        cartService.removeProduct("Laptop");
        cartService.displayCart();
        cartService.displayTotalPrice();
    }
}