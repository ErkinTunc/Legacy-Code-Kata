package re.forestier.edu.characters;

import java.util.HashMap;
import re.forestier.edu.rpg.Player;

/**
 * Defines the behavior specific to a character class.
 */
public interface Capabilities {

    float getMaxCarryWeight();

    int calculateHealing(Player player);

    HashMap<Integer, HashMap<String, Integer>> getAbilitiesByLevel();
}