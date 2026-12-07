package re.forestier.edu.characters;

import java.util.HashMap;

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

    @Override
    public HashMap<Integer, HashMap<String, Integer>> getAbilitiesByLevel() {

        HashMap<Integer, HashMap<String, Integer>> abilitiesByLevel = new HashMap<>();

        HashMap<String, Integer> adventurerLevel1 = new HashMap<>();
        adventurerLevel1.put("INT", 1);
        adventurerLevel1.put("DEF", 1);
        adventurerLevel1.put("ATK", 3);
        adventurerLevel1.put("CHA", 2);
        abilitiesByLevel.put(1, adventurerLevel1);

        HashMap<String, Integer> adventurerLevel2 = new HashMap<>();
        adventurerLevel2.put("INT", 2);
        adventurerLevel2.put("CHA", 3);
        abilitiesByLevel.put(2, adventurerLevel2);

        HashMap<String, Integer> adventurerLevel3 = new HashMap<>();
        adventurerLevel3.put("ATK", 5);
        adventurerLevel3.put("ALC", 1);
        abilitiesByLevel.put(3, adventurerLevel3);

        HashMap<String, Integer> adventurerLevel4 = new HashMap<>();
        adventurerLevel4.put("DEF", 3);
        abilitiesByLevel.put(4, adventurerLevel4);

        HashMap<String, Integer> adventurerLevel5 = new HashMap<>();
        adventurerLevel5.put("VIS", 1);
        adventurerLevel5.put("DEF", 4);
        abilitiesByLevel.put(5, adventurerLevel5);

        return abilitiesByLevel;
    }
}