package ci553.happyshop.catalogue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void testProductCopyConstructor() {
        Product origP = new Product("0001", "toast", "0003.jpg", 15.19, 100);
        Product newP = new Product(origP);
        Product sameP = origP;

        assertNotSame(origP, newP);
        assertSame(origP, sameP);
        assertSame(origP.getOrderedQuantity(), newP.getOrderedQuantity());

        newP.setOrderedQuantity(3);
        assertEquals(1, origP.getOrderedQuantity());

        sameP.setOrderedQuantity(5);
        assertEquals(5, origP.getOrderedQuantity());

        assertNotEquals(newP.getOrderedQuantity(), origP.getOrderedQuantity());
        assertEquals(origP.getOrderedQuantity(),sameP.getOrderedQuantity());
    }

    @Test
    void testProductCopyMethod() {
        Product origP = new Product("0001", "toast", "0003.jpg", 15.19, 100);
        Product newP = origP.getCopy();
        Product sameP = origP;

        assertNotSame(origP, newP);
        assertSame(origP, sameP);
        assertSame(origP.getOrderedQuantity(), newP.getOrderedQuantity());

        newP.setOrderedQuantity(3);
        assertEquals(1, origP.getOrderedQuantity());

        sameP.setOrderedQuantity(5);
        assertEquals(5, origP.getOrderedQuantity());

        assertNotEquals(newP.getOrderedQuantity(), origP.getOrderedQuantity());
        assertEquals(origP.getOrderedQuantity(),sameP.getOrderedQuantity());
    }

    @Test
    void testProductCopyManual() {
        Product origP = new Product("0001", "toast", "0003.jpg", 15.19, 100);
        Product newP = new Product(origP.getProductId(), origP.getProductDescription(), origP.getProductImageName(), origP.getUnitPrice(), origP.getOrderedQuantity(), origP.getStockQuantity());
        Product sameP = origP;

        assertNotSame(origP, newP);
        assertSame(origP, sameP);
        assertSame(origP.getOrderedQuantity(), newP.getOrderedQuantity());

        newP.setOrderedQuantity(3);
        assertEquals(1, origP.getOrderedQuantity());

        sameP.setOrderedQuantity(5);
        assertEquals(5, origP.getOrderedQuantity());

        assertNotEquals(newP.getOrderedQuantity(), origP.getOrderedQuantity());
        assertEquals(origP.getOrderedQuantity(),sameP.getOrderedQuantity());
    }
}