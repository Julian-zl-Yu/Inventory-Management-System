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
        assertEquals(10, testItem.getPrice());
        assertEquals(2, testItem.getQuantity());
    }

}
