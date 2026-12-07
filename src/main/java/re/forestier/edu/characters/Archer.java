package re.forestier.edu.characters;

import java.util.HashMap;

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
    public HashMap<Integer, HashMap<String, Integer>> getAbilitiesByLevel() {

        HashMap<Integer, HashMap<String, Integer>> abilitiesByLevel = new HashMap<>();

        HashMap<String, Integer> archerLevel1 = new HashMap<>();
        archerLevel1.put("INT", 1);
        archerLevel1.put("ATK", 3);
        archerLevel1.put("CHA", 1);
        archerLevel1.put("VIS", 3);
        abilitiesByLevel.put(1, archerLevel1);

        HashMap<String, Integer> archerLevel2 = new HashMap<>();
        archerLevel2.put("DEF", 1);
        archerLevel2.put("CHA", 2);
        abilitiesByLevel.put(2, archerLevel2);

        HashMap<String, Integer> archerLevel3 = new HashMap<>();
        archerLevel3.put("ATK", 3);
        abilitiesByLevel.put(3, archerLevel3);

        HashMap<String, Integer> archerLevel4 = new HashMap<>();
        archerLevel4.put("DEF", 2);
        abilitiesByLevel.put(4, archerLevel4);

        HashMap<String, Integer> archerLevel5 = new HashMap<>();
        archerLevel5.put("ATK", 4);
        abilitiesByLevel.put(5, archerLevel5);

        return abilitiesByLevel;
    }
}