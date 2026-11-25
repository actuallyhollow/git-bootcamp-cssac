package org.cssac.inventory.model;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Represents a collection of Items within the Inventory Tracker system.
 * <p>
 * Each Catalog maintains an independent List of Items with unique IDs. Items can be recorded,
 * fetched, or erased, and their combined available quantity can be calculated.
 */
public final class Catalog {

    private final List<Item> items;

    /**
     * Instantiates a new Catalog object.
     * <p>
     * By default, the supplied List is copied into a separate internal List to prevent external
     * modifications, while also rejecting Items with duplicate IDs.
     *
     * @param items the List of Items to initialize the Catalog with
     * @throws IllegalArgumentException if the List is null or contains null Items
     * @throws IllegalStateException if the List contains Items with duplicate IDs
     */
    public Catalog(List<Item> items) throws IllegalArgumentException, IllegalStateException {
        if(items == null) {
            throw new IllegalArgumentException("Item list cannot be null.");
        }

        this.items = new ArrayList<Item>();

        for(int i = 0; i < items.size(); i++) {
            this.record(items.get(i));
        }
    }

    /**
     * Gets a safe, shallow copy of the Catalog's internal item List.
     * <p>
     * A shallow copy is a partially decoupled duplicate with an entirely new reference;
     * thus any modifications to shared internal objects may affect both copies.
     * <p>
     * It is non-mutative as it does not modify the Catalog's internal state.
     *
     * @return a copy of the Catalog's item List
     */
    public List<Item> getItems() {
        return new ArrayList<Item>(this.items);
    }

    /**
     * Records a new Item in the Catalog's internal List, provided its ID is not already in use.
     * <p>
     * It is mutative as it modifies the Catalog's internal state.
     *
     * @param item the Item to record in the list
     * @throws IllegalArgumentException if the item is null
     * @throws IllegalStateException if the item shares an ID with an existing Item
     */
    public void record(Item item) throws IllegalArgumentException, IllegalStateException {
        if(item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }

        int index = this.locateIndex(item.getId());

        if(index == -1) {
            this.items.add(item); // TODO: Add the supplied item to the list.
        } else {
            throw new IllegalStateException("An item with the same ID already exists.");
        }
    }

    /**
     * Fetches the Item associated with the supplied ID from the Catalog's internal List.
     * <p>
     * It is non-mutative as it does not modify the Catalog's internal state.
     *
     * @param id the unique identifier of the Item to fetch
     * @return the matching Item if it exists in the List
     * @throws IllegalArgumentException if the ID is null or blank
     * @throws NoSuchElementException if the ID does not match any Item
     */
    public Item fetch(String id) throws IllegalArgumentException, NoSuchElementException {
        this.validateId(id); // TODO: After the Catalog commit, replace the ID validation with calls to validateId(id).
        int index = this.locateIndex(id);

        if(index != -1) {
            return this.items.get(index); // TODO: Return the item at the located index.
        } else {
            throw new NoSuchElementException("Item does not exist.");
        }
    }

    /**
     * Erases the Item associated with the supplied ID from the Catalog's internal List.
     * <p>
     * It is mutative as it modifies the Catalog's internal state.
     *
     * @param id the unique identifier of the Item to erase
     * @return the matching Item if it exists in the List
     * @throws IllegalArgumentException if the ID is null or blank
     * @throws NoSuchElementException if the ID does not match any Item
     */
    public Item erase(String id) throws IllegalArgumentException, NoSuchElementException {
        this.validateId(id); // TODO: After the Catalog commit, replace the ID validation with calls to validateId(id).
        int index = this.locateIndex(id);

        if(index != -1) {
            return this.items.remove(index); // TODO: Remove and return the item at the located index.
        } else {
            throw new NoSuchElementException("Item does not exist.");
        }
    }

    /**
     * Calculates total available units by summing Item quantities in the Catalog's internal List.
     * <p>
     * It is non-mutative as it does not modify the Catalog's internal state.
     *
     * @return the total number of available units
     */
    public int countUnits() {
        int total = 0;

        for(int i = 0; i < this.items.size(); i++) {
            total += this.items.get(i).getQuantity(); // TODO: Add the current item's quantity to the total.
        }

        return total;
    }

    /**
     * Locates the index of an Item in the Catalog's internal List using its ID.
     *
     * @param id the unique identifier of the Item to locate
     * @return the index if the Item is found, -1 otherwise
     */
    private int locateIndex(String id) {
        String sanitizedId = id.trim().toUpperCase();

        for(int i = 0; i < this.items.size(); i++) {
            // TODO: Return the index if the item's sanitized ID matches.
            if(sanitizedId.equals(items.get(i).getId())) {
                return i;
            }
        }

        return -1;
    }

    /**
     * Validates whether the supplied ID is neither null nor blank.
     *
     * @param id the unique identifier of the Item to validate
     * @throws IllegalArgumentException if ID is null or blank
     */
    private void validateId(String id) throws IllegalArgumentException {
        // TODO: After the Catalog commit, extract the ID validation from fetch() and erase() into this method.
        if((id == null) || (id.isBlank() == true)) {
            throw new IllegalArgumentException("Item ID cannot be null or blank.");
        }
    }

}