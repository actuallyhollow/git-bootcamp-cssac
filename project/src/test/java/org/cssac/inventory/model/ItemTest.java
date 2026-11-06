package org.cssac.inventory.model;

import org.cssac.inventory.Test;

/**
 * Conducts tests on the methods of {@link Item} using the custom {@link Test} assertion
 * utility, adopting the AAA pattern (Arrange, Act, Assert).
 * <p>
 * Trivial methods (e.g. standard constructors, setters, or getters) are not tested; thus only
 * methods with non-linear logic will be tested.
 */
public final class ItemTest {

    /**
     * Prevents instantiation of new ItemTest objects.
     *
     * @throws UnsupportedOperationException if instantiated internally or via Reflection
     */
    private ItemTest() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("ItemTest objects cannot be instantiated.");
    }

    /**
     * Executes the {@link Item} unit test suite, preventing further execution upon
     * encountering any failed assertion or unexpected exception.
     * 
     * @throws AssertionError if any unit test assertion fails
     */
    public static void execute() throws AssertionError {
        ItemTest.testInstantiationWithValidParameters();
        ItemTest.testInstantiationWithNullId();
        ItemTest.testInstantiationWithBlankId();
        ItemTest.testInstantiationWithNullName();
        ItemTest.testInstantiationWithBlankName();
        ItemTest.testInstantiationWithNegativeQuantity();

        ItemTest.testInstantiationCapitalizesId();
        ItemTest.testInstantiationTrimsIdWhitespace();
        ItemTest.testInstantiationTrimsNameWhitespace();

        ItemTest.testAdjustQuantityWithPositiveAmount();
        ItemTest.testAdjustQuantityWithZeroAmount();
        ItemTest.testAdjustQuantityWithNegativeAmount();
        ItemTest.testAdjustQuantityPreventsNegativeQuantity();
    }

    /**
     * Tests {@link Item#Item(String, String, int)} constructor to validate the proper
     * instantiation of Item objects with valid parameters.
     * 
     * @scenario Item(String, String, int) is invoked with a valid ID, name, and quantity
     * @expected an Item object is successfully initialized with the passed values
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationWithValidParameters() throws AssertionError {
        // Arrange.
        String expectedId = "PHN-001";
        String expectedName = "Huawei Smartphone";
        int expectedQuantity = 5;

        // Act.
        Item item = new Item(expectedId, expectedName, expectedQuantity);
        String actualId = item.getId();
        String actualName = item.getName();
        int actualQuantity = item.getQuantity();
        
        // Assert.
        Test.doesEqual(expectedId, actualId);
        Test.doesEqual(expectedName, actualName);
        Test.doesEqual(expectedQuantity, actualQuantity);
    }

    /**
     * Tests {@link Item#Item(String, String, int)} constructor to validate the proper handling
     * of null ID values upon instantiation.
     * 
     * @scenario Item(String, String, int) is invoked with a null ID
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationWithNullId() throws AssertionError {
        // Arrange.
        String nullId = null;
        String validName = "Huawei Smartphone";
        int validQuantity = 5;

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> new Item(nullId, validName, validQuantity));
    }

    /**
     * Tests {@link Item#Item(String, String, int)} constructor to validate the proper handling
     * of blank ID values upon instantiation.
     * <p>
     * As defined by {@link String#isBlank()}, a String is considered blank if it is empty or
     * contains only whitespace characters.
     * 
     * @scenario Item(String, String, int) is invoked with a blank ID
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationWithBlankId() throws AssertionError {
        // Arrange.
        String blankId = "   ";
        String validName = "Huawei Smartphone";
        int validQuantity = 5;

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> new Item(blankId, validName, validQuantity));
    }

    /**
     * Tests {@link Item#Item(String, String, int)} constructor to validate the proper handling
     * of null name values upon instantiation.
     * 
     * @scenario Item(String, String, int) is invoked with a null name
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationWithNullName() throws AssertionError {
        // Arrange.
        String validId = "PHN-001";
        String nullName = null;
        int validQuantity = 5;

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> new Item(validId, nullName, validQuantity));
    }

    /**
     * Tests {@link Item#Item(String, String, int)} constructor to validate the proper handling
     * of blank name values upon instantiation.
     * <p>
     * As defined by {@link String#isBlank()}, a String is considered blank if it is empty or
     * contains only whitespace characters.
     * 
     * @scenario Item(String, String, int) is invoked with a blank name
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationWithBlankName() throws AssertionError {
        // Arrange.
        String validId = "PHN-001";
        String blankName = "   ";
        int validQuantity = 5;

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> new Item(validId, blankName, validQuantity));
    }

    /**
     * Tests {@link Item#Item(String, String, int)} constructor to validate the proper handling
     * of negative quantity values upon instantiation.
     * 
     * @scenario Item(String, String, int) is invoked with a negative quantity
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationWithNegativeQuantity() throws AssertionError {
        // Arrange.
        String validId = "PHN-001";
        String validName = "Huawei Smartphone";
        int negativeQuantity = -5;

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> new Item(validId, validName, negativeQuantity));
    }

    /**
     * Tests {@link Item#Item(String, String, int)} constructor to validate the proper conversion
     * of lowercase IDs to uppercase upon instantiation.
     * 
     * @scenario Item(String, String, int) is invoked with a lowercase ID
     * @expected the supplied ID is converted and stored in the Item object
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationCapitalizesId() throws AssertionError {
        // Arrange.
        String lowercaseId = "phn-001";
        String expectedId = "PHN-001";
        String validName = "Huawei Smartphone";
        int validQuantity = 5;

        // Act.
        Item item = new Item(lowercaseId, validName, validQuantity);
        String actualId = item.getId();

        // Assert.
        Test.doesEqual(expectedId, actualId);
    }

    /**
     * Tests {@link Item#Item(String, String, int)} constructor to validate the proper sanitization
     * of IDs containing surrounding whitespace upon instantiation.
     * 
     * @scenario Item(String, String, int) is invoked with a whitespace-padded ID
     * @expected the supplied ID is trimmed and stored in the Item object
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationTrimsIdWhitespace() throws AssertionError {
        // Arrange.
        String whitespaceId = "   PHN-001   ";
        String expectedId = "PHN-001";
        String validName = "Huawei Smartphone";
        int validQuantity = 5;

        // Act.
        Item item = new Item(whitespaceId, validName, validQuantity);
        String actualId = item.getId();

        // Assert.
        Test.doesEqual(expectedId, actualId);
    }

    /**
     * Tests {@link Item#Item(String, String, int)} constructor to validate the proper sanitization
     * of names containing surrounding whitespace upon instantiation.
     * 
     * @scenario Item(String, String, int) is invoked with a whitespace-padded name
     * @expected the supplied name is trimmed and stored in the Item object
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationTrimsNameWhitespace() throws AssertionError {
        // Arrange.
        String validId = "PHN-001";
        String whitespaceName = "   Huawei Smartphone   ";
        String expectedName = "Huawei Smartphone";
        int validQuantity = 5;

        // Act.
        Item item = new Item(validId, whitespaceName, validQuantity);
        String actualName = item.getName();

        // Assert.
        Test.doesEqual(expectedName, actualName);
    }

    /**
     * Tests {@link Item#adjustQuantity(int)} method to validate the proper increase in quantity
     * when applying positive adjustments.
     * 
     * @scenario adjustQuantity(int) is invoked with a positive amount
     * @expected the Item's quantity is increased by the supplied amount
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testAdjustQuantityWithPositiveAmount() throws AssertionError {
        // Arrange.
        String validId = "PHN-001";
        String validName = "Huawei Smartphone";
        int validQuantity = 5;
        Item item = new Item(validId, validName, validQuantity);
        int positiveAmount = 10;
        int expectedQuantity = 15;

        // Act.
        item.adjustQuantity(positiveAmount);
        int actualQuantity = item.getQuantity();

        // Assert.
        Test.doesEqual(expectedQuantity, actualQuantity);
    }

    /**
     * Tests {@link Item#adjustQuantity(int)} method to validate the proper preservation of
     * quantity when applying zero adjustments.
     * 
     * @scenario adjustQuantity(int) is invoked with an amount of zero
     * @expected the Item's quantity is unchanged
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testAdjustQuantityWithZeroAmount() throws AssertionError {
        // Arrange.
        String validId = "PHN-001";
        String validName = "Huawei Smartphone";
        int validQuantity = 5;
        Item item = new Item(validId, validName, validQuantity);
        int zeroAmount = 0;
        int expectedQuantity = 5;

        // Act.
        item.adjustQuantity(zeroAmount);
        int actualQuantity = item.getQuantity();

        // Assert.
        Test.doesEqual(expectedQuantity, actualQuantity);
    }

    /**
     * Tests {@link Item#adjustQuantity(int)} method to validate the proper decrease in quantity
     * when applying negative adjustments not exceeding the quantity.
     * 
     * @scenario adjustQuantity(int) is invoked with a non-exceeding negative amount
     * @expected the Item's quantity is decreased by the supplied amount
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testAdjustQuantityWithNegativeAmount() throws AssertionError {
        // Arrange.
        String validId = "PHN-001";
        String validName = "Huawei Smartphone";
        int validQuantity = 5;
        Item item = new Item(validId, validName, validQuantity);
        int negativeAmount = -5;
        int expectedQuantity = 0;

        // Act.
        item.adjustQuantity(negativeAmount);
        int actualQuantity = item.getQuantity();

        // Assert.
        Test.doesEqual(expectedQuantity, actualQuantity);
    }

    /**
     * Tests {@link Item#adjustQuantity(int)} method to validate the proper rejection of applying
     * negative adjustments exceeding the quantity.
     * 
     * @scenario adjustQuantity(int) is invoked with an exceeding negative amount
     * @expected IllegalStateException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testAdjustQuantityPreventsNegativeQuantity() throws AssertionError {
        // Arrange.
        String validId = "PHN-001";
        String validName = "Huawei Smartphone";
        int validQuantity = 5;
        Item item = new Item(validId, validName, validQuantity);
        int negativeAmount = -100;

        // Act & Assert.
        Test.doesThrow(new IllegalStateException(), () -> item.adjustQuantity(negativeAmount));
    }

}