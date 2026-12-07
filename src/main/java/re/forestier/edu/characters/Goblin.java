package re.forestier.edu.characters;

import java.util.Map;

import re.forestier.edu.rpg.Player;

/**
 * Defines the carrying capacity, healing rules
 * and ability progression of the Goblin.
 */
public class Goblin implements Capabilities {

    // ---------------- Constants ----------------------

    private static final float MAX_CARRY_WEIGHT = 12.0f;

    // ---------------- Public Methods ----------------------

    @Override
    public float getMaxCarryWeight() {
        return MAX_CARRY_WEIGHT;
    }

    @Override
    public int calculateHealing(Player player) {
        return 2;
    }

    @Override
    public Map<Ability, Integer> getAbilitiesForLevel(int level) {
        return switch (level) {
            case 1 -> Map.of(Ability.INT, 2, Ability.ATK, 2, Ability.ALC, 1);
            case 2 -> Map.of(Ability.ATK, 3, Ability.ALC, 4);
            case 3 -> Map.of(Ability.VIS, 1);
            case 4 -> Map.of(Ability.DEF, 1);
            case 5 -> Map.of(Ability.DEF, 2, Ability.ATK, 4);
            default -> Map.of();
        };
    }
}