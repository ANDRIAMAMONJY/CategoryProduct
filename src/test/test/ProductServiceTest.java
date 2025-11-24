package test;

import main.model.Product;
import main.service.ProductService;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class ProductServiceTest {


    private ProductService productService;
    private Product p1;
    private Product p2;


    @Before
    public void setUp() {
        productService = new ProductService();
        p1 = new Product("Laptop", 1200.0, 5);
        p2 = new Product("Souris", 25.0, 50);
        productService.addProduct(p1);
    }


    @Test
    public void testAddProduct() {
        productService.addProduct(p2);
        assertEquals(2, productService.getAll().size());
    }


    @Test
    public void testFindProduct() {
        Product found = productService.findProduct("Laptop");
        assertNotNull(found);
        assertEquals("Laptop", found.getName());
    }


    @Test
    public void testRemoveProduct() {
        productService.removeProduct("Laptop");
        assertNull(productService.findProduct("Laptop"));
    }
}
