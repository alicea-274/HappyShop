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
    }

    @Test
    void testProductCopyMethod() {
        Product origP = new Product("0001", "toast", "0003.jpg", 15.19, 100);
        Product newP = origP.getCopy();

        assertNotSame(origP, newP);
    }
}