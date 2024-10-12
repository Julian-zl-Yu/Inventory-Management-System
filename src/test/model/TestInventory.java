package model;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestInventory {
    private Item testItem1;
    private Item testItem2;
    private Inventory testInventory;

    @BeforeEach
    void runBefore() {
        testItem1 = new Item("Box", 5, 1);
        testItem2 = new Item("Bottle", 10, 2);
        testInventory = new Inventory();
    }

    @Test
    void testConstructor() {
        assertEquals(0, testInventory.getSize());
    }

    @Test
    void testAddItemToList() {
        testInventory.addItemToList(testItem1);
        assertEquals(1, testInventory.getSize());
        assertEquals(testItem1, testInventory.getItem(0));

        testInventory.addItemToList(testItem2);
        assertEquals(2, testInventory.getSize());
        assertEquals(testItem1, testInventory.getItem(0));
        assertEquals(testItem2, testInventory.getItem(1));

        Item checkRepeatedItem = testInventory.addItemToList(testItem1);
        assertEquals(null, checkRepeatedItem);
        assertEquals(2, testInventory.getSize());
        assertEquals(testItem1, testInventory.getItem(0));
        assertEquals(testItem2, testInventory.getItem(1));
    }

    @Test
    void testRemoveItemFromList() {
        Item testItem3 = new Item("Pen", 1, 1);

        testInventory.addItemToList(testItem1);
        testInventory.addItemToList(testItem2);
        testInventory.addItemToList(testItem3);
        assertEquals(3, testInventory.getSize());
        assertEquals(testItem1, testInventory.getItem(0));
        assertEquals(testItem2, testInventory.getItem(1));
        assertEquals(testItem3, testInventory.getItem(2));

        Item hasSameItem = testInventory.removeItemFromList(testItem2);
        assertEquals(testItem2, hasSameItem);
        assertEquals(2, testInventory.getSize());
        assertEquals(testItem1, testInventory.getItem(0));
        assertEquals(testItem3, testInventory.getItem(1));

        Item noSuchItem = testInventory.removeItemFromList(testItem2);
        assertEquals(null, noSuchItem);
        assertEquals(2, testInventory.getSize());
        assertEquals(testItem1, testInventory.getItem(0));
        assertEquals(testItem3, testInventory.getItem(1));
    }

    @Test 
    void testGetIndex() {
        assertEquals(-1, this.testInventory.getIndex(testItem1));

        Item testItem3 = new Item("Pen", 1, 1);

        testInventory.addItemToList(testItem1);
        testInventory.addItemToList(testItem2);
        testInventory.addItemToList(testItem3);

        assertEquals(0, this.testInventory.getIndex(testItem1));
        assertEquals(1, this.testInventory.getIndex(testItem2));
        assertEquals(2, this.testInventory.getIndex(testItem3));
    }





    @Test
    void testSearchItemFromList() {
        testInventory.addItemToList(testItem1);
        testInventory.addItemToList(testItem2);

        Item itemFound = testInventory.searchItemFromList("Box");
        assertEquals(testItem1, itemFound);

        Item itemNotFound = testInventory.searchItemFromList("Glasses");
        assertEquals(null, itemNotFound);
    }

    @Test
    void testGetters() {
        testInventory.addItemToList(testItem1);
        testInventory.addItemToList(testItem2);
        ArrayList<Item> testList = new ArrayList<Item>();
        testList.add(testItem1);
        testList.add(testItem2);

        assertEquals(testList, testInventory.getItemList());
        assertEquals(2, testInventory.getSize());
        assertEquals(testItem1, testInventory.getItem(0));
    }





}
