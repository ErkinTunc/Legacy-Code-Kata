package re.forestier.edu.characters;

import java.util.Map;
import re.forestier.edu.rpg.Player;

/**
 * Defines the behavior specific to a character class.
 */
public interface Capabilities {

    float getMaxCarryWeight();

    int calculateHealing(Player player);

    /**
     * Returns the ability updates for the given level.
     * Returns an empty map if no updates are defined.
     *
     * @param level the character level
     * @return the abilities to update
     */
    Map<Ability, Integer> getAbilitiesForLevel(int level);
}