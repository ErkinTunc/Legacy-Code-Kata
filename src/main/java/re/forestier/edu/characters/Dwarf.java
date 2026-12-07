package re.forestier.edu.characters;

import java.util.Map;

import re.forestier.edu.items.ItemType;
import re.forestier.edu.rpg.Player;

/**
 * Defines the carrying capacity, healing rules
 * and ability progression of the Dwarf.
 */
public class Dwarf implements Capabilities {

    // ---------------- Constants ----------------------

    private static final float MAX_CARRY_WEIGHT = 8.0f;

    // ---------------- Public Methods ----------------------

    @Override
    public float getMaxCarryWeight() {
        return MAX_CARRY_WEIGHT;
    }

    /**
     * The Holy Elixir doubles the normal healing amount
     * while it is present in the player's inventory.
     *
     * @param player the player to heal
     * @return the amount of health points to add
     */
    @Override
    public int calculateHealing(Player player) {
        if (player.hasItem(ItemType.HOLY_ELIXIR)) {
            return 2;
        }

        return 1;
    }

    @Override
    public Map<Ability, Integer> getAbilitiesForLevel(int level) {
        return switch (level) {
            case 1 -> Map.of(Ability.ALC, 4, Ability.INT, 1, Ability.ATK, 3);
            case 2 -> Map.of(Ability.DEF, 1, Ability.ALC, 5);
            case 3 -> Map.of(Ability.ATK, 4);
            case 4 -> Map.of(Ability.DEF, 2);
            case 5 -> Map.of(Ability.CHA, 1);
            default -> Map.of();
        };
    }
}