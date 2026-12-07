package re.forestier.edu.rpg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import re.forestier.edu.characters.Ability;
import re.forestier.edu.characters.Capabilities;
import re.forestier.edu.characters.CharacterType;
import re.forestier.edu.items.Item;
import re.forestier.edu.items.ItemType;

/**
 * Manages the common state of an RPG player, including health,
 * experience, money, abilities and inventory.
 * Character-specific rules are delegated to a Capabilities
 * strategy through composition.
 *
 * @author Erkin Tunc Boya
 */
public class Player {
    private String playerName;
    private String avatarName;

    private CharacterType characterType;
    private Capabilities capabilities;

    private Integer gameMoney;

    private int maxHealthPoints;
    private int currentHealthPoints;
    private int xp;

    private Map<Ability, Integer> abilities;
    private final ArrayList<Item> inventory = new ArrayList<>();

    // ----------- Constants ----------------

    private static final int MAX_LEVEL = 8;

    private static final int BASE_XP_PER_LEVEL = 10;
    private static final int PREVIOUS_XP_DIVISOR = 4;

    // ----------- Constructor ----------------

    /**
     * Creates a player with the initial abilities and rules
     * of the selected character type.
     * The starting inventory must respect the carrying capacity.
     *
     * @param playerName  the player's real name
     * @param avatarName  the character's in-game name
     * @param avatarClass the character type name
     * @param gameMoney   the starting amount of money
     * @param inventory   the starting inventory
     * @throws IllegalArgumentException if the character type is invalid
     *                                  or the starting inventory exceeds the
     *                                  carrying capacity
     */
    public Player(
            String playerName,
            String avatarName,
            String avatarClass,
            int gameMoney,
            ArrayList<Item> inventory) {

        this.characterType = CharacterType.fromName(avatarClass);

        this.playerName = playerName;
        this.avatarName = avatarName;
        this.gameMoney = gameMoney;

        this.capabilities = characterType.createCapabilities();

        for (Item item : inventory) {
            if (!addItem(item)) {
                throw new IllegalArgumentException(
                        "Starting inventory exceeds carry capacity");
            }
        }

        this.abilities = new EnumMap<>(Ability.class);
        this.abilities.putAll(capabilities.getAbilitiesForLevel(1));
    }

    // ----------- Public Methods ----------------

    // --- GameMoney Methods ---

    /**
     * Removes money without allowing the balance to become negative.
     *
     * @param amount the amount of money to remove
     * @throws IllegalArgumentException if the amount exceeds
     *                                  the player's current balance
     */
    public void removeGameMoney(int amount) throws IllegalArgumentException {
        if (gameMoney - amount < 0) {
            throw new IllegalArgumentException("Player can't have a negative money!");
        }

        gameMoney = gameMoney - amount;
    }

    public void addGameMoney(int amount) {
        gameMoney = gameMoney + amount;
    }

    // --- Item Methods ---

    /**
     * Adds an item only if the total inventory weight
     * remains within the character's carrying capacity.
     *
     * @param item the item to add
     * @return true if the item was added, false otherwise
     */
    public boolean addItem(Item item) {
        float currentWeight = 0;

        for (Item inventoryItem : inventory) {
            currentWeight += inventoryItem.getWeight();
        }

        if (currentWeight + item.getWeight() > this.getMaxCarryWeight()) {
            return false;
        }

        inventory.add(item);
        return true;
    }

    /**
     * Checks whether the inventory contains an item of the given type,
     * regardless of the item's individual instance.
     *
     * @param type the item type to search for
     * @return true if an item of that type is present
     */
    public boolean hasItem(ItemType type) {
        for (Item item : inventory) {
            if (item.getType() == type) {
                return true;
            }
        }

        return false;
    }

    /**
     * Removes an item from the inventory and adds its value
     * to the player's balance only if the item is owned.
     *
     * @param item the item to sell
     * @return true if the item was sold, false otherwise
     */
    public boolean sellItem(Item item) {
        boolean itemRemoved = inventory.remove(item);

        if (!itemRemoved) {
            return false;
        }

        addGameMoney(item.getValue());

        return true;
    }

    // ----------- Player Operations -----------

    // --- Health Methods ---

    void addHealthPoints(int amount) {
        currentHealthPoints += amount;
    }

    // --- XP Methods ---

    void addXp(int amount) {
        xp += amount;
    }

    // --- Ability Methods ---

    /**
     * Applies the ability updates defined for the given level.
     * Abilities not included in the update keep their current values.
     *
     * @param level the level whose ability updates are applied
     */
    void updateAbilitiesForLevel(int level) {
        abilities.putAll(capabilities.getAbilitiesForLevel(level));
    }

    // ---------- Setters -----------------

    void setMaxHealthPoints(int health) {
        maxHealthPoints = health;
    }

    void setCurrentHealthPoints(int health) {
        currentHealthPoints = health;
    }

    // ------------ Getters ---------------

    public String getPlayerName() {
        return playerName;
    }

    public String getAvatarName() {
        return avatarName;
    }

    /**
     * Preserves the existing String-based API while character types
     * are represented internally by an enum.
     *
     * @return the character type name
     */
    public String getAvatarClass() {
        return characterType.name();
    } // TODO: Turn into the right return type

    // --- GameMoney Methods ---

    public Integer getGameMoney() {
        return gameMoney;
    }

    // --- Health Methods ---

    public int getMaxHealthPoints() {
        return maxHealthPoints;
    }

    public int getCurrentHealthPoints() {
        return currentHealthPoints;
    }

    /**
     * Applies character-specific healing while keeping
     * health state management inside Player.
     */
    void regenerateHealth() {
        addHealthPoints(capabilities.calculateHealing(this));
    }

    // --- XP Level Methods ---

    public int getXp() {
        return this.xp;
    }

    /**
     * Determines the player's level based on accumulated experience
     * and the experience thresholds for each level.
     *
     * @return the current level, limited to MAX_LEVEL
     */
    public int getLevel() {
        for (int level = 2; level <= MAX_LEVEL; level++) {
            if (xp < calculateXpThreshold(level)) {
                return level - 1;
            }
        }

        return MAX_LEVEL;
    }

    // --- Ability Methods ---

    /**
     * Prevents external modification of abilities without copying the map.
     * Iteration follows the order defined by the Ability enum.
     *
     * @return an unmodifiable view of the player's abilities
     */
    public Map<Ability, Integer> getAbilities() {
        return Collections.unmodifiableMap(abilities);
    }

    // --- Inventory Methods ---

    /**
     * Returns a copy of the inventory to protect the player's
     * internal inventory from external modifications.
     *
     * @return an unmodifiable list of items
     */
    public List<Item> getInventory() {
        return List.copyOf(inventory);
    }

    public float getMaxCarryWeight() {
        return capabilities.getMaxCarryWeight();
    }

    // ----------- Private helpers ---------------

    /**
     * Calculates the total experience required to reach a given level.
     * Each threshold depends on the threshold of the previous level.
     * Integer division preserves the original progression rules.
     *
     * @param level the target level
     * @return the total experience required to reach that level
     */
    private static int calculateXpThreshold(int level) {
        // XP threshold formula (integer division):
        // XP(n) = (n - 1) * 10 + (n * XP(n - 1)) / 4
        int threshold = 0;

        for (int i = 2; i <= level; i++) {
            threshold = (i - 1) * BASE_XP_PER_LEVEL
                    + (i * threshold) / PREVIOUS_XP_DIVISOR;
        }

        return threshold;
    }

}