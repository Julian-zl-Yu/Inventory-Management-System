package model;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestItem {
    private Item testItem;

    @BeforeEach
    void runBefore() {
        testItem = new Item("Box", 10, 2);
    }

    @Test
    void testConstructor() {
        assertEquals("Box", testItem.getName());
        assertEquals(10, testItem.getPrice(), 0.001);
        assertEquals(2, testItem.getQuantity());
    }

    @Test
    void testGetters() {
        assertEquals("Box", testItem.getName());
        assertEquals(10, testItem.getPrice(), 0.001);
        assertEquals(2, testItem.getQuantity());
    }

    @Test
    void testSetters() {
        testItem.setName("Glasses");
        testItem.setPrice(20);
        testItem.setQuantity(5);

        assertEquals("Glasses", testItem.getName());
        assertEquals(20, testItem.getPrice(), 0.001);
        assertEquals(5, testItem.getQuantity());
    }

}
