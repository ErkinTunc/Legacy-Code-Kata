package re.forestier.edu.characters;

import re.forestier.edu.rpg.ItemType;
import re.forestier.edu.rpg.Player;

public class Dwarf implements Capabilities {

    private static final float MAX_CARRY_WEIGHT = 8.0f;

    @Override
    public float getMaxCarryWeight() {
        return MAX_CARRY_WEIGHT;
    }

    @Override
    public int calculateHealing(Player player) {
        if (player.hasItem(ItemType.HOLY_ELIXIR)) {
            return 2;
        }

        return 1;
    }
}