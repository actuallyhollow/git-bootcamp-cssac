package org.cssac.inventory.controller;

import java.util.List;
import java.util.NoSuchElementException;
import org.cssac.inventory.model.Catalog;
import org.cssac.inventory.model.Item;
import org.cssac.inventory.view.Dashboard;

/**
 * Coordinates execution flow between the Catalog and Dashboard in the Inventory Tracker system.
 * <p>
 * Using its configured model and view components, a Tracker displays menus, processes user
 * selections, and handles inventory operations until the user exits the system.
 */
public final class Tracker {

    private final Catalog catalog;
    private final Dashboard dashboard;

    /**
     * Instantiates a new Tracker object.
     *
     * @param catalog the Catalog model used to manage inventory items
     * @param dashboard the Dashboard view used for input and output
     * @throws IllegalArgumentException if the catalog or dashboard dependency is null
     */
    public Tracker(Catalog catalog, Dashboard dashboard) throws IllegalArgumentException {
        this.validateDependencies(catalog, dashboard);

        this.catalog = catalog;
        this.dashboard = dashboard;
    }

    /**
     * Launches the interactive Inventory Tracker system until the user chooses to exit.
     *
     * @throws IllegalStateException if no input line is available to read
     */
    public void start() throws IllegalStateException {
        this.dashboard.displayBanner();
        this.dashboard.displayMenu();

        while(true) {
            String option = this.dashboard.readInput("menu option").trim();

            if(option.equals("0") == true) {
                break;
            }

            this.processOption(option);
        }

        this.dashboard.displayBanner();
        this.dashboard.closeStream();
    }

    /**
     * Routes a valid menu selection to its corresponding inventory operation.
     *
     * @param option the trimmed menu option entered by the user
     * @throws IllegalStateException if no input line is available to read
     */
    private void processOption(String option) throws IllegalStateException {
        if(option == null) {
            this.dashboard.displayError("Invalid menu option.");
            return;
        }

        switch(option) {
            case "1" -> this.handleRecord(); // TODO: On feat/tracker-actions branch, add: case "1" -> this.handleRecord();
            case "2" -> this.handleFetch(); // TODO: On feat/tracker-actions branch, add: case "2" -> this.handleFetch();
            case "3" -> this.handleErase(); // TODO: On feat/tracker-actions branch, add: case "3" -> this.handleErase();
            case "4" -> this.handleCountUnits(); // TODO: On feat/tracker-summaries branch, add: case "4" -> this.handleCountUnits();
            case "5" -> this.handleDisplayItems(); // TODO: On feat/tracker-summaries branch, add: case "5" -> this.handleDisplayItems();
            default -> this.dashboard.displayError("Invalid menu option.");
        }
    }

    /**
     * Prompts for item details, creates a new Item, and records it in the Catalog.
     *
     * @throws IllegalStateException if no input line is available to read
     */
    private void handleRecord() throws IllegalStateException {
        String id = this.dashboard.readInput("item ID");
        String name = this.dashboard.readInput("item name");
        String rawQuantity = this.dashboard.readInput("item quantity");

        try {
            int quantity = Integer.parseInt(rawQuantity.trim());
            Item item = new Item(id, name, quantity);
            this.catalog.record(item);
            this.dashboard.displayConfirmation("Recorded"); // TODO: On feat/tracker-actions branch, display "Recorded" confirmation using dashboard.
        } catch(NumberFormatException numberFormatException) {
            this.dashboard.displayError("Item quantity must be a valid integer.");
        } catch(IllegalArgumentException | IllegalStateException exception) {
            this.dashboard.displayError(exception.getMessage());
        }
    }

    /**
     * Prompts for an item ID and displays the matching Item from the Catalog.
     *
     * @throws IllegalStateException if no input line is available to read
     */
    private void handleFetch() throws IllegalStateException {
        String id = this.dashboard.readInput("item ID");

        try {
            Item item = this.catalog.fetch(id);
            this.dashboard.displayItem(item); // TODO: On feat/tracker-actions branch, display item using dashboard.
        } catch(IllegalArgumentException | NoSuchElementException exception) {
            this.dashboard.displayError(exception.getMessage());
        }
    }

    /**
     * Prompts for an item ID and erases the matching Item from the Catalog.
     *
     * @throws IllegalStateException if no input line is available to read
     */
    private void handleErase() throws IllegalStateException {
        String id = this.dashboard.readInput("item ID");

        try {
            this.catalog.erase(id);
            this.dashboard.displayConfirmation("Erased"); // TODO: On feat/tracker-actions branch, display "Erased" confirmation using dashboard.
        } catch(IllegalArgumentException | NoSuchElementException exception) {
            this.dashboard.displayError(exception.getMessage());
        }
    }

    /**
     * Retrieves the total available unit count from the Catalog and displays it.
     */
    private void handleCountUnits() {
        int units = this.catalog.countUnits();
        this.dashboard.displayUnits(units); // TODO: On feat/tracker-summaries branch, display units using dashboard.
    }

    /**
     * Retrieves all recorded Items from the Catalog and displays them.
     */
    private void handleDisplayItems() {
        List<Item> items = this.catalog.getItems();
        this.dashboard.displayItems(items); // TODO: On feat/tracker-summaries branch, display items using dashboard.
    }

    /**
     * Validates whether the supplied Catalog and Dashboard dependencies are non-null.
     *
     * @param catalog the Catalog model to validate
     * @param dashboard the Dashboard view to validate
     * @throws IllegalArgumentException if the catalog or dashboard dependency is null
     */
    private void validateDependencies(Catalog catalog, Dashboard dashboard) throws IllegalArgumentException {
        if(catalog == null) {
            throw new IllegalArgumentException("Catalog cannot be null.");
        }

        if(dashboard == null) {
            throw new IllegalArgumentException("Dashboard cannot be null.");
        }
    }

}