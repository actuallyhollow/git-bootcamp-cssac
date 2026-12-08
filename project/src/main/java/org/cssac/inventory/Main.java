package org.cssac.inventory;

import org.cssac.inventory.model.CatalogTest;
import org.cssac.inventory.model.ItemTest;
import org.cssac.inventory.view.DashboardTest;

/**
 * Serves as the main entry point of Inventory Tracker system.
 * <p>
 * To ensure the system runs with proper functionality, all enabled unit tests are executed before
 * launching the system; thus, any failed assertion prevents further execution.
 */
public final class Main {

    /**
     * Prevents instantiation of new Main objects.
     *
     * @throws UnsupportedOperationException if instantiated internally or via Reflection
     */
    private Main() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Main objects cannot be instantiated.");
    }

    /**
     * Launches the Inventory Tracker system and verifies system behavior.
     *
     * @param args the command-line arguments passed to the program
     * @throws AssertionError if any unit test assertion fails
     */
    public static void main(String[] args) throws AssertionError {
        Main.runTests();
        Main.runSystem();
    }

    /**
     * Executes the available unit tests to verify component behavior.
     *
     * @throws AssertionError if any unit test assertion fails
     */
    private static void runTests() throws AssertionError {
        ItemTest.execute();
        CatalogTest.execute();
        // DashboardTest.executeNotices(); // TODO: Uncomment on feat/dashboard-notices.
        // DashboardTest.executeItems(); // TODO: Uncomment on feat/dashboard-items.
        // DashboardTest.execute(); // TODO: Uncomment on feat/dashboard-input.
    }

    /**
     * Initializes dependencies and launches the Inventory Tracker system.
     */
    private static void runSystem() {
        System.out.println("Inventory Tracker: No features implemented yet.");
    }

}