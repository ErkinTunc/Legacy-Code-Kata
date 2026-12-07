package re.forestier.edu.rpg;

import java.util.HashMap;

import re.forestier.edu.characters.Adventurer;
import re.forestier.edu.characters.Archer;
import re.forestier.edu.characters.Dwarf;
import re.forestier.edu.characters.Goblin;

import re.forestier.edu.characters.Capabilities;
import re.forestier.edu.characters.CharacterType;

/**
 * The class defines character abilities for each character class at each level
 * and determines the healing rules for each player based on their class.
 *
 * @author Erkin Tunc Boya
 */
public class CharacterRules {

    // ---------------- Constants ----------------------

    private static final int ADVENTURER_FULL_HEAL_LEVEL = 3;
    private static final int MAGIC_BOW_HEAL_DIVISOR = 8;

    // ---------------- Ability definitions ----------------------

    // ------------------ Getters ------------------------

    static Capabilities createCapabilities(CharacterType type) {
        return switch (type) {
            case ADVENTURER -> new Adventurer();
            case ARCHER -> new Archer();
            case DWARF -> new Dwarf();
            case GOBLIN -> new Goblin();
        };
    }

    // ------------------ Healing rules ------------------------

    /**
     * Each character has different regeneration rules, so we need
     * separate rules for each of them.
     *
     * @param player the player whose health points may be updated
     */
    public static void healByAvatarClass(Player player) {
        player.regenerateHealth();
    }

}
