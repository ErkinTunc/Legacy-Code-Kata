package re.forestier.edu.characters;

public enum CharacterType {

    ADVENTURER,
    ARCHER,
    DWARF,
    GOBLIN;

    /**
     * Converts a character name into a valid character type.
     *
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

        throw new IllegalArgumentException(
                "Unknown avatar class: " + name);
    }
}