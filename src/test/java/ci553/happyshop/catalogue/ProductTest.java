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

        assertNotSame(origP, newP);

        //assertNotSame(origP.getProductId(), newP.getProductId());
        /*assertNotSame(origP.getProductDescription(), newP.getProductDescription());
        assertNotSame(origP.getProductImageName(), newP.getProductImageName());
        assertNotSame(origP.getUnitPrice(), newP.getUnitPrice());
        assertNotSame(origP.getOrderedQuantity(), newP.getOrderedQuantity());
        assertNotSame(origP.getStockQuantity(), newP.getStockQuantity());*/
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

        assertNotSame(newP.getOrderedQuantity(), origP.getOrderedQuantity());
        assertSame(origP.getOrderedQuantity(),sameP.getOrderedQuantity());
    }

    @Test
    void testProductCopyManual() {
        Product origP = new Product("0001", "toast", "0003.jpg", 15.19, 100);
        Product newP = new Product(origP.getProductId(), origP.getProductDescription(), origP.getProductImageName(), origP.getUnitPrice(), origP.getOrderedQuantity(), origP.getStockQuantity());

        assertNotSame(origP, newP);
        //assertNotSame(origP.getProductId(), newP.getProductId());
    }
}