package re.forestier.edu.characters;

import java.util.HashMap;
import java.util.Map;

import re.forestier.edu.items.ItemType;
import re.forestier.edu.rpg.Player;

public class Archer implements Capabilities {

    private static final float MAX_CARRY_WEIGHT = 10.0f;
    private static final int MAGIC_BOW_HEAL_DIVISOR = 8;

    @Override
    public float getMaxCarryWeight() {
        return MAX_CARRY_WEIGHT;
    }

    /**
     * Calculates healing using the player's health after
     * the base recovery when a Magic Bow is equipped.
     */
    @Override
    public int calculateHealing(Player player) {
        if (player.hasItem(ItemType.MAGIC_BOW)) {
            int healthAfterBaseHealing = player.getCurrentHealthPoints() + 1;

            return healthAfterBaseHealing / MAGIC_BOW_HEAL_DIVISOR;
        }

        return 1;
    }

    @Override
    public Map<Ability, Integer> getAbilitiesForLevel(int level) {
        return switch (level) {
            case 1 -> Map.of(Ability.INT, 1, Ability.ATK, 3, Ability.CHA, 1, Ability.VIS, 3);
            case 2 -> Map.of(Ability.DEF, 1, Ability.CHA, 2);
            case 3 -> Map.of(Ability.ATK, 3);
            case 4 -> Map.of(Ability.DEF, 2);
            case 5 -> Map.of(Ability.ATK, 4);
            default -> Map.of();
        };
    }
}