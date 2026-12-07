package re.forestier.edu.items;

/**
 * Represents an individual inventory item.
 * Its fixed properties are shared through ItemType.
 */
public class Item {

    private final ItemType type;

    // ------------- Constructor ------------

    /**
     * Creates an item using the properties of its item type.
     *
     * @param type the type of the item
     * @throws IllegalArgumentException if the item type is null
     */
    public Item(ItemType type) {
        if (type == null) {
            throw new IllegalArgumentException("Item type cannot be null");
        }

        this.type = type;
    }

    // ----------- Getters -------------

    public ItemType getType() {
        return type;
    }

    public String getName() {
        return type.getName();
    }

    public String getDescription() {
        return type.getDescription();
    }

    public float getWeight() {
        return type.getWeight();
    }

    public int getValue() {
        return type.getValue();
    }
}
