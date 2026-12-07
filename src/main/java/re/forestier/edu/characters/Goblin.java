package re.forestier.edu.characters;

import java.util.HashMap;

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

    @Override
    public HashMap<Integer, HashMap<String, Integer>> getAbilitiesByLevel() {

        HashMap<Integer, HashMap<String, Integer>> abilitiesByLevel = new HashMap<>();

        HashMap<String, Integer> goblinLevel1 = new HashMap<>();
        goblinLevel1.put("INT", 2);
        goblinLevel1.put("ATK", 2);
        goblinLevel1.put("ALC", 1);
        abilitiesByLevel.put(1, goblinLevel1);

        HashMap<String, Integer> goblinLevel2 = new HashMap<>();
        goblinLevel2.put("ATK", 3);
        goblinLevel2.put("ALC", 4);
        abilitiesByLevel.put(2, goblinLevel2);

        HashMap<String, Integer> goblinLevel3 = new HashMap<>();
        goblinLevel3.put("VIS", 1);
        abilitiesByLevel.put(3, goblinLevel3);

        HashMap<String, Integer> goblinLevel4 = new HashMap<>();
        goblinLevel4.put("DEF", 1);
        abilitiesByLevel.put(4, goblinLevel4);

        HashMap<String, Integer> goblinLevel5 = new HashMap<>();
        goblinLevel5.put("DEF", 2);
        goblinLevel5.put("ATK", 4);
        abilitiesByLevel.put(5, goblinLevel5);

        return abilitiesByLevel;
    }
}