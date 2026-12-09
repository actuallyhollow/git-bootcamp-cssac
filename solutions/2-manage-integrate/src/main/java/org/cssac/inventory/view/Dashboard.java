package org.cssac.inventory.view;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;
import org.cssac.inventory.model.Item;

/**
 * Provides stream-based I/O operations for the Inventory Tracker system.
 * <p>
 * Using its configured input and output streams, a Dashboard displays menus, inventory data, and
 * status notices to the user while reading raw user input upon request.
 */
public final class Dashboard {

    private final Scanner in;
    private final PrintStream out;

    /**
     * Instantiates a new Dashboard object.
     *
     * @param input the stream to read input from
     * @param output the stream to write output to
     * @throws IllegalArgumentException if the input or output stream is null
     */
    public Dashboard(InputStream input, OutputStream output) throws IllegalArgumentException {
        this.validateStreams(input, output);

        this.in = new Scanner(input);
        this.out = new PrintStream(output, true);
    }

    /**
     * Displays the system's dashboard banner to the output stream.
     */
    public void displayBanner() {
        this.out.printf("%n----- Inventory Tracker Dashboard -----%n%n");
    }

    /**
     * Displays the numbered menu of inventory operations to the output stream.
     */
    public void displayMenu() {
        this.out.printf("Available Inventory Operations:%n");
        this.out.printf("   1. Record a new item.%n");
        this.out.printf("   2. Fetch an item by ID.%n");
        this.out.printf("   3. Erase an item by ID.%n");
        this.out.printf("   4. Count total available units.%n");
        this.out.printf("   5. Display all items.%n");
        this.out.printf("   0. Exit System.%n%n");
    }

    /**
     * Displays an item action confirmation message to the output stream.
     *
     * @param action the completed action label to include in the confirmation
     * @throws IllegalArgumentException if the action label is null or blank
     */
    public void displayConfirmation(String action) throws IllegalArgumentException {
        // TODO: On feat/dashboard-notices branch, if action is null or blank, throw IllegalArgumentException.
        if((action == null) || (action.isBlank() == true)) {
            throw new IllegalArgumentException("Action label cannot be null or blank.");
        }

        this.out.printf("Item %s Successfully.%n%n", action);
    }

    /**
     * Displays a system error message to the output stream.
     *
     * @param message the error text to display
     * @throws IllegalArgumentException if the message is null or blank
     */
    public void displayError(String message) throws IllegalArgumentException {
        // TODO: On feat/dashboard-notices branch, if message is null or blank, throw IllegalArgumentException.
        if((message == null) || (message.isBlank() == true)) {
            throw new IllegalArgumentException("Error message cannot be null or blank.");
        }

        this.out.printf("Error: %s%n%n", message);
    }

    /**
     * Displays the total number of available units to the output stream.
     *
     * @param units the total unit count to display
     * @throws IllegalArgumentException if the units is negative
     */
    public void displayUnits(int units) throws IllegalArgumentException {
        // TODO: On feat/dashboard-notices branch, if units is negative, throw IllegalArgumentException.
        if(units < 0) {
            throw new IllegalArgumentException("Total units cannot be negative.");
        }

        this.out.printf("Total available units: %,d.%n%n", units);
    }

    /**
     * Displays a single Item's ID, name, and quantity to the output stream.
     *
     * @param item the Item whose information is displayed
     * @throws IllegalArgumentException if the item is null
     */
    public void displayItem(Item item) throws IllegalArgumentException {
        // TODO: On feat/dashboard-items branch, if item is null, throw IllegalArgumentException.
        if(item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }

        this.out.printf("ID: %S, NAME: %s, QUANTITY: %,d.%n%n", item.getId(), item.getName(), item.getQuantity());
    }

    /**
     * Displays all Items in the supplied List, or a fitting notice if empty, to the output stream.
     *
     * @param items the List of Items to display
     * @throws IllegalArgumentException if the items List is null
     */
    public void displayItems(List<Item> items) throws IllegalArgumentException {
        // TODO: On feat/dashboard-items, branch if items list is null, throw IllegalArgumentException.
        if(items == null) {
            throw new IllegalArgumentException("Item list cannot be null.");
        }

        if(items.isEmpty() == true) {
            this.out.printf("Inventory is currently empty.%n%n");
        } else {
            for(Item item : items) {
                this.out.printf("ID: %S, NAME: %s, QUANTITY: %,d.%n", item.getId(), item.getName(), item.getQuantity());
            }

            this.out.printf("%n");
        }
    }

    /**
     * Prompts the user for the specified field and reads the next line from the input stream.
     *
     * @param field the name of the input field to request from the user
     * @return the raw line entered by the user
     * @throws IllegalArgumentException if the field is null or blank
     * @throws IllegalStateException if no input line is available
     */
    public String readInput(String field) throws IllegalArgumentException, IllegalStateException {
        // TODO: On feat/dashboard-input branch, if field is null or blank, throw IllegalArgumentException.
        if((field == null) || (field.isBlank() == true)) {
            throw new IllegalArgumentException("Field cannot be null or blank.");
        }

        this.out.printf("Enter the %s: ", field);

        if(this.in.hasNextLine() == false) {
            throw new IllegalStateException("No input available to read.");
        }

        return this.in.nextLine();
    }

    /**
     * Closes the input scanner and its underlying input stream.
     */
    public void closeStream() {
        this.in.close();
    }

    /**
     * Validates whether the supplied input and output streams are non-null.
     *
     * @param input the input stream to validate
     * @param output the output stream to validate
     * @throws IllegalArgumentException if the input or output stream is null
     */
    private void validateStreams(InputStream input, OutputStream output) throws IllegalArgumentException {
        if(input == null) {
            throw new IllegalArgumentException("Input stream cannot be null.");
        }

        if(output == null) {
            throw new IllegalArgumentException("Output stream cannot be null.");
        }
    }

}