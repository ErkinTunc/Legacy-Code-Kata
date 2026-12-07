package re.forestier.edu.characters;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CharacterTypeTest {

    @Test
    @DisplayName("Converts valid character names")
    void testFromValidName() {
        for (CharacterType type : CharacterType.values()) {
            assertEquals(type, CharacterType.fromName(type.name()));
        }
    }

    @Test
    @DisplayName("Rejects an unknown character name")
    void testFromUnknownName() {
        assertThrows(IllegalArgumentException.class,
                () -> CharacterType.fromName("MAGE"));
    }

    @Test
    @DisplayName("Rejects a null character name")
    void testFromNullName() {
        assertThrows(IllegalArgumentException.class,
                () -> CharacterType.fromName(null));
    }
}