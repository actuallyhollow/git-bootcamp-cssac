package org.cssac.inventory.view;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import org.cssac.inventory.Test;
import org.cssac.inventory.model.Item;

/**
 * Conducts tests on the methods of {@link Dashboard} using the custom {@link Test} assertion
 * utility, adopting the AAA pattern (Arrange, Act, Assert).
 * <p>
 * Trivial methods (e.g. hardcoded output or stream closers) are not tested; thus only
 * methods with non-linear logic will be tested.
 */
public final class DashboardTest {

    /**
     * Prevents instantiation of new DashboardTest objects.
     *
     * @throws UnsupportedOperationException if instantiated internally or via Reflection
     */
    private DashboardTest() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("DashboardTest objects cannot be instantiated.");
    }

    /**
     * Executes the {@link Dashboard} unit test suite, preventing further execution upon
     * encountering any failed assertion or unexpected exception.
     *
     * @throws AssertionError if any unit test assertion fails
     */
    public static void execute() throws AssertionError {
        DashboardTest.testInstantiationWithValidStreams();
        DashboardTest.testInstantiationWithNullInputStream();
        DashboardTest.testInstantiationWithNullOutputStream();

        DashboardTest.testDisplayConfirmationWithValidAction();
        DashboardTest.testDisplayConfirmationWithNullAction();
        DashboardTest.testDisplayConfirmationWithBlankAction();

        DashboardTest.testDisplayErrorWithValidMessage();
        DashboardTest.testDisplayErrorWithNullMessage();
        DashboardTest.testDisplayErrorWithBlankMessage();

        DashboardTest.testDisplayUnitsWithZeroUnits();
        DashboardTest.testDisplayUnitsWithPositiveUnits();
        DashboardTest.testDisplayUnitsWithNegativeUnits();

        DashboardTest.testDisplayItemWithValidItem();
        DashboardTest.testDisplayItemWithNullItem();

        DashboardTest.testDisplayItemsWithValidList();
        DashboardTest.testDisplayItemsWithEmptyList();
        DashboardTest.testDisplayItemsWithNullList();

        DashboardTest.testReadInputWithValidField();
        DashboardTest.testReadInputPromptsField();
        DashboardTest.testReadInputWithNullField();
        DashboardTest.testReadInputDoesNotPromptNullField();
        DashboardTest.testReadInputWithBlankField();
        DashboardTest.testReadInputDoesNotPromptBlankField();
        DashboardTest.testReadInputWithExhaustedStream();
        DashboardTest.testReadInputAcceptsEmptyLine();
        DashboardTest.testReadInputPreservesRawInput();
        DashboardTest.testReadInputReadsMultipleLines();
    }

    /**
     * Executes the {@link Dashboard} notice output tests, preventing further execution upon
     * encountering any failed assertion or unexpected exception.
     *
     * @throws AssertionError if any unit test assertion fails
     */
    public static void executeNotices() throws AssertionError {
        DashboardTest.testDisplayConfirmationWithValidAction();
        DashboardTest.testDisplayConfirmationWithNullAction();
        DashboardTest.testDisplayConfirmationWithBlankAction();

        DashboardTest.testDisplayErrorWithValidMessage();
        DashboardTest.testDisplayErrorWithNullMessage();
        DashboardTest.testDisplayErrorWithBlankMessage();

        DashboardTest.testDisplayUnitsWithZeroUnits();
        DashboardTest.testDisplayUnitsWithPositiveUnits();
        DashboardTest.testDisplayUnitsWithNegativeUnits();
    }

    /**
     * Executes the {@link Dashboard} item display tests, preventing further execution upon
     * encountering any failed assertion or unexpected exception.
     *
     * @throws AssertionError if any unit test assertion fails
     */
    public static void executeItems() throws AssertionError {
        DashboardTest.testDisplayItemWithValidItem();
        DashboardTest.testDisplayItemWithNullItem();

        DashboardTest.testDisplayItemsWithValidList();
        DashboardTest.testDisplayItemsWithEmptyList();
        DashboardTest.testDisplayItemsWithNullList();
    }

    /**
     * Tests {@link Dashboard#Dashboard(InputStream, OutputStream)} constructor to validate the
     * proper instantiation of Dashboard objects with valid Streams.
     *
     * @scenario Dashboard(InputStream, OutputStream) is invoked with valid I/O Streams
     * @expected the Dashboard is initialized and binds both streams properly
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationWithValidStreams() throws AssertionError {
        // Arrange.
        String expectedInput = "WRB-001";
        byte[] inputBytes = expectedInput.getBytes();
        ByteArrayInputStream validIn = new ByteArrayInputStream(inputBytes);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();

        // Act.
        Dashboard dashboard = new Dashboard(validIn, validOut);
        String actualInput = dashboard.readInput("item ID");

        // Assert.
        Test.doesEqual(expectedInput, actualInput);
    }

    /**
     * Tests {@link Dashboard#Dashboard(InputStream, OutputStream)} constructor to validate the
     * proper handling of null input streams upon instantiation.
     *
     * @scenario Dashboard(InputStream, OutputStream) is invoked with a null InputStream
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationWithNullInputStream() throws AssertionError {
        // Arrange.
        ByteArrayInputStream nullIn = null;
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> new Dashboard(nullIn, validOut));
    }

    /**
     * Tests {@link Dashboard#Dashboard(InputStream, OutputStream)} constructor to validate the
     * proper handling of null output streams upon instantiation.
     *
     * @scenario Dashboard(InputStream, OutputStream) is invoked with a null OutputStream
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationWithNullOutputStream() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream nullOut = null;

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> new Dashboard(validIn, nullOut));
    }

    /**
     * Tests {@link Dashboard#displayConfirmation(String)} method to validate the proper
     * formatting and output of an item action confirmation message.
     *
     * @scenario displayConfirmation(String) is invoked with a valid action label
     * @expected the formatted confirmation message is written to the OutputStream
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testDisplayConfirmationWithValidAction() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        String validAction = "Recorded";
        String expectedOutput = String.format("Item %s Successfully.%n%n", validAction);

        // Act.
        dashboard.displayConfirmation(validAction);
        String actualOutput = validOut.toString();

        // Assert.
        Test.doesEqual(expectedOutput, actualOutput);
    }

    /**
     * Tests {@link Dashboard#displayConfirmation(String)} method to validate the proper
     * rejection of null action labels.
     *
     * @scenario displayConfirmation(String) is invoked with a null action label
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testDisplayConfirmationWithNullAction() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        String nullAction = null;

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> dashboard.displayConfirmation(nullAction));
    }

    /**
     * Tests {@link Dashboard#displayConfirmation(String)} method to validate the proper
     * rejection of blank action labels.
     * <p>
     * As defined by {@link String#isBlank()}, a String is considered blank if it is empty or
     * contains only whitespace characters.
     *
     * @scenario displayConfirmation(String) is invoked with a blank action label
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testDisplayConfirmationWithBlankAction() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        String blankAction = "   ";

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> dashboard.displayConfirmation(blankAction));
    }

    /**
     * Tests {@link Dashboard#displayError(String)} method to validate the proper formatting and
     * output of a system error message.
     *
     * @scenario displayError(String) is invoked with a valid error message
     * @expected the formatted error message is written to the OutputStream
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testDisplayErrorWithValidMessage() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        String validMessage = "Item does not exist.";
        String expectedOutput = String.format("Error: %s%n%n", validMessage);

        // Act.
        dashboard.displayError(validMessage);
        String actualOutput = validOut.toString();

        // Assert.
        Test.doesEqual(expectedOutput, actualOutput);
    }

    /**
     * Tests {@link Dashboard#displayError(String)} method to validate the proper rejection of
     * null error messages.
     *
     * @scenario displayError(String) is invoked with a null error message
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testDisplayErrorWithNullMessage() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        String nullMessage = null;

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> dashboard.displayError(nullMessage));
    }

    /**
     * Tests {@link Dashboard#displayError(String)} method to validate the proper rejection of
     * blank error messages.
     * <p>
     * As defined by {@link String#isBlank()}, a String is considered blank if it is empty or
     * contains only whitespace characters.
     *
     * @scenario displayError(String) is invoked with a blank error message
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testDisplayErrorWithBlankMessage() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        String blankMessage = "   ";

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> dashboard.displayError(blankMessage));
    }

    /**
     * Tests {@link Dashboard#displayUnits(int)} method to validate the proper formatting and
     * thousands grouping of positive unit counts.
     *
     * @scenario displayUnits(int) is invoked with a positive multi-digit unit count
     * @expected the formatted unit summary with grouping separators is written to the OutputStream
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testDisplayUnitsWithPositiveUnits() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        int positiveUnits = 1500;
        String expectedOutput = String.format("Total available units: %,d.%n%n", positiveUnits);

        // Act.
        dashboard.displayUnits(positiveUnits);
        String actualOutput = validOut.toString();

        // Assert.
        Test.doesEqual(expectedOutput, actualOutput);
    }

    /**
     * Tests {@link Dashboard#displayUnits(int)} method to validate the proper formatting and
     * output when the total available unit count is zero.
     *
     * @scenario displayUnits(int) is invoked with a zero unit count
     * @expected the formatted zero unit summary is written to the OutputStream
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testDisplayUnitsWithZeroUnits() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        int zeroUnits = 0;
        String expectedOutput = String.format("Total available units: %,d.%n%n", zeroUnits);

        // Act.
        dashboard.displayUnits(zeroUnits);
        String actualOutput = validOut.toString();

        // Assert.
        Test.doesEqual(expectedOutput, actualOutput);
    }

    /**
     * Tests {@link Dashboard#displayUnits(int)} method to validate the proper rejection of
     * negative unit counts.
     *
     * @scenario displayUnits(int) is invoked with a negative unit count
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testDisplayUnitsWithNegativeUnits() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        int negativeUnits = -5;

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> dashboard.displayUnits(negativeUnits));
    }

    /**
     * Tests {@link Dashboard#displayItem(Item)} method to validate the proper formatting and
     * output of a single Item's ID, name, and quantity.
     *
     * @scenario displayItem(Item) is invoked with a valid Item
     * @expected the formatted Item details are written to the OutputStream
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testDisplayItemWithValidItem() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        Item validItem = new Item("WRB-001", "Huawei Smartwatch", 30);
        Object[] args = {validItem.getId(), validItem.getName(), validItem.getQuantity()};
        String expectedOutput = String.format("ID: %S, NAME: %s, QUANTITY: %,d.%n%n", args);

        // Act.
        dashboard.displayItem(validItem);
        String actualOutput = validOut.toString();

        // Assert.
        Test.doesEqual(expectedOutput, actualOutput);
    }

    /**
     * Tests {@link Dashboard#displayItem(Item)} method to validate the proper rejection of null
     * Item references.
     *
     * @scenario displayItem(Item) is invoked with a null Item
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testDisplayItemWithNullItem() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        Item nullItem = null;

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> dashboard.displayItem(nullItem));
    }

    /**
     * Tests {@link Dashboard#displayItems(List)} method to validate the proper formatting and
     * sequential output of all Items in a populated list.
     *
     * @scenario displayItems(List) is invoked with a valid List of Items
     * @expected each Item's formatted details are written to the OutputStream
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testDisplayItemsWithValidList() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        Item firstItem = new Item("LAP-001", "Huawei MateBook Laptop", 10);
        Item secondItem = new Item("PHN-001", "Huawei Smartphone", 20);
        Item thirdItem = new Item("WRB-001", "Huawei Smartwatch", 30);
        List<Item> validList = new ArrayList<Item>();
        validList.add(firstItem);
        validList.add(secondItem);
        validList.add(thirdItem);
        String expectedOutput = String.format("ID: %S, NAME: %s, QUANTITY: %,d.%n",
                firstItem.getId(), firstItem.getName(), firstItem.getQuantity())
            + String.format("ID: %S, NAME: %s, QUANTITY: %,d.%n",
                secondItem.getId(), secondItem.getName(), secondItem.getQuantity())
            + String.format("ID: %S, NAME: %s, QUANTITY: %,d.%n%n",
                thirdItem.getId(), thirdItem.getName(), thirdItem.getQuantity());

        // Act.
        dashboard.displayItems(validList);
        String actualOutput = validOut.toString();

        // Assert.
        Test.doesEqual(expectedOutput, actualOutput);
    }

    /**
     * Tests {@link Dashboard#displayItems(List)} method to validate the proper output of an
     * empty inventory notice when the supplied list has no items.
     *
     * @scenario displayItems(List) is invoked with an empty List of Items
     * @expected the empty inventory notice is written to the OutputStream
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testDisplayItemsWithEmptyList() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        List<Item> emptyList = new ArrayList<Item>();
        String expectedOutput = String.format("Inventory is currently empty.%n%n");

        // Act.
        dashboard.displayItems(emptyList);
        String actualOutput = validOut.toString();

        // Assert.
        Test.doesEqual(expectedOutput, actualOutput);
    }

    /**
     * Tests {@link Dashboard#displayItems(List)} method to validate the proper rejection of null
     * item lists.
     *
     * @scenario displayItems(List) is invoked with a null List
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testDisplayItemsWithNullList() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        List<Item> nullList = null;

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> dashboard.displayItems(nullList));
    }

    /**
     * Tests {@link Dashboard#readInput(String)} method to validate the proper reading of the
     * next input line when invoked with a valid field name.
     *
     * @scenario readInput(String) is invoked with a valid field name while input is available
     * @expected the provided input line from the InputStream is returned
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testReadInputWithValidField() throws AssertionError {
        // Arrange.
        String expectedInput = "WRB-001";
        byte[] inputBytes = expectedInput.getBytes();
        ByteArrayInputStream validIn = new ByteArrayInputStream(inputBytes);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        String validField = "item ID";

        // Act.
        String actualInput = dashboard.readInput(validField);

        // Assert.
        Test.doesEqual(expectedInput, actualInput);
    }

    /**
     * Tests {@link Dashboard#readInput(String)} method to validate the proper writing of the
     * field prompt to the output stream before reading input.
     *
     * @scenario readInput(String) is invoked with a valid field name while input is available
     * @expected the formatted field prompt is written to the OutputStream
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testReadInputPromptsField() throws AssertionError {
        // Arrange.
        byte[] inputBytes = "WRB-001".getBytes();
        ByteArrayInputStream validIn = new ByteArrayInputStream(inputBytes);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        String validField = "item ID";
        String expectedPrompt = String.format("Enter the %s: ", validField);

        // Act.
        dashboard.readInput(validField);
        String actualPrompt = validOut.toString();

        // Assert.
        Test.doesEqual(expectedPrompt, actualPrompt);
    }

    /**
     * Tests {@link Dashboard#readInput(String)} method to validate the proper rejection of null
     * field names.
     *
     * @scenario readInput(String) is invoked with a null field name
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testReadInputWithNullField() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        String nullField = null;

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> dashboard.readInput(nullField));
    }

    /**
     * Tests {@link Dashboard#readInput(String)} method to validate that no prompt is written to
     * the output stream when rejecting a null field name.
     *
     * @scenario readInput(String) is invoked with a null field name
     * @expected nothing is written to the OutputStream
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testReadInputDoesNotPromptNullField() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        String nullField = null;
        String expectedOutput = "";

        // Act.
        try {
            dashboard.readInput(nullField);
        } catch(IllegalArgumentException ignored) {
            // Expected exception ignored to inspect OutputStream state.
        }
        String actualOutput = validOut.toString();

        // Assert.
        Test.doesEqual(expectedOutput, actualOutput);
    }

    /**
     * Tests {@link Dashboard#readInput(String)} method to validate the proper rejection of blank
     * field names.
     * <p>
     * As defined by {@link String#isBlank()}, a String is considered blank if it is empty or
     * contains only whitespace characters.
     *
     * @scenario readInput(String) is invoked with a blank field name
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testReadInputWithBlankField() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        String blankField = "   ";

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> dashboard.readInput(blankField));
    }

    /**
     * Tests {@link Dashboard#readInput(String)} method to validate that no prompt is written to
     * the output stream when rejecting a blank field name.
     * <p>
     * As defined by {@link String#isBlank()}, a String is considered blank if it is empty or
     * contains only whitespace characters.
     *
     * @scenario readInput(String) is invoked with a blank field name
     * @expected nothing is written to the OutputStream
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testReadInputDoesNotPromptBlankField() throws AssertionError {
        // Arrange.
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        String blankField = "   ";
        String expectedOutput = "";

        // Act.
        try {
            dashboard.readInput(blankField);
        } catch(IllegalArgumentException ignored) {
            // Expected exception ignored to inspect OutputStream state.
        }
        String actualOutput = validOut.toString();

        // Assert.
        Test.doesEqual(expectedOutput, actualOutput);
    }

    /**
     * Tests {@link Dashboard#readInput(String)} method to validate the proper handling of an
     * input stream with no remaining lines to read.
     *
     * @scenario readInput(String) is invoked when no input is available
     * @expected IllegalStateException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testReadInputWithExhaustedStream() throws AssertionError {
        // Arrange.
        ByteArrayInputStream emptyIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(emptyIn, validOut);

        // Act & Assert.
        Test.doesThrow(new IllegalStateException(), () -> dashboard.readInput("item ID"));
    }

    /**
     * Tests {@link Dashboard#readInput(String)} method to validate that an empty line entered by
     * the user is returned as an empty String rather than throwing an Exception.
     *
     * @scenario readInput(String) is invoked when the user submits an empty line
     * @expected an empty String from the InputStream is returned
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testReadInputAcceptsEmptyLine() throws AssertionError {
        // Arrange.
        byte[] inputBytes = String.format("%n").getBytes();
        ByteArrayInputStream validIn = new ByteArrayInputStream(inputBytes);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);
        String expectedInput = "";

        // Act.
        String actualInput = dashboard.readInput("item ID");

        // Assert.
        Test.doesEqual(expectedInput, actualInput);
    }

    /**
     * Tests {@link Dashboard#readInput(String)} method to validate that user input is returned
     * in its raw form without trimming whitespace or altering letter casing.
     *
     * @scenario readInput(String) is invoked with lowercase, whitespace-padded user input
     * @expected the exact unmodified input line from the InputStream is returned
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testReadInputPreservesRawInput() throws AssertionError {
        // Arrange.
        String expectedInput = "   wrb-001   ";
        byte[] inputBytes = expectedInput.getBytes();
        ByteArrayInputStream validIn = new ByteArrayInputStream(inputBytes);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);

        // Act.
        String actualInput = dashboard.readInput("item ID");

        // Assert.
        Test.doesEqual(expectedInput, actualInput);
    }

    /**
     * Tests {@link Dashboard#readInput(String)} method to validate that consecutive calls read
     * buffered lines sequentially from the underlying InputStream.
     *
     * @scenario readInput(String) is invoked multiple times on a multi-line input stream
     * @expected each call returns the next input line in sequence
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testReadInputReadsMultipleLines() throws AssertionError {
        // Arrange.
        String expectedId = "WRB-001";
        String expectedName = "Huawei Smartwatch";
        String expectedQuantity = "30";
        String expectedLines = String.format("%s%n%s%n%s", expectedId, expectedName, expectedQuantity);
        byte[] inputBytes = expectedLines.getBytes();
        ByteArrayInputStream validIn = new ByteArrayInputStream(inputBytes);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard dashboard = new Dashboard(validIn, validOut);

        // Act.
        String actualId = dashboard.readInput("item ID");
        String actualName = dashboard.readInput("item name");
        String actualQuantity = dashboard.readInput("item quantity");
        String actualLines = String.format("%s%n%s%n%s", actualId, actualName, actualQuantity);

        // Assert.
        Test.doesEqual(expectedLines, actualLines);
    }

}