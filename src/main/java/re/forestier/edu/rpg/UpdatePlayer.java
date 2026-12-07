package re.forestier.edu.rpg;

import java.util.Arrays;
import java.util.List;
import java.util.HashMap;
import java.util.Random;

import re.forestier.edu.items.Item;
import re.forestier.edu.items.ItemType;

/**
 * Coordinates player progression and end-of-turn updates.
 * Character-specific rules are delegated through the Player class.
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
     * Adds experience points and applies the ability updates
     * for every level reached, including intermediate levels.
     * Attempts to add one random item when the player levels up.
     *
     * @param player the player whose experience is updated
     * @param xp     the experience points to add
     * @return true if the player levels up, false otherwise
     */
    public static boolean addXp(Player player, int xp) {

        int currentLevel = player.getLevel();
        player.addXp(xp);
        int newLevel = player.getLevel();

        if (newLevel > currentLevel) {
            giveRandomItem(player);

            for (int levelToApply = currentLevel + 1; levelToApply <= newLevel; levelToApply++) {

                player.updateAbilitiesForLevel(levelToApply);
            }

            return true;
        }
        return false;
    }

    /**
     * Updates the player's health at the end of a turn.
     * Players with zero health are knocked out and cannot regenerate.
     * Regeneration occurs below half of the maximum health.
     * Health cannot remain above the maximum after the update.
     *
     * @param player the player whose health is updated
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

    /**
     * Attempts to add a random item to the player's inventory.
     * The item is not added if it exceeds the carrying capacity.
     *
     * @param player the player receiving the item
     */
    private static void giveRandomItem(Player player) {
        ItemType selectedType = selectRandomItemType();
        player.addItem(new Item(selectedType));
    }

    /**
     * Selects an item from the available loot types.
     * Magic Bow is excluded to preserve the original loot rules.
     *
     * @return a randomly selected lootable item type
     */
    private static ItemType selectRandomItemType() {
        Random random = new Random();
        int index = random.nextInt(LOOTABLE_ITEM_TYPES.size());

        return LOOTABLE_ITEM_TYPES.get(index);
    }

    // --------------- Health helpers -------------------

    /**
     * Applies character-specific healing only when the player's
     * health is below half of the maximum health.
     * Integer division preserves the original health threshold.
     *
     * @param player the player whose health may regenerate
     */
    private static void applyHealthRegeneration(Player player) {
        if (player.getCurrentHealthPoints() < player.getMaxHealthPoints() / 2) {
            player.regenerateHealth();
        }
    }

    private static void capHealthToMaximum(Player player) {
        if (player.getCurrentHealthPoints() > player.getMaxHealthPoints()) {
            player.setCurrentHealthPoints(player.getMaxHealthPoints());
        }
    }

}