package main.service;


import main.model.Category;

import java.util.ArrayList;
import java.util.List;


public class CategoryService {
    private final List<Category> categories = new ArrayList<>();


    public void addCategory(Category c) {
        categories.add(c);
    }

    public void removeCategory(String name) {
        categories.removeIf(c -> c.getName().equalsIgnoreCase(name));
    }

    public Category findCategory(String name) {
        return categories.stream().filter(c -> c.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public List<Category> getAll() { return categories; }
}
