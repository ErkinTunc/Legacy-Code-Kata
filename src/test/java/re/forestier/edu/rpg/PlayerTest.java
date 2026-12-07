package re.forestier.edu.rpg;

import org.junit.jupiter.api.*;

import re.forestier.edu.rpg.UpdatePlayer;
import re.forestier.edu.items.Item;
import re.forestier.edu.items.ItemType;
import re.forestier.edu.rpg.Player;
import re.forestier.edu.characters.CharacterType;

import static org.junit.jupiter.api.Assertions.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import java.util.ArrayList;

public class PlayerTest {

    private Player player1;

    @BeforeEach
    void setUp() {
        player1 = createPlayer(CharacterType.ADVENTURER);
    }

    private Player createPlayer(CharacterType characterType) {
        return new Player(
                "Florian",
                "Grognak le barbare",
                characterType,
                100,
                new ArrayList<>());
    }

    // ----------- Player Creation Tests -------------------------
    @Test
    void testPlayerName() {
        assertThat(player1.getPlayerName(), is("Florian"));
    }

    @Test
    void testAvatarName() {
        assertThat(player1.getAvatarName(), is("Grognak le barbare"));
    }

    @Test
    void testAvatarClass() {
        assertThat(player1.getCharacterType(), is(CharacterType.ADVENTURER));
    }

    @Test
    void testPlayerGameMoney() {
        assertThat(player1.getGameMoney(), is(100));
    }

    @Test
    void testInventoryInitiallyEmpty() {
        assertTrue(player1.getInventory().isEmpty());
    }

    @Test
    void testInvalidAvatarClass() {
        assertThrows(
                IllegalArgumentException.class,
                () -> CharacterType.fromName("MAGE"));
    }

    @Test
    void testNullCharacterType() {
        assertThrows(
                IllegalArgumentException.class,
                () -> createPlayer(null));
    }

    @Test
    void testConstructorRejectsOverweightInventory() {
        ArrayList<Item> items = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            items.add(new Item(ItemType.RUNE_STAFF_OF_CURSE)); // 2.2kg
        }

        assertThrows(
                IllegalArgumentException.class,
                () -> new Player(
                        "Florian",
                        "Hero",
                        CharacterType.DWARF, // Max weight: 8.0 kg
                        100,
                        items));
    }

    @Test
    void testConstructorAcceptsValidInventory() {
        ArrayList<Item> items = new ArrayList<>();
        items.add(new Item(ItemType.LOOKOUT_RING));

        Player player = new Player(
                "Florian", "Hero", CharacterType.ADVENTURER, 100, items);

        assertTrue(player.hasItem(ItemType.LOOKOUT_RING));
    }

    // ----------- Inventory Tests -----------

    @Test
    void testAddItemWithinCapacity() {
        Item ring = new Item(ItemType.LOOKOUT_RING);

        assertTrue(player1.addItem(ring));
        assertThat(player1.getInventory().size(), is(1));
    }

    @Test
    void testAddItemAtExactCapacity() {
        Player archer = createPlayer(CharacterType.ARCHER);

        for (int i = 0; i < 10; i++) {
            assertTrue(archer.addItem(new Item(ItemType.MAGIC_BOW)));
        }

        assertFalse(archer.addItem(new Item(ItemType.MAGIC_BOW)));
        assertThat(archer.getInventory().size(), is(10));
    }

    @Test
    void testRejectItemOverCapacity() {
        Player dwarf = createPlayer(CharacterType.DWARF);
        Item staff = new Item(ItemType.RUNE_STAFF_OF_CURSE);

        assertTrue(dwarf.addItem(staff));
        assertTrue(dwarf.addItem(staff));
        assertTrue(dwarf.addItem(staff)); // 6.6 kg

        assertFalse(dwarf.addItem(staff)); // 8.8 kg > 8.0 kg

        assertThat(dwarf.getInventory().size(), is(3));
    }

    @Test
    void testInventoryCannotBeModifiedDirectly() {
        Item ring = new Item(ItemType.LOOKOUT_RING);

        assertTrue(player1.addItem(ring));

        assertThrows(UnsupportedOperationException.class, () -> {
            player1.getInventory().clear();
        });

        assertTrue(player1.hasItem(ItemType.LOOKOUT_RING));
    }

    @Test
    void testConstructorCopiesInventory() {
        ArrayList<Item> startingItems = new ArrayList<>();

        Player player = new Player(
                "Florian", "Hero", CharacterType.ADVENTURER, 100, startingItems);

        startingItems.add(new Item(ItemType.MAGIC_BOW));

        assertTrue(player.getInventory().isEmpty());
    }

    @Test
    void testHasItemReturnsFalseForDifferentItem() {
        Item ring = new Item(ItemType.LOOKOUT_RING);
        player1.addItem(ring);

        boolean hasMagicBow = player1.hasItem(ItemType.MAGIC_BOW);

        assertFalse(hasMagicBow);
    }

    // ----------- Sell Item Tests -----------

    @Test
    void testSellOwnedItemReturnsTrue() {
        Item ring = new Item(ItemType.LOOKOUT_RING);
        player1.addItem(ring);

        boolean sold = player1.sellItem(ring);

        assertTrue(sold);
    }

    @Test
    void testSellRemovesItemFromInventory() {
        Item ring = new Item(ItemType.LOOKOUT_RING);
        player1.addItem(ring);

        player1.sellItem(ring);

        assertFalse(player1.hasItem(ItemType.LOOKOUT_RING));
    }

    @Test
    void testSellIncreasesGameMoney() {
        Item ring = new Item(ItemType.LOOKOUT_RING);
        player1.addItem(ring);

        int moneyBeforeSale = player1.getGameMoney();

        player1.sellItem(ring);

        int expectedMoney = moneyBeforeSale + ring.getValue();

        assertThat(player1.getGameMoney(), is(expectedMoney));
    }

    @Test
    void testCannotSellFromEmptyInventory() {
        Item ring = new Item(ItemType.LOOKOUT_RING);

        boolean sold = player1.sellItem(ring);

        assertFalse(sold);
        assertTrue(player1.getInventory().isEmpty());
        assertThat(player1.getGameMoney(), is(100));
    }

    // ----------- Carry Capacity Tests -----------

    @Test
    void testDefaultCarryCapacity() {
        Player archer = createPlayer(CharacterType.ARCHER);

        assertThat(player1.getMaxCarryWeight(), is(10.0f));
        assertThat(archer.getMaxCarryWeight(), is(10.0f));
    }

    @Test
    void testClassSpecificCarryCapacity() {
        Player dwarf = createPlayer(CharacterType.DWARF);
        Player goblin = createPlayer(CharacterType.GOBLIN);

        assertThat(dwarf.getMaxCarryWeight(), is(8.0f));
        assertThat(goblin.getMaxCarryWeight(), is(12.0f));
    }

    // --------------- Player - addGameMoney() -------------------

    // Initial money = 100

    @Test
    void testAddGameMoneyPositive() {
        player1.addGameMoney(200);
        assertThat(player1.getGameMoney(), is(300));
    }

    @Test
    void testAddGameMoneyZero() {
        player1.addGameMoney(0);
        assertThat(player1.getGameMoney(), is(100));
    }

    @Test
    void testAddGameMoneyNegative() {
        player1.addGameMoney(-5);
        assertThat(player1.getGameMoney(), is(95));
    }

    // --------------- Player - removeGameMoney() -------------------

    // Initial money = 100

    @Test
    void testRemoveGameMoneyPositive() {
        player1.removeGameMoney(50);
        assertThat(player1.getGameMoney(), is(50));
    }

    @Test
    void testRemoveMoneyZero() {
        player1.removeGameMoney(0);
        assertThat(player1.getGameMoney(), is(100));
    }

    @Test
    void testRemoveGameMoneyNegative() {
        player1.removeGameMoney(-5);
        assertThat(player1.getGameMoney(), is(105));
    }

    @Test
    void testRemoveGameMoneyExactBalance() {
        player1.removeGameMoney(100);
        assertThat(player1.getGameMoney(), is(0));
    }

    @Test
    @DisplayName("Impossible to have negative money")
    void testRemoveGameMoneyInsufficient() {
        assertThrows(
                IllegalArgumentException.class,
                () -> player1.removeGameMoney(101));

        assertThat(player1.getGameMoney(), is(100));
    }

    // -------------- Retrieve Level -----------------------

    // The attribute xp is protected in player.java soo we can not test it because
    // we no not have acces.

    // The thing we can do is we can test it through UpdatePlayer
    // because we have acces to that.

    // Level 1: XP < 10

    // ----------- XP and Level Tests -----------

    private void checkLevel(int xpToAdd, int expectedLevel) {
        UpdatePlayer.addXp(player1, xpToAdd);
        assertThat(player1.getLevel(), is(expectedLevel));
    }

    // Boundary: 10 XP
    @Test
    void testLevel2Boundary() {
        checkLevel(9, 1);
        checkLevel(1, 2);
        checkLevel(1, 2);
    }

    // Boundary: 27 XP
    @Test
    void testLevel3Boundary() {
        checkLevel(26, 2);
        checkLevel(1, 3);
        checkLevel(1, 3);
    }

    // Boundary: 57 XP
    @Test
    void testLevel4Boundary() {
        checkLevel(56, 3);
        checkLevel(1, 4);
        checkLevel(1, 4);
    }

    // Boundary: 111 XP
    @Test
    void testLevel5Boundary() {
        checkLevel(110, 4);
        checkLevel(1, 5);
        checkLevel(1, 5);
    }

    // Boundary: 216 XP
    @Test
    void testLevel6Boundary() {
        checkLevel(215, 5);
        checkLevel(1, 6);
        checkLevel(1, 6);
    }

    // Boundary: 438 XP
    @Test
    void testLevel7Boundary() {
        checkLevel(437, 6);
        checkLevel(1, 7);
        checkLevel(1, 7);
    }

    // Boundary: 946 XP
    @Test
    void testLevel8Boundary() {
        checkLevel(945, 7);
        checkLevel(1, 8);
        checkLevel(1, 8);
    }

    // -------------- getXP() ---------------

    @Test
    void testInitialXp() {
        assertThat(player1.getXp(), is(0));
    }

    @Test
    void testGetXpAfterAddingXp() {
        UpdatePlayer.addXp(player1, 5);

        assertThat(player1.getXp(), is(5));
    }
}
