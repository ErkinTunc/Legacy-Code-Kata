package re.forestier.edu.characters;

import re.forestier.edu.rpg.Player;

public class Adventurer implements Capabilities {

    private static final float MAX_CARRY_WEIGHT = 10.0f;

    @Override
    public float getMaxCarryWeight() {
        return MAX_CARRY_WEIGHT;
    }

    private static final int ADVENTURER_FULL_HEAL_LEVEL = 3;

    @Override
    public int calculateHealing(Player player) {
        if (player.getLevel() < ADVENTURER_FULL_HEAL_LEVEL) {
            return 1;
        }

        return 2;
    }
}