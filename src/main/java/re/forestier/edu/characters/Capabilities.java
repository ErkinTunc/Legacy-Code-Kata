package re.forestier.edu.characters;

import re.forestier.edu.rpg.Player;

/**
 * Defines the behavior specific to a character class.
 */
public interface Capabilities {

    float getMaxCarryWeight();

    int calculateHealing(Player player);
}