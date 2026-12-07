package re.forestier.edu.characters;

import re.forestier.edu.rpg.Player;

public class Goblin implements Capabilities {

    private static final float MAX_CARRY_WEIGHT = 12.0f;

    @Override
    public float getMaxCarryWeight() {
        return MAX_CARRY_WEIGHT;
    }

    @Override
    public int calculateHealing(Player player) {
        return 2;
    }
}