package test;

import main.model.Category;
import main.service.CategoryService;
import org.junit.Before;
import org.junit.Test;


import static org.junit.Assert.*;

public class CategoryServiceTest {


    private CategoryService categoryService;
    private Category c1;
    private Category c2;


    @Before
    public void setUp() {
        categoryService = new CategoryService();
        c1 = new Category("Informatique", "Tout le matériel informatique");
        c2 = new Category("Accessoires", "Périphériques et accessoires");
        categoryService.addCategory(c1);
    }


    @Test
    public void testAddCategory() {
        categoryService.addCategory(c2);
        assertEquals(2, categoryService.getAll().size());
    }


    @Test
    public void testFindCategory() {
        Category found = categoryService.findCategory("Informatique");
        assertNotNull(found);
        assertEquals("Informatique", found.getName());
    }


    @Test
    public void testRemoveCategory() {
        categoryService.removeCategory("Informatique");
        assertNull(categoryService.findCategory("Informatique"));
    }
}
