package re.forestier.edu.characters;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class AdventurerTest {

    @Test
    @DisplayName("Adventurer receives the correct abilities at each level")
    void testAdventurerAbilities() {
        Capabilities adventurer = new Adventurer();

        assertThat(adventurer.getAbilitiesForLevel(1),
                is(Map.of(Ability.INT, 1, Ability.DEF, 1, Ability.ATK, 3, Ability.CHA, 2)));

        assertThat(adventurer.getAbilitiesForLevel(2), is(Map.of(Ability.INT, 2, Ability.CHA, 3)));

        assertThat(adventurer.getAbilitiesForLevel(3), is(Map.of(Ability.ATK, 5, Ability.ALC, 1)));

        assertThat(adventurer.getAbilitiesForLevel(4), is(Map.of(Ability.DEF, 3)));

        assertThat(adventurer.getAbilitiesForLevel(5), is(Map.of(Ability.VIS, 1, Ability.DEF, 4)));
    }
}