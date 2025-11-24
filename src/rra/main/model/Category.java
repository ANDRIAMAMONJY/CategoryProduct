package main.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Category {
    private String name;
    private String description;
    private List<Category> subCategories = new ArrayList<>();
    private List<Product> products = new ArrayList<>();


    public Category(String name, String description) {
        this.name = name;
        this.description = description;
    }


    public String getName() { return name; }
    public String getDescription() { return description; }
    public List<Category> getSubCategories() { return subCategories; }
    public List<Product> getProducts() { return products; }


    public void addSubCategory(Category category) { subCategories.add(category); }
    public void addProduct(Product product) { products.add(product); }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Category category = (Category) o;
        return Objects.equals(name, category.name) && Objects.equals(description, category.description) && Objects.equals(subCategories, category.subCategories) && Objects.equals(products, category.products);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, description, subCategories, products);
    }


    @Override
    public String toString() {
        return "Category{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", subCategories=" + subCategories +
                ", products=" + products +
                '}';
    }
}
