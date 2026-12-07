package re.forestier.edu.characters;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class DwarfTest {

    @Test
    @DisplayName("Dwarf receives the correct abilities at each level")
    void testDwarfAbilities() {
        Capabilities dwarf = new Dwarf();

        assertThat(dwarf.getAbilitiesForLevel(1), is(Map.of(Ability.ALC, 4, Ability.INT, 1, Ability.ATK, 3)));

        assertThat(dwarf.getAbilitiesForLevel(2), is(Map.of(Ability.DEF, 1, Ability.ALC, 5)));

        assertThat(dwarf.getAbilitiesForLevel(3), is(Map.of(Ability.ATK, 4)));

        assertThat(dwarf.getAbilitiesForLevel(4), is(Map.of(Ability.DEF, 2)));

        assertThat(dwarf.getAbilitiesForLevel(5), is(Map.of(Ability.CHA, 1)));
    }
}