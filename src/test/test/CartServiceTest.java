package test;

import main.model.Product;
import main.service.CartService;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CartServiceTest {


    private CartService cartService;
    private Product p1;
    private Product p2;


    @Before
    public void setUp() {
        cartService = new CartService();
        p1 = new Product("Laptop", 1200.0, 5);
        p2 = new Product("Souris", 25.0, 50);
    }


    @Test
    public void testAddProduct() {
        cartService.addProduct(p1, 2);
        assertEquals(2400.0, cartService.getTotalPrice(), 0.01);
    }


    @Test
    public void testUpdateProductQuantity() {
        cartService.addProduct(p1, 1);
        cartService.updateProduct("Laptop", 3);
        assertEquals(3600.0, cartService.getTotalPrice(), 0.01);
    }


    @Test
    public void testRemoveProduct() {
        cartService.addProduct(p1, 1);
        cartService.addProduct(p2, 2);
        cartService.removeProduct("Laptop");
        assertEquals(50.0, cartService.getTotalPrice(), 0.01);
    }


    @Test
    public void testEmptyCartTotal() {
        assertEquals(0.0, cartService.getTotalPrice(), 0.01);
    }


    @Test
    public void testDisplayTotalPriceOutput() {
        cartService.addProduct(p1, 1);
        cartService.addProduct(p2, 1);
        double expected = 1225.0;
        assertEquals(expected, cartService.getTotalPrice(), 0.01);
    }


    @Test
    public void testZeroTotalWithEmptyCart() {
        cartService.addProduct(p1, 0);
        assertEquals(0.0, cartService.getTotalPrice(), 0.01);
    }


    @Test
    public void testTotalPriceAfterRemoval() {
        cartService.addProduct(p1, 1);
        cartService.addProduct(p2, 1);
        cartService.removeProduct("Souris");
        assertEquals(1200.0, cartService.getTotalPrice(), 0.01);
    }
}
