package re.forestier.edu.characters;

/**
 * Defines the supported character types and provides
 * the corresponding character strategies.
 */
public enum CharacterType {

    ADVENTURER,
    ARCHER,
    DWARF,
    GOBLIN;

    // ---------------- Public Methods ----------------------

    /**
     * Converts an external character name into a valid character type.
     * Character names are case-sensitive.
     *
     * @param name the character type name
     * @return the matching character type
     * @throws IllegalArgumentException if the name is unknown or null
     */
    public static CharacterType fromName(String name) {
        if (name != null) {
            for (CharacterType type : values()) {
                if (type.name().equals(name)) {
                    return type;
                }
            }
        }

        throw new IllegalArgumentException("Unknown avatar class: " + name);
    }

    /**
     * Creates the strategy associated with this character type.
     * Keeps concrete character creation outside the Player class.
     *
     * @return the character-specific strategy
     */
    public Capabilities createCapabilities() {
        return switch (this) {
            case ADVENTURER -> new Adventurer();
            case ARCHER -> new Archer();
            case DWARF -> new Dwarf();
            case GOBLIN -> new Goblin();
        };
    }
}