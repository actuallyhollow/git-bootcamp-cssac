package org.cssac.inventory.controller;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.cssac.inventory.Test;
import org.cssac.inventory.model.Catalog;
import org.cssac.inventory.model.Item;
import org.cssac.inventory.view.Dashboard;

/**
 * Conducts tests on the methods of {@link Tracker} using the custom {@link Test} assertion
 * utility, adopting the AAA pattern (Arrange, Act, Assert).
 * <p>
 * Trivial methods (e.g. simple model routing and basic view updates) are not tested; thus only
 * methods with non-linear logic will be tested.
 */
public final class TrackerTest {

    /**
     * Prevents instantiation of new TrackerTest objects.
     *
     * @throws UnsupportedOperationException if instantiated internally or via Reflection
     */
    private TrackerTest() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("TrackerTest objects cannot be instantiated.");
    }

    /**
     * Executes the {@link Tracker} unit test suite, preventing further execution upon
     * encountering any failed assertion or unexpected exception.
     *
     * @throws AssertionError if any unit test assertion fails
     */
    public static void execute() throws AssertionError {
        TrackerTest.testInstantiationWithValidDependencies();
        TrackerTest.testInstantiationWithNullCatalog();
        TrackerTest.testInstantiationWithNullDashboard();

        TrackerTest.testStartDisplaysBannersAndMenuOnExit();
        TrackerTest.testStartAcceptsWhitespaceMenuOption();
        TrackerTest.testStartWithInvalidMenuOption();

        TrackerTest.testStartRecordDisplaysConfirmation();
        TrackerTest.testStartRecordWithNonIntegerQuantity();
        TrackerTest.testStartFetchDisplaysRetrievedItem();
        TrackerTest.testStartEraseDisplaysConfirmation();
        TrackerTest.testStartCountUnitsDisplaysResult();
        TrackerTest.testStartDisplayItemsDisplaysItems();

        TrackerTest.testStartHandlesMultipleOperationsInSequence();
        TrackerTest.testStartWithExhaustedStream();
    }

    /**
     * Executes the {@link Tracker} item action tests, preventing further execution upon
     * encountering any failed assertion or unexpected exception.
     *
     * @throws AssertionError if any unit test assertion fails
     */
    public static void executeActions() throws AssertionError {
        TrackerTest.testStartRecordDisplaysConfirmation();
        TrackerTest.testStartRecordWithNonIntegerQuantity();
        TrackerTest.testStartFetchDisplaysRetrievedItem();
        TrackerTest.testStartEraseDisplaysConfirmation();
    }

    /**
     * Tests {@link Tracker#Tracker(Catalog, Dashboard)} constructor to validate the proper
     * instantiation of Tracker objects with valid dependencies.
     *
     * @scenario Tracker(Catalog, Dashboard) is invoked with non-null Catalog and Dashboard
     * @expected the Tracker is initialized and coordinates execution between model and view
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationWithValidDependencies() throws AssertionError {
        // Arrange.
        List<Item> validList = new ArrayList<Item>();
        Catalog validCatalog = new Catalog(validList);
        byte[] inputBytes = "0".getBytes();
        ByteArrayInputStream validIn = new ByteArrayInputStream(inputBytes);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard validDashboard = new Dashboard(validIn, validOut);
        boolean expectedResult = true;

        // Act.
        Tracker tracker = new Tracker(validCatalog, validDashboard);
        tracker.start();
        boolean actualResult = validOut.toString().contains("Inventory Tracker Dashboard");

        // Assert.
        Test.doesEqual(expectedResult, actualResult);
    }

    /**
     * Tests {@link Tracker#Tracker(Catalog, Dashboard)} constructor to validate the proper
     * handling of null Catalog dependencies upon instantiation.
     *
     * @scenario Tracker(Catalog, Dashboard) is invoked with a null Catalog
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationWithNullCatalog() throws AssertionError {
        // Arrange.
        Catalog nullCatalog = null;
        ByteArrayInputStream validIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard validDashboard = new Dashboard(validIn, validOut);

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> new Tracker(nullCatalog, validDashboard));
    }

    /**
     * Tests {@link Tracker#Tracker(Catalog, Dashboard)} constructor to validate the proper
     * handling of null Dashboard dependencies upon instantiation.
     *
     * @scenario Tracker(Catalog, Dashboard) is invoked with a null Dashboard
     * @expected IllegalArgumentException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testInstantiationWithNullDashboard() throws AssertionError {
        // Arrange.
        List<Item> validList = new ArrayList<Item>();
        Catalog validCatalog = new Catalog(validList);
        Dashboard nullDashboard = null;

        // Act & Assert.
        Test.doesThrow(new IllegalArgumentException(), () -> new Tracker(validCatalog, nullDashboard));
    }

    /**
     * Tests {@link Tracker#start()} method to validate the proper rendering of the opening banner,
     * operations menu, option prompt, and closing banner when exiting immediately.
     *
     * @scenario start() is invoked and the user enters option 0
     * @expected the banners, operations menu, and option prompt are written to the OutputStream
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testStartDisplaysBannersAndMenuOnExit() throws AssertionError {
        // Arrange.
        List<Item> validList = new ArrayList<Item>();
        Catalog validCatalog = new Catalog(validList);
        byte[] inputBytes = "0".getBytes();
        ByteArrayInputStream validIn = new ByteArrayInputStream(inputBytes);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard validDashboard = new Dashboard(validIn, validOut);
        Tracker tracker = new Tracker(validCatalog, validDashboard);
        String expectedOutput = String.format("%n----- Inventory Tracker Dashboard -----%n%n")
                + String.format("Available Inventory Operations:%n")
                + String.format("   1. Record a new item.%n")
                + String.format("   2. Fetch an item by ID.%n")
                + String.format("   3. Erase an item by ID.%n")
                + String.format("   4. Count total available units.%n")
                + String.format("   5. Display all items.%n")
                + String.format("   0. Exit System.%n%n")
                + "Enter the menu option: "
                + String.format("%n----- Inventory Tracker Dashboard -----%n%n");

        // Act.
        tracker.start();
        String actualOutput = validOut.toString();

        // Assert.
        Test.doesEqual(expectedOutput, actualOutput);
    }

    /**
     * Tests {@link Tracker#start()} method to validate the proper trimming of surrounding
     * whitespace on menu option input.
     *
     * @scenario start() is invoked and the user enters a whitespace-padded exit option
     * @expected the option is trimmed and exits cleanly without an invalid option error
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testStartAcceptsWhitespaceMenuOption() throws AssertionError {
        // Arrange.
        List<Item> validList = new ArrayList<Item>();
        Catalog validCatalog = new Catalog(validList);
        byte[] inputBytes = "   0   ".getBytes();
        ByteArrayInputStream validIn = new ByteArrayInputStream(inputBytes);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard validDashboard = new Dashboard(validIn, validOut);
        Tracker tracker = new Tracker(validCatalog, validDashboard);
        boolean expectedResult = false;

        // Act.
        tracker.start();
        boolean actualResult = validOut.toString().contains("Error:");

        // Assert.
        Test.doesEqual(expectedResult, actualResult);
    }

    /**
     * Tests {@link Tracker#start()} method to validate the proper displaying of an error notice
     * when an unrecognized menu option is entered.
     *
     * @scenario start() is invoked with an unrecognized menu option followed by option 0
     * @expected an invalid menu option error notice is written to the OutputStream
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testStartWithInvalidMenuOption() throws AssertionError {
        // Arrange.
        List<Item> validList = new ArrayList<Item>();
        Catalog validCatalog = new Catalog(validList);
        String input = String.format("9%n0");
        ByteArrayInputStream validIn = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard validDashboard = new Dashboard(validIn, validOut);
        Tracker tracker = new Tracker(validCatalog, validDashboard);
        String expectedNotice = String.format("Error: Invalid menu option.%n%n");
        boolean expectedResult = true;

        // Act.
        tracker.start();
        boolean actualResult = validOut.toString().contains(expectedNotice);

        // Assert.
        Test.doesEqual(expectedResult, actualResult);
    }

    /**
     * Tests {@link Tracker#start()} method on option 1 to validate that a confirmation notice
     * is displayed after recording a valid item.
     *
     * @scenario start() is invoked with option 1 and valid item details
     * @expected the recorded confirmation message is written to the OutputStream
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testStartRecordDisplaysConfirmation() throws AssertionError {
        // Arrange.
        List<Item> validList = new ArrayList<Item>();
        Catalog validCatalog = new Catalog(validList);
        String input = String.format("1%nLAP-001%nHuawei MateBook Laptop%n3%n0");
        ByteArrayInputStream validIn = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard validDashboard = new Dashboard(validIn, validOut);
        Tracker tracker = new Tracker(validCatalog, validDashboard);
        String expectedNotice = String.format("Item Recorded Successfully.%n%n");
        boolean expectedResult = true;

        // Act.
        tracker.start();
        boolean actualResult = validOut.toString().contains(expectedNotice);

        // Assert.
        Test.doesEqual(expectedResult, actualResult);
    }

    /**
     * Tests {@link Tracker#start()} method on option 1 to validate the proper handling of
     * non-integer quantity input during item recording.
     *
     * @scenario start() is invoked with option 1 and a non-numeric quantity string
     * @expected an invalid integer error notice is written and the loop continues
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testStartRecordWithNonIntegerQuantity() throws AssertionError {
        // Arrange.
        List<Item> validList = new ArrayList<Item>();
        Catalog validCatalog = new Catalog(validList);
        String input = String.format("1%nLAP-001%nHuawei MateBook Laptop%nThree%n0");
        ByteArrayInputStream validIn = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard validDashboard = new Dashboard(validIn, validOut);
        Tracker tracker = new Tracker(validCatalog, validDashboard);
        String expectedNotice = String.format("Error: Item quantity must be a valid integer.%n%n");
        boolean expectedResult = true;

        // Act.
        tracker.start();
        boolean actualResult = validOut.toString().contains(expectedNotice);

        // Assert.
        Test.doesEqual(expectedResult, actualResult);
    }

    /**
     * Tests {@link Tracker#start()} method on option 2 to validate the proper display of an
     * existing item fetched by ID.
     *
     * @scenario start() is invoked with option 2 and an existing item ID
     * @expected the matching Item's formatted details are written to the OutputStream
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testStartFetchDisplaysRetrievedItem() throws AssertionError {
        // Arrange.
        List<Item> validList = new ArrayList<Item>();
        Catalog validCatalog = new Catalog(validList);
        Item validItem = new Item("PHN-001", "Huawei Smartphone", 5);
        validCatalog.record(validItem);
        String input = String.format("2%nPHN-001%n0");
        ByteArrayInputStream validIn = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard validDashboard = new Dashboard(validIn, validOut);
        Tracker tracker = new Tracker(validCatalog, validDashboard);
        String expectedNotice = String.format("ID: %S, NAME: %s, QUANTITY: %,d.%n%n",
                validItem.getId(), validItem.getName(), validItem.getQuantity());
        boolean expectedResult = true;

        // Act.
        tracker.start();
        boolean actualResult = validOut.toString().contains(expectedNotice);

        // Assert.
        Test.doesEqual(expectedResult, actualResult);
    }

    /**
     * Tests {@link Tracker#start()} method on option 3 to validate that a confirmation notice
     * is displayed after erasing an existing item.
     *
     * @scenario start() is invoked with option 3 and an existing item ID
     * @expected the erased confirmation message is written to the OutputStream
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testStartEraseDisplaysConfirmation() throws AssertionError {
        // Arrange.
        List<Item> validList = new ArrayList<Item>();
        Catalog validCatalog = new Catalog(validList);
        validCatalog.record(new Item("WRB-001", "Huawei Smartwatch", 10));
        String input = String.format("3%nWRB-001%n0");
        ByteArrayInputStream validIn = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard validDashboard = new Dashboard(validIn, validOut);
        Tracker tracker = new Tracker(validCatalog, validDashboard);
        String expectedNotice = String.format("Item Erased Successfully.%n%n");
        boolean expectedResult = true;

        // Act.
        tracker.start();
        boolean actualResult = validOut.toString().contains(expectedNotice);

        // Assert.
        Test.doesEqual(expectedResult, actualResult);
    }

    /**
     * Tests {@link Tracker#start()} method on option 4 to validate that the total available
     * unit count summary is displayed to the user.
     *
     * @scenario start() is invoked with option 4 on a populated Catalog
     * @expected the summed unit count summary is written to the OutputStream
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testStartCountUnitsDisplaysResult() throws AssertionError {
        // Arrange.
        List<Item> validList = new ArrayList<Item>();
        Catalog validCatalog = new Catalog(validList);
        validCatalog.record(new Item("LAP-001", "Huawei MateBook Laptop", 3));
        validCatalog.record(new Item("PHN-001", "Huawei Smartphone", 5));
        String input = String.format("4%n0");
        ByteArrayInputStream validIn = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard validDashboard = new Dashboard(validIn, validOut);
        Tracker tracker = new Tracker(validCatalog, validDashboard);
        String expectedNotice = String.format("Total available units: 8.%n%n");
        boolean expectedResult = true;

        // Act.
        tracker.start();
        boolean actualResult = validOut.toString().contains(expectedNotice);

        // Assert.
        Test.doesEqual(expectedResult, actualResult);
    }

    /**
     * Tests {@link Tracker#start()} method on option 5 to validate that all recorded items in
     * the Catalog are displayed to the user.
     *
     * @scenario start() is invoked with option 5 on a populated Catalog
     * @expected all formatted item entries are written to the OutputStream
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testStartDisplayItemsDisplaysItems() throws AssertionError {
        // Arrange.
        List<Item> validList = new ArrayList<Item>();
        Catalog validCatalog = new Catalog(validList);
        Item firstItem = new Item("LAP-001", "Huawei MateBook Laptop", 3);
        Item secondItem = new Item("PHN-001", "Huawei Smartphone", 5);
        validCatalog.record(firstItem);
        validCatalog.record(secondItem);
        String input = String.format("5%n0");
        ByteArrayInputStream validIn = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard validDashboard = new Dashboard(validIn, validOut);
        Tracker tracker = new Tracker(validCatalog, validDashboard);
        String expectedNotice = String.format("ID: %S, NAME: %s, QUANTITY: %,d.%n",
                firstItem.getId(), firstItem.getName(), firstItem.getQuantity())
                + String.format("ID: %S, NAME: %s, QUANTITY: %,d.%n%n",
                secondItem.getId(), secondItem.getName(), secondItem.getQuantity());
        boolean expectedResult = true;

        // Act.
        tracker.start();
        boolean actualResult = validOut.toString().contains(expectedNotice);

        // Assert.
        Test.doesEqual(expectedResult, actualResult);
    }

    /**
     * Tests {@link Tracker#start()} method across a multi-step interactive session to validate
     * continuous state coordination across sequential operations.
     *
     * @scenario start() processes record, count, erase, display, and exit commands in sequence
     * @expected each operation's formatted output is written to the OutputStream in sequence
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testStartHandlesMultipleOperationsInSequence() throws AssertionError {
        // Arrange.
        List<Item> validList = new ArrayList<Item>();
        Catalog validCatalog = new Catalog(validList);
        String input = String.format("1%nLAP-001%nHuawei MateBook Laptop%n3%n4%n3%nLAP-001%n5%n0");
        ByteArrayInputStream validIn = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard validDashboard = new Dashboard(validIn, validOut);
        Tracker tracker = new Tracker(validCatalog, validDashboard);
        boolean expectedResult = true;

        // Act.
        tracker.start();
        String actualOutput = validOut.toString();

        // Assert.
        Test.doesEqual(expectedResult, actualOutput.contains(String.format("Item Recorded Successfully.%n%n")));
        Test.doesEqual(expectedResult, actualOutput.contains(String.format("Total available units: 3.%n%n")));
        Test.doesEqual(expectedResult, actualOutput.contains(String.format("Item Erased Successfully.%n%n")));
        Test.doesEqual(expectedResult, actualOutput.contains(String.format("Inventory is currently empty.%n%n")));
    }

    /**
     * Tests {@link Tracker#start()} method to validate that an exhausted input stream throws an
     * exception rather than looping indefinitely.
     *
     * @scenario start() is invoked when no input line is available to read
     * @expected IllegalStateException is thrown
     * @throws AssertionError if any unit test assertion fails
     */
    private static void testStartWithExhaustedStream() throws AssertionError {
        // Arrange.
        List<Item> validList = new ArrayList<Item>();
        Catalog validCatalog = new Catalog(validList);
        ByteArrayInputStream emptyIn = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream validOut = new ByteArrayOutputStream();
        Dashboard validDashboard = new Dashboard(emptyIn, validOut);
        Tracker tracker = new Tracker(validCatalog, validDashboard);

        // Act & Assert.
        Test.doesThrow(new IllegalStateException(), () -> tracker.start());
    }

}