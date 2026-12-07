package re.forestier.edu.items;

/**
 * Defines the available item types and their shared properties.
 * Each item type has fixed properties shared by all items of that type.
 */
public enum ItemType {

    LOOKOUT_RING(
            "Lookout Ring",
            "Prevents surprise attacks", 0.1f, 120),

    SCROLL_OF_STUPIDITY(
            "Scroll of Stupidity",
            "INT-2 when applied to an enemy", 0.1f, 30),

    DRAUPNIR(
            "Draupnir",
            "Increases XP gained by 100%", 0.2f, 250),

    MAGIC_CHARM(
            "Magic Charm",
            "Magic +10 for 5 rounds", 0.2f, 110),

    RUNE_STAFF_OF_CURSE(
            "Rune Staff of Curse",
            "May burn your ennemies... Or yourself. Who knows?",
            2.2f, 180),

    COMBAT_EDGE(
            "Combat Edge",
            "Well, that's an edge", 1.4f, 130),

    HOLY_ELIXIR(
            "Holy Elixir",
            "Recover your HP", 0.4f, 60),

    MAGIC_BOW(
            "Magic Bow",
            "A magical bow", 1.0f, 200);

    private final String name;
    private final String description;
    private final float weight;
    private final int value;

    ItemType(String name, String description, float weight, int value) {
        this.name = name;
        this.description = description;
        this.weight = weight;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public float getWeight() {
        return weight;
    }

    public int getValue() {
        return value;
    }
}