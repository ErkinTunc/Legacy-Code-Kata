package re.forestier.edu.characters;

import java.util.Map;

import re.forestier.edu.rpg.Player;

/**
 * Defines the carrying capacity, healing rules
 * and ability progression of the Adventurer.
 */
public class Adventurer implements Capabilities {

    // ---------------- Constants ----------------------

    private static final float MAX_CARRY_WEIGHT = 10.0f;
    private static final int ADVENTURER_FULL_HEAL_LEVEL = 3;

    @Override
    public float getMaxCarryWeight() {
        return MAX_CARRY_WEIGHT;
    }

    // ---------------- Public Methods ----------------------

    /**
     * Healing becomes more effective once the player reaches level 3.
     *
     * @param player the player to heal
     * @return the amount of health points to add
     */
    @Override
    public int calculateHealing(Player player) {
        if (player.getLevel() < ADVENTURER_FULL_HEAL_LEVEL) {
            return 1;
        }

        return 2;
    }

    @Override
    public Map<Ability, Integer> getAbilitiesForLevel(int level) {
        return switch (level) {
            case 1 -> Map.of(Ability.INT, 1, Ability.DEF, 1, Ability.ATK, 3, Ability.CHA, 2);
            case 2 -> Map.of(Ability.INT, 2, Ability.CHA, 3);
            case 3 -> Map.of(Ability.ATK, 5, Ability.ALC, 1);
            case 4 -> Map.of(Ability.DEF, 3);
            case 5 -> Map.of(Ability.VIS, 1, Ability.DEF, 4);
            default -> Map.of();
        };
    }
}