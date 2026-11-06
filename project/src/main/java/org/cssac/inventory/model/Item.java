package org.cssac.inventory.model;

/**
 * Represents an individual Item within the Inventory Tracker system.
 * <p>
 * Each Item has a non-empty identifier, a non-empty name, and a non-negative quantity. While the
 * identifier and name are immutable, the quantity is mutable and can be adjusted.
 */
public final class Item {

    private final String id;
    private final String name;
    private int quantity;
    
    /**
     * Instantiates a new Item object.
     * <p>
     * By default, ID is converted to uppercase and whitespaces are trimmed from both ID and name.
     * 
     * @param id the unique identifier of the item
     * @param name the name of the item
     * @param quantity the available quantity of the item
     * @throws IllegalArgumentException if ID or name are null or blank, or quantity is negative
     */
    public Item(String id, String name, int quantity) throws IllegalArgumentException {
        this.validateState(id, name, quantity);
        
        this.id = id.trim().toUpperCase();
        this.name = name.trim();
        this.quantity = quantity;
    }

    /**
     * Gets the value of the Item's unique identifier.
     * 
     * @return the ID of the Item
     */
    public String getId() {
        return this.id;
    }

    /**
     * Gets the value of the Item's name.
     * 
     * @return the name of the Item
     */
    public String getName() {
        return this.name;
    }

    /**
     * Gets the value of the Item's available quantity.
     * 
     * @return the quantity of the Item
     */
    public int getQuantity() {
        return this.quantity;
    }

    /**
     * Adjusts the Item's quantity by adding positive amounts and subtracting negative amounts.
     * 
     * @param amount the amount to add or subtract
     * @throws IllegalStateException if amount results in negative quantity
     */
    public void adjustQuantity(int amount) throws IllegalStateException {
        if(this.quantity + amount < 0) {
            throw new IllegalStateException("Amount results in negative quantity.");
        }

        this.quantity -= amount; // ToDo: After the Catalog commit, fix the quantity adjustment behavior.
    }

    /**
     * Validates whether the provided internal state is valid for an Item.
     * 
     * @param id the unique identifier of the item
     * @param name the name of the item
     * @param quantity the available quantity of the item
     * @throws IllegalArgumentException if ID or name are null or blank, or quantity is negative
     */
    private void validateState(String id, String name, int quantity) throws IllegalArgumentException {
        if((id == null) || (id.isBlank() == true)) {
            throw new IllegalArgumentException("Item ID cannot be null or blank.");
        }

        if((name == null) || (name.isBlank() == true)) {
            throw new IllegalArgumentException("Item name cannot be null or blank.");
        }

        if(quantity < 0) {
            throw new IllegalArgumentException("Item quantity cannot be negative.");
        }
    }

}