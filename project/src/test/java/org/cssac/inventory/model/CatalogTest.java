package org.cssac.inventory.model;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import org.cssac.inventory.Test;

/**
 * Conducts tests on the methods of {@link Catalog} using the custom {@link Test} assertion
 * utility, adopting the AAA pattern (Arrange, Act, Assert).
 * <p>
 * Trivial methods (e.g. standard constructors, setters, or getters) are not tested; thus only
 * methods with non-linear logic will be tested.
 */
public final class CatalogTest {

    /**
     * Prevents instantiation of new CatalogTest objects.
     *
     * @throws UnsupportedOperationException if instantiated internally or via Reflection
     */
    private CatalogTest() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("CatalogTest objects cannot be instantiated.");
    }

    /**
     * Executes the {@link Catalog} unit test suite, preventing further execution upon
     * encountering any failed assertion or unexpected exception.
     * 
     * @throws AssertionError if any unit test assertion fails
     */
    public static void execute() throws AssertionError {
        CatalogTest.testInstantiationWithValidList();
        CatalogTest.testInstantiationWithNullList();
        CatalogTest.testInstantiationWithNullItemsList();
        CatalogTest.testInstantiationCreatesIndependentList();
        CatalogTest.testInstantiationPreventsDuplicateItems();

        CatalogTest.testRecordWithValidItem();
        CatalogTest.testRecordWithNullItem();
        CatalogTest.testRecordPreventsDuplicateItems();
        CatalogTest.testRecordAddsItemToCatalog();

        CatalogTest.testFetchWithValidId();
        CatalogTest.testFetchWithNullId();
        CatalogTest.testFetchWithBlankId();
        CatalogTest.testFetchWithUnknownId();
        CatalogTest.testFetchAcceptsLowercaseId();
        CatalogTest.testFetchAcceptsWhitespaceId();

        CatalogTest.testEraseWithValidId();
        CatalogTest.testEraseWithNullId();
        CatalogTest.testEraseWithBlankId();
        CatalogTest.testEraseWithUnknownId();
        CatalogTest.testEraseAcceptsLowercaseId();
        CatalogTest.testEraseAcceptsWhitespaceId();
        CatalogTest.testEraseRemovesItemFromCatalog();

        CatalogTest.testCountUnitsOnEmptyCatalog();
        CatalogTest.testCountUnitsOnPopulatedCatalog();
    }

    /**
     * Tests {@link Catalog#Catalog(List)} constructor to validate the proper instantiation of
     * Catalog objects with a valid list of items.
     *
     * @scenario Catalog(List) is invoked with a valid items list
     * @expected the Catalog is initialized with the supplied items
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationWithValidList() throws AssertionError {
        // Arrange.
        List<Item> validList = new ArrayList<Item>();
        List<Item> expectedItems = validList;
        validList.add(new Item("LAP-001", "Huawei MateBook Laptop", 3));

        // Act.
        Catalog catalog = new Catalog(validList);
        List<Item> actualItems = catalog.getItems();

        // Assert.
        Test.doesEqual(expectedItems, actualItems);
    }

    /**
     * Tests {@link Catalog#Catalog(List)} constructor to validate the proper handling of null item
     * lists upon instantiation.
     *
     * @scenario Catalog(List) is invoked with a null list
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationWithNullList() throws AssertionError {
        // Arrange.
        List<Item> nullList = null;

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> new Catalog(nullList));
    }

    /**
     * Tests {@link Catalog#Catalog(List)} constructor to validate the proper handling of item
     * lists containing null items upon instantiation.
     *
     * @scenario Catalog(List) is invoked with a list containing a null Item
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationWithNullItemsList() throws AssertionError {
        // Arrange.
        List<Item> nullItemsList = new ArrayList<Item>();
        nullItemsList.add(null);

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> new Catalog(nullItemsList));
    }

    /**
     * Tests {@link Catalog#Catalog(List)} constructor to validate the proper creation of an
     * independent item list that does not modify the supplied list when the Catalog changes.
     *
     * @scenario Catalog(List) is invoked with a valid list, then another Item is recorded
     * @expected the supplied list remains unchanged while the Catalog's list is modified
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationCreatesIndependentList() throws AssertionError {
        // Arrange.
        List<Item> validList = new ArrayList<Item>();
        boolean expectedResult = false;
        validList.add(new Item("LAP-001", "Huawei MateBook Laptop", 3));

        // Act.
        Catalog catalog = new Catalog(validList);
        catalog.record(new Item("PHN-001", "Huawei Smartphone", 5));
        boolean actualResult = validList.equals(catalog.getItems());

        // Assert.
        Test.doesEqual(expectedResult, actualResult);
    }

    /**
     * Tests {@link Catalog#Catalog(List)} constructor to validate the proper rejection of
     * items with duplicate IDs upon instantiation.
     *
     * @scenario Catalog(List) is invoked with a list containing duplicate Item IDs
     * @expected IllegalStateException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationPreventsDuplicateItems() throws AssertionError {
        // Arrange.
        List<Item> duplicateItemsList = new ArrayList<Item>();
        duplicateItemsList.add(new Item("LAP-001", "Huawei MateBook Laptop", 3));
        duplicateItemsList.add(new Item("LAP-001", "Huawei MateBook Laptop", 3));

        // Act & Assert.
        Test.doesThrow(new IllegalStateException(), () -> new Catalog(duplicateItemsList));
    }

    /**
     * Tests {@link Catalog#record(Item)} method to validate the proper recording of valid items
     * to the Catalog.
     *
     * @scenario record(Item) is invoked with a valid Item
     * @expected the recorded Item can be fetched from the Catalog
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testRecordWithValidItem() throws AssertionError {
        // Arrange.
        Item validItem = new Item("LAP-001", "Huawei MateBook Laptop", 3);
        List<Item> validList = new ArrayList<Item>();
        Catalog catalog = new Catalog(validList);
        String expectedId = "LAP-001";

        // Act.
        catalog.record(validItem);
        String actualId = catalog.fetch(expectedId).getId();

        // Assert.
        Test.doesEqual(expectedId, actualId);
    }

    /**
     * Tests {@link Catalog#record(Item)} method to validate the proper rejection of recording
     * null items to the Catalog.
     *
     * @scenario record(Item) is invoked with a null Item
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testRecordWithNullItem() throws AssertionError {
        // Arrange.
        Item nullItem = null;
        List<Item> validList = new ArrayList<Item>();
        Catalog catalog = new Catalog(validList);

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> catalog.record(nullItem));
    }
    
    /**
     * Tests {@link Catalog#record(Item)} method to validate the proper rejection of items with
     * duplicate IDs already present in the Catalog.
     *
     * @scenario record(Item) is invoked with an Item already in the Catalog
     * @expected IllegalStateException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testRecordPreventsDuplicateItems() throws AssertionError {
        // Arrange.
        Item duplicateItem = new Item("LAP-001", "Huawei MateBook Laptop", 3);
        List<Item> validList = new ArrayList<Item>();
        Catalog catalog = new Catalog(validList);
        catalog.record(duplicateItem);

        // Act & Assert.
        Test.doesThrow(new IllegalStateException(), () -> catalog.record(duplicateItem));
    }

    /**
     * Tests {@link Catalog#record(Item)} method to validate the proper addition of an Item to
     * the Catalog's item list.
     *
     * @scenario record(Item) is invoked with a valid Item
     * @expected the item list's size increases after recording
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testRecordAddsItemToCatalog() throws AssertionError {
        // Arrange.
        Item validItem = new Item("LAP-001", "Huawei MateBook Laptop", 3);
        List<Item> validList = new ArrayList<Item>();
        Catalog catalog = new Catalog(validList);
        int expectedSize = 1;

        // Act.
        catalog.record(validItem);
        int actualSize = catalog.getItems().size();

        // Assert.
        Test.doesEqual(expectedSize, actualSize);
    }

    /**
     * Tests {@link Catalog#fetch(String)} method to validate the proper fetching of an Item
     * using a valid ID from the Catalog.
     *
     * @scenario fetch(String) is invoked with an existing Item ID
     * @expected the Item matching the supplied ID is returned
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testFetchWithValidId() throws AssertionError {
        // Arrange.
        String validId = "LAP-001";
        String expectedId = validId;
        List<Item> validList = new ArrayList<Item>();
        Catalog catalog = new Catalog(validList);
        catalog.record(new Item("LAP-001", "Huawei MateBook Laptop", 3));

        // Act.
        Item item = catalog.fetch(validId);
        String actualId = item.getId();

        // Assert.
        Test.doesEqual(expectedId, actualId);
    }

    /**
     * Tests {@link Catalog#fetch(String)} method to validate the proper rejection of fetching
     * null item IDs from the Catalog.
     *
     * @scenario fetch(String) is invoked with a null ID
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testFetchWithNullId() throws AssertionError {
        // Arrange.
        String nullId = null;
        List<Item> validList = new ArrayList<Item>();
        Catalog catalog = new Catalog(validList);
        catalog.record(new Item("LAP-001", "Huawei MateBook Laptop", 3));

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> catalog.fetch(nullId));
    }

    /**
     * Tests {@link Catalog#fetch(String)} method to validate the proper rejection of fetching
     * blank item IDs from the catalog.
     * <p>
     * As defined by {@link String#isBlank()}, a String is considered blank if it is empty or
     * contains only whitespace characters.
     *
     * @scenario fetch(String) is invoked with a blank ID
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testFetchWithBlankId() throws AssertionError {
        // Arrange.
        String blankId = "   ";
        List<Item> validList = new ArrayList<Item>();
        Catalog catalog = new Catalog(validList);
        catalog.record(new Item("LAP-001", "Huawei MateBook Laptop", 3));

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> catalog.fetch(blankId));
    }

    /**
     * Tests {@link Catalog#fetch(String)} method to validate the proper rejection of fetching
     * item IDs that do not correspond to any Item in the Catalog.
     *
     * @scenario fetch(String) is invoked with an unknown Item ID
     * @expected NoSuchElementException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testFetchWithUnknownId() throws AssertionError {
        // Arrange.
        String unknownId = "PHN-001";
        List<Item> validList = new ArrayList<Item>();
        Catalog catalog = new Catalog(validList);
        catalog.record(new Item("LAP-001", "Huawei MateBook Laptop", 3));

        // Act & Assert.
        Test.doesThrow(new NoSuchElementException(), () -> catalog.fetch(unknownId));
    }

    /**
     * Tests {@link Catalog#fetch(String)} method to validate the proper handling of lowercase
     * item IDs when fetching items from the Catalog.
     *
     * @scenario fetch(String) is invoked with a lowercase ID matching an existing Item
     * @expected the matching Item is returned
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testFetchAcceptsLowercaseId() throws AssertionError {
        // Arrange.
        String lowercaseId = "lap-001";
        String expectedId = lowercaseId.trim().toUpperCase();
        List<Item> validList = new ArrayList<Item>();
        Catalog catalog = new Catalog(validList);
        catalog.record(new Item("LAP-001", "Huawei MateBook Laptop", 3));

        // Act.
        Item item = catalog.fetch(lowercaseId);
        String actualId = item.getId();

        // Assert.
        Test.doesEqual(expectedId, actualId);
    }

    /**
     * Tests {@link Catalog#fetch(String)} method to validate the proper handling of item IDs
     * containing surrounding whitespace when fetching items from the Catalog.
     *
     * @scenario fetch(String) is invoked with a whitespace-padded ID matching an existing Item
     * @expected the matching Item is returned
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testFetchAcceptsWhitespaceId() throws AssertionError {
        // Arrange.
        String whitespaceId = "   LAP-001   ";
        String expectedId = whitespaceId.trim().toUpperCase();
        List<Item> validList = new ArrayList<Item>();
        Catalog catalog = new Catalog(validList);
        catalog.record(new Item("LAP-001", "Huawei MateBook Laptop", 3));

        // Act.
        Item item = catalog.fetch(whitespaceId);
        String actualId = item.getId();

        // Assert.
        Test.doesEqual(expectedId, actualId);
    }

    /**
     * Tests {@link Catalog#erase(String)} method to validate the proper erasing of an Item
     * using a valid ID from the Catalog.
     *
     * @scenario erase(String) is invoked with an existing Item ID
     * @expected the Item matching the supplied ID is removed and returned
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testEraseWithValidId() throws AssertionError {
        // Arrange.
        String validId = "LAP-001";
        String expectedId = validId;
        List<Item> validList = new ArrayList<Item>();
        Catalog catalog = new Catalog(validList);
        catalog.record(new Item("LAP-001", "Huawei MateBook Laptop", 3));

        // Act.
        Item item = catalog.erase(validId);
        String actualId = item.getId();

        // Assert.
        Test.doesEqual(expectedId, actualId);
    }

    /**
     * Tests {@link Catalog#erase(String)} method to validate the proper rejection of erasing
     * null item IDs from the catalog.
     *
     * @scenario erase(String) is invoked with a null ID
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testEraseWithNullId() throws AssertionError {
        // Arrange.
        String nullId = null;
        List<Item> validList = new ArrayList<Item>();
        Catalog catalog = new Catalog(validList);
        catalog.record(new Item("LAP-001", "Huawei MateBook Laptop", 3));

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> catalog.erase(nullId));
    }

    /**
     * Tests {@link Catalog#erase(String)} method to validate the proper rejection of erasing
     * blank item IDs from the catalog.
     * <p>
     * As defined by {@link String#isBlank()}, a String is considered blank if it is empty or
     * contains only whitespace characters.
     *
     * @scenario erase(String) is invoked with a blank ID
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testEraseWithBlankId() throws AssertionError {
        // Arrange.
        String blankId = "   ";
        List<Item> validList = new ArrayList<Item>();
        Catalog catalog = new Catalog(validList);
        catalog.record(new Item("LAP-001", "Huawei MateBook Laptop", 3));

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> catalog.erase(blankId));
    }

    /**
     * Tests {@link Catalog#erase(String)} method to validate the proper rejection of erasing
     * item IDs that do not correspond to any Item in the Catalog.
     *
     * @scenario erase(String) is invoked with an unknown Item ID
     * @expected NoSuchElementException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testEraseWithUnknownId() throws AssertionError {
        // Arrange.
        String unknownId = "PHN-001";
        List<Item> validList = new ArrayList<Item>();
        Catalog catalog = new Catalog(validList);
        catalog.record(new Item("LAP-001", "Huawei MateBook Laptop", 3));

        // Act & Assert.
        Test.doesThrow(new NoSuchElementException(), () -> catalog.erase(unknownId));
    }

    /**
     * Tests {@link Catalog#erase(String)} method to validate the proper handling of lowercase
     * item IDs when erasing items from the Catalog.
     *
     * @scenario erase(String) is invoked with a lowercase ID matching an existing Item
     * @expected the matching Item is removed and returned
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testEraseAcceptsLowercaseId() throws AssertionError {
        // Arrange.
        String lowercaseId = "lap-001";
        String expectedId = lowercaseId.trim().toUpperCase();
        List<Item> validList = new ArrayList<Item>();
        Catalog catalog = new Catalog(validList);
        catalog.record(new Item("LAP-001", "Huawei MateBook Laptop", 3));

        // Act.
        Item item = catalog.erase(lowercaseId);
        String actualId = item.getId();

        // Assert.
        Test.doesEqual(expectedId, actualId);
    }

    /**
     * Tests {@link Catalog#erase(String)} method to validate the proper handling of item IDs
     * containing surrounding whitespace when erasing items from the Catalog.
     *
     * @scenario erase(String) is invoked with a whitespace-padded ID matching an existing Item
     * @expected the matching Item is removed and returned
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testEraseAcceptsWhitespaceId() throws AssertionError {
        // Arrange.
        String whitespaceId = "   lap-001   ";
        String expectedId = whitespaceId.trim().toUpperCase();
        List<Item> validList = new ArrayList<Item>();
        Catalog catalog = new Catalog(validList);
        catalog.record(new Item("LAP-001", "Huawei MateBook Laptop", 3));

        // Act.
        Item item = catalog.erase(whitespaceId);
        String actualId = item.getId();

        // Assert.
        Test.doesEqual(expectedId, actualId);
    }

    /**
     * Tests {@link Catalog#erase(String)} method to validate the proper erasing of an Item from
     * the Catalog's item list.
     *
     * @scenario erase(String) is invoked with an existing Item ID
     * @expected the item list's size decreases after erasing
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testEraseRemovesItemFromCatalog() throws AssertionError {
        // Arrange.
        Item validItem = new Item("LAP-001", "Huawei MateBook Laptop", 3);
        List<Item> validList = new ArrayList<Item>();
        Catalog catalog = new Catalog(validList);
        int expectedSize = 0;
        catalog.record(validItem);

        // Act.
        catalog.erase(validItem.getId());
        int actualSize = catalog.getItems().size();

        // Assert.
        Test.doesEqual(expectedSize, actualSize);
    }

    /**
     * Tests {@link Catalog#countUnits()} method to validate the proper calculation of the
     * combined quantity of items in an empty Catalog.
     *
     * @scenario countUnits() is invoked on an empty Catalog
     * @expected the total quantity of units is zero
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testCountUnitsOnEmptyCatalog() throws AssertionError {
        // Arrange.
        List<Item> validList = new ArrayList<Item>();
        Catalog emptyCatalog = new Catalog(validList);
        int expectedCount = 0;

        // Act.
        int actualCount = emptyCatalog.countUnits();

        // Assert.
        Test.doesEqual(expectedCount, actualCount);
    }

    /**
     * Tests {@link Catalog#countUnits()} method to validate the proper calculation of the
     * combined quantities of items in a populated Catalog.
     *
     * @scenario countUnits() is invoked on a populated Catalog
     * @expected the total quantity of units is the sum of the Item quantities
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testCountUnitsOnPopulatedCatalog() throws AssertionError {
        // Arrange.
        List<Item> validList = new ArrayList<Item>();
        Catalog populatedCatalog = new Catalog(validList);
        populatedCatalog.record(new Item("LAP-001", "Huawei MateBook Laptop", 3));
        populatedCatalog.record(new Item("PHN-001", "Huawei Smartphone", 5));
        int expectedCount = 3 + 5;

        // Act.
        int actualCount = populatedCatalog.countUnits();

        // Assert.
        Test.doesEqual(expectedCount, actualCount);
    }
    
}