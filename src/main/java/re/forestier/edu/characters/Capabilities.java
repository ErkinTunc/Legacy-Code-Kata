package re.forestier.edu.characters;

import java.util.Map;

import re.forestier.edu.rpg.Player;

/**
 * Defines character-specific rules.
 * Allows Player to delegate behavior through the Strategy pattern.
 */
public interface Capabilities {

    float getMaxCarryWeight();

    /**
     * Calculates healing without modifying the player's health.
     *
     * @param player the player to heal
     * @return the amount of health points to add
     */
    int calculateHealing(Player player);

    /**
     * Returns only the ability updates for the given level,
     * not the player's accumulated abilities.
     *
     * @param level the character level
     * @return an unmodifiable map of updates,
     *         or an empty map if no updates are defined
     */
    Map<Ability, Integer> getAbilitiesForLevel(int level);
}