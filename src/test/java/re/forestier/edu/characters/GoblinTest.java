package re.forestier.edu.characters;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class GoblinTest {

    @Test
    @DisplayName("Goblin receives the correct abilities at each level")
    void testGoblinAbilities() {
        Capabilities goblin = new Goblin();

        assertThat(goblin.getAbilitiesForLevel(1), is(Map.of(Ability.INT, 2, Ability.ATK, 2, Ability.ALC, 1)));

        assertThat(goblin.getAbilitiesForLevel(2), is(Map.of(Ability.ATK, 3, Ability.ALC, 4)));

        assertThat(goblin.getAbilitiesForLevel(3), is(Map.of(Ability.VIS, 1)));

        assertThat(goblin.getAbilitiesForLevel(4), is(Map.of(Ability.DEF, 1)));

        assertThat(goblin.getAbilitiesForLevel(5), is(Map.of(Ability.DEF, 2, Ability.ATK, 4)));
    }
}