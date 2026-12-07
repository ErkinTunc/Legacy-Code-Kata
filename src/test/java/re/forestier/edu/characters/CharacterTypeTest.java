package re.forestier.edu.characters;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;

public class CharacterTypeTest {

    @Test
    @DisplayName("Rejects an unknown character type name")
    void testInvalidAvatarClass() {
        assertThrows(
                IllegalArgumentException.class,
                () -> CharacterType.fromName("MAGE"));
    }
}