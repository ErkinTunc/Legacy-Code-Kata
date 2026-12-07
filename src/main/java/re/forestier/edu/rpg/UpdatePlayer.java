package re.forestier.edu.rpg;

import java.util.Arrays;
import java.util.List;
import java.util.HashMap;
import java.util.Random;

/**
 * This class manages updates to the player's attributes,
 * level progression, health regeneration, and abilities.
 *
 * @author Erkin Tunc Boya
 */
public class UpdatePlayer {

    // ---------------- Constant -------------------

    private static final List<ItemType> LOOTABLE_ITEM_TYPES = Arrays.stream(ItemType.values())
            .filter(type -> type != ItemType.MAGIC_BOW)
            .toList();

    // ---------------- Public API -------------------

    /**
     * Kept for compatibility with existing callers and tests.
     *
     * @return a map of character abilities for each class and level
     */
    public static HashMap<String, HashMap<Integer, HashMap<String, Integer>>> abilitiesPerTypeAndLevel() {
        return CharacterRules.abilitiesPerTypeAndLevel();
    }

    /**
     * If the player levels up with the given XP, they get a new random item and
     * receive updated abilities.
     *
     * @param player the player whose XP will change
     * @param xp     the XP that will be added
     * @return true if the player levels up, false otherwise
     */
    public static boolean addXp(Player player, int xp) {

        int currentLevel = player.getLevel();
        player.addXp(xp);
        int newLevel = player.getLevel();

        if (newLevel > currentLevel) {
            giveRandomItem(player);

            for (int levelToApply = currentLevel + 1; levelToApply <= newLevel; levelToApply++) {

                updateAbilities(player, levelToApply);
            }

            return true;
        }
        return false;
    }

    /**
     * Health regeneration happens when the player has less than half
     * of their maximum health.
     * If HP is 0, a KO message is printed and no regeneration occurs.
     * If the player's HP is above the maximum limit, it is reduced
     * to the maximum possible HP.
     *
     * @param player the player whose health will be updated
     */
    public static void updateHealthAtEndOfTurn(Player player) {

        if (player.getCurrentHealthPoints() == 0) {
            System.out.println("Le joueur est KO !");
            return;
        }

        applyHealthRegeneration(player);
        capHealthToMaximum(player);
    }

    // ---------------- XP helpers ---------------------

    private static void giveRandomItem(Player player) {
        ItemType selectedType = selectRandomItemType();
        player.addItem(new Item(selectedType));
    }

    private static ItemType selectRandomItemType() {
        Random random = new Random();
        int index = random.nextInt(LOOTABLE_ITEM_TYPES.size());

        return LOOTABLE_ITEM_TYPES.get(index);
    }

    private static void updateAbilities(Player player, int newLevel) {
        HashMap<String, Integer> abilities = CharacterRules.getLevelAbilities(
                player.getAvatarClass(), newLevel);

        if (abilities != null) {
            player.updateAbilities(abilities);
        }
    }

    // --------------- Health helpers -------------------

    private static void applyHealthRegeneration(Player player) {
        if (player.getCurrentHealthPoints() < player.getMaxHealthPoints() / 2) {
            CharacterRules.healByAvatarClass(player);
        }
    }

    private static void capHealthToMaximum(Player player) {
        if (player.getCurrentHealthPoints() > player.getMaxHealthPoints()) {
            player.setCurrentHealthPoints(player.getMaxHealthPoints());
        }
    }

}