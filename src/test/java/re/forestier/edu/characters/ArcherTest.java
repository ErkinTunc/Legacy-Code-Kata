package re.forestier.edu.characters;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class ArcherTest {

    @Test
    @DisplayName("Archer receives the correct abilities at each level")
    void testArcherAbilities() {
        Capabilities archer = new Archer();

        assertThat(archer.getAbilitiesForLevel(1),
                is(Map.of(Ability.INT, 1, Ability.ATK, 3, Ability.CHA, 1, Ability.VIS, 3)));

        assertThat(archer.getAbilitiesForLevel(2), is(Map.of(Ability.DEF, 1, Ability.CHA, 2)));

        assertThat(archer.getAbilitiesForLevel(3), is(Map.of(Ability.ATK, 3)));

        assertThat(archer.getAbilitiesForLevel(4), is(Map.of(Ability.DEF, 2)));

        assertThat(archer.getAbilitiesForLevel(5), is(Map.of(Ability.ATK, 4)));
    }
}