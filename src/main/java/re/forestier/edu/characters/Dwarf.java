package re.forestier.edu.characters;

import java.util.HashMap;

import re.forestier.edu.items.ItemType;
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

    @Override
    public HashMap<Integer, HashMap<String, Integer>> getAbilitiesByLevel() {

        HashMap<Integer, HashMap<String, Integer>> abilitiesByLevel = new HashMap<>();

        HashMap<String, Integer> dwarfLevel1 = new HashMap<>();
        dwarfLevel1.put("ALC", 4);
        dwarfLevel1.put("INT", 1);
        dwarfLevel1.put("ATK", 3);
        abilitiesByLevel.put(1, dwarfLevel1);

        HashMap<String, Integer> dwarfLevel2 = new HashMap<>();
        dwarfLevel2.put("DEF", 1);
        dwarfLevel2.put("ALC", 5);
        abilitiesByLevel.put(2, dwarfLevel2);

        HashMap<String, Integer> dwarfLevel3 = new HashMap<>();
        dwarfLevel3.put("ATK", 4);
        abilitiesByLevel.put(3, dwarfLevel3);

        HashMap<String, Integer> dwarfLevel4 = new HashMap<>();
        dwarfLevel4.put("DEF", 2);
        abilitiesByLevel.put(4, dwarfLevel4);

        HashMap<String, Integer> dwarfLevel5 = new HashMap<>();
        dwarfLevel5.put("CHA", 1);
        abilitiesByLevel.put(5, dwarfLevel5);

        return abilitiesByLevel;
    }
}