import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class ServiceTest {

    @Test
    void addItemToCart() {
        Service service = new Service(java.util.Locale.ENGLISH);
        Item item = new Item("Test Item");
        item.setPrice(10.0);
        item.setQuantity(2);
        service.addItemToCart(item);
        assertEquals(1, service.getShoppingCart().size());
    }

    @Test
    void getShoppingCart() {
        Service service = new Service(java.util.Locale.ENGLISH);
        Item item1 = new Item("Test Item 1");
        item1.setPrice(10.0);
        item1.setQuantity(2);
        Item item2 = new Item("Test Item 2");
        item2.setPrice(5.0);
        item2.setQuantity(3);
        service.addItemToCart(item1);
        service.addItemToCart(item2);
        assertEquals("Test Item 1", service.getShoppingCart().get(0).getName());
        assertEquals("Test Item 2", service.getShoppingCart().get(1).getName());
    }

    @Test
    void calculateTotal() {
        Service service = new Service(java.util.Locale.ENGLISH);
        Item item1 = new Item("Test Item 1");
        item1.setPrice(10.0);
        item1.setQuantity(2);
        Item item2 = new Item("Test Item 2");
        item2.setPrice(5.0);
        item2.setQuantity(3);
        service.addItemToCart(item1);
        service.addItemToCart(item2);
        assertEquals(35.0, service.calculateTotal(), 0.01);
    }

    @Test
    void clearCart() {
        Service service = new Service(java.util.Locale.ENGLISH);
        Item item = new Item("Test Item");
        item.setPrice(10.0);
        item.setQuantity(2);
        service.addItemToCart(item);
        service.clearCart();
        assertTrue(service.getShoppingCart().isEmpty());
    }


}