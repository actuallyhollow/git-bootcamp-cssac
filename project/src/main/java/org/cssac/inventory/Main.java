package org.cssac.inventory;

import java.util.ArrayList;
import java.util.List;
import org.cssac.inventory.controller.Tracker;
import org.cssac.inventory.controller.TrackerTest;
import org.cssac.inventory.model.Catalog;
import org.cssac.inventory.model.CatalogTest;
import org.cssac.inventory.model.Item;
import org.cssac.inventory.model.ItemTest;
import org.cssac.inventory.view.Dashboard;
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
        DashboardTest.execute();
        // TrackerTest.executeActions();   // TODO: Uncomment on feat/tracker-actions branch.
        // TrackerTest.executeSummaries(); // TODO: Uncomment on feat/tracker-summaries branch.
    }

    /**
     * Initializes dependencies and launches the Inventory Tracker system.
     */
    private static void runSystem() {
        List<Item> items = new ArrayList<Item>();
        Catalog catalog = new Catalog(items);
        Dashboard dashboard = new Dashboard(System.in, System.out);
        Tracker tracker = new Tracker(catalog, dashboard);

        try {
            // tracker.start(); // TODO: Uncomment on feat/tracker-summaries branch.
        } catch(Exception exception) {
            String message = exception.getMessage();

            if((message == null) || (message.isBlank() == true)) {
                message = "An unexpected system error occurred.";
            }

            dashboard.displayError(message);
            dashboard.displayMenu();
        } finally {
            dashboard.closeStream();
        }
    }

}