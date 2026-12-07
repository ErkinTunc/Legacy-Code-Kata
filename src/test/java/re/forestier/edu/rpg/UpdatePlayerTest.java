package re.forestier.edu.rpg;

import re.forestier.edu.characters.Ability;
import re.forestier.edu.characters.CharacterType;
import re.forestier.edu.items.Item;
import re.forestier.edu.items.ItemType;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import java.util.ArrayList;
import java.util.Map;

import org.junit.jupiter.api.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

public class UpdatePlayerTest {

    private Player player1; // ADVENTURER

    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    // ------------- Test Setup ---------------

    @BeforeEach
    void setUpPlayer() {
        player1 = new Player(
                "Florian",
                "Grognak le barbare",
                CharacterType.ADVENTURER,
                100,
                new ArrayList<>());
    }

    @BeforeEach
    public void setUpOutputStream() {
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    public void restoreSystemOut() {
        System.setOut(originalOut);
    }

    private Player createPlayer(CharacterType type) {
        Player player = new Player(
                "Florian", "Grognak le barbare",
                type, 100, new ArrayList<>());

        player.setMaxHealthPoints(100);
        player.setCurrentHealthPoints(40);

        return player;
    }

    // ----------- XP & Level Progression -------------------------

    @Test
    @DisplayName("Adds XP without leveling up below the threshold")
    void testAddXpWithoutLevelUp() {
        boolean result = PlayerUpdater.addXp(player1, 5);

        assertThat(player1.getXp(), is(5));
        assertThat(player1.getLevel(), is(1));
        assertThat(result, is(false));
    }

    @Test
    @DisplayName("Leveling up grants an item and updates abilities")
    void testAddXpWithLevelUp() {
        boolean result = PlayerUpdater.addXp(player1, 10);

        assertThat(player1.getXp(), is(10));
        assertThat(player1.getLevel(), is(2));
        assertThat(result, is(true));
        assertThat(player1.getInventory().size(), is(1)); // Add a random item

        assertThat(player1.getAbilities().get(Ability.INT), is(2));
        assertThat(player1.getAbilities().get(Ability.CHA), is(3));
    }

    @Test
    @DisplayName("Reaching level 3 updates the expected abilities")
    void testAddXpUpdatesAbilities() {
        PlayerUpdater.addXp(player1, 27);

        assertThat(player1.getLevel(), is(3));
        assertThat(player1.getAbilities().get(Ability.ATK), is(5));
        assertThat(player1.getAbilities().get(Ability.ALC), is(1));
    }

    @Test
    @DisplayName("Adventurer receives ability updates from intermediate levels")
    void testAdventurerSkippedLevelAbilities() {
        Player adventurer = createPlayer(CharacterType.ADVENTURER);

        boolean result = PlayerUpdater.addXp(adventurer, 57);

        assertThat(result, is(true));
        assertThat(adventurer.getLevel(), is(4));
        assertThat(adventurer.getInventory().size(), is(1));

        assertThat(adventurer.getAbilities(),
                is(Map.of(
                        Ability.INT, 2,
                        Ability.ATK, 5,
                        Ability.CHA, 3,
                        Ability.ALC, 1,
                        Ability.DEF, 3)));
    }

    @Test
    @DisplayName("Archer receives the correct abilities at level 2")
    void testArcherLevelUpAbilities() {
        Player archer = createPlayer(CharacterType.ARCHER);

        PlayerUpdater.addXp(archer, 10);

        assertThat(archer.getLevel(), is(2));
        assertThat(archer.getAbilities(),
                is(Map.of(
                        Ability.INT, 1,
                        Ability.ATK, 3,
                        Ability.CHA, 2,
                        Ability.VIS, 3,
                        Ability.DEF, 1)));
    }

    @Test
    @DisplayName("Dwarf receives ability updates from intermediate levels")
    void testDwarfSkippedLevelAbilities() {
        Player dwarf = createPlayer(CharacterType.DWARF);

        PlayerUpdater.addXp(dwarf, 27);

        assertThat(dwarf.getLevel(), is(3));
        assertThat(dwarf.getAbilities(),
                is(Map.of(
                        Ability.INT, 1,
                        Ability.ATK, 4,
                        Ability.ALC, 5,
                        Ability.DEF, 1)));
    }

    @Test
    @DisplayName("Goblin receives ability updates from intermediate levels")
    void testGoblinSkippedLevelAbilities() {
        Player goblin = createPlayer(CharacterType.GOBLIN);

        PlayerUpdater.addXp(goblin, 111);

        assertThat(goblin.getLevel(), is(5));
        assertThat(goblin.getAbilities(),
                is(Map.of(
                        Ability.INT, 2,
                        Ability.ATK, 4,
                        Ability.ALC, 4,
                        Ability.VIS, 1,
                        Ability.DEF, 2)));
    }

    @Test
    @DisplayName("All characters preserve their abilities from level 5 to level 8")
    void testAbilitiesPreservedAfterLevel5() {

        for (CharacterType characterType : CharacterType.values()) {
            Player player = createPlayer(characterType);

            PlayerUpdater.addXp(player, 111);

            Map<Ability, Integer> level5Abilities = Map.copyOf(player.getAbilities());

            PlayerUpdater.addXp(player, 835);

            assertThat(player.getLevel(), is(8));
            assertThat(player.getAbilities(), is(level5Abilities));
        }
    }

    // ------------ Health - General Rules --------------

    @Test
    @DisplayName("Knocked-out players cannot regenerate health")
    void testPlayerKO() {
        player1.setMaxHealthPoints(100);
        player1.setCurrentHealthPoints(0);

        PlayerUpdater.updateHealthAtEndOfTurn(player1);
        assertThat(player1.getCurrentHealthPoints(), is(0));

        assertThat(
                outputStream.toString(),
                containsString("Le joueur est KO !"));
    }

    @Test
    @DisplayName("Health regenerates below half of maximum health")
    void testHealthBelowHalf() {
        player1.setMaxHealthPoints(100);
        player1.setCurrentHealthPoints(40);

        PlayerUpdater.updateHealthAtEndOfTurn(player1);

        assertThat(player1.getCurrentHealthPoints(), is(41)); // player1 starts with Level1
        // 40 + 2 - 1 = 41
    }

    @Test
    @DisplayName("Health does not regenerate at exactly half of maximum health")
    void testHealthExactlyHalf() {
        player1.setMaxHealthPoints(100);
        player1.setCurrentHealthPoints(50);

        PlayerUpdater.updateHealthAtEndOfTurn(player1);

        assertThat(player1.getCurrentHealthPoints(), is(50));
    }

    @Test
    @DisplayName("Health above the maximum is reduced to the maximum")
    void testHealthAboveMaximum() {
        player1.setMaxHealthPoints(100);
        player1.setCurrentHealthPoints(120);

        PlayerUpdater.updateHealthAtEndOfTurn(player1);

        assertThat(player1.getCurrentHealthPoints(), is(100));
    }

    @Test
    @DisplayName("Negative health returns to zero when maximum health is zero")
    void testInvalidHealthState() {
        PlayerUpdater.addXp(player1, 27);

        player1.setMaxHealthPoints(0);
        player1.setCurrentHealthPoints(-1);

        PlayerUpdater.updateHealthAtEndOfTurn(player1);

        assertThat(player1.getCurrentHealthPoints(), is(0));
    }

    // ------------- Health - Class-specific Rules -----------

    // --- Adventurer ---
    @Test
    @DisplayName("Adventurer regenerates more health at level 3")
    void testAdventurerLevel3Healing() {
        player1.setMaxHealthPoints(100);
        player1.setCurrentHealthPoints(40);

        PlayerUpdater.addXp(player1, 27);
        PlayerUpdater.updateHealthAtEndOfTurn(player1);

        assertThat(player1.getCurrentHealthPoints(), is(42));
    }

    // --- Archer ---
    @Test
    @DisplayName("Archer regenerates one health point without a Magic Bow")
    void testArcherHealing() {
        Player player = createPlayer(CharacterType.ARCHER);

        PlayerUpdater.updateHealthAtEndOfTurn(player);

        assertThat(player.getCurrentHealthPoints(), is(41));
    }

    @Test
    @DisplayName("Magic Bow changes the Archer's healing amount")
    void testArcherWithMagicBow() {
        Player archer = createPlayer(CharacterType.ARCHER);
        Item magicBow = new Item(ItemType.MAGIC_BOW);

        boolean itemAdded = archer.addItem(magicBow);
        assertTrue(itemAdded);

        PlayerUpdater.updateHealthAtEndOfTurn(archer);

        assertThat(archer.getCurrentHealthPoints(), is(45));
    }

    // --- Dwarf ---
    @Test
    @DisplayName("Dwarf regenerates one health point without a Holy Elixir")
    void testDwarfHealing() {
        Player player = createPlayer(CharacterType.DWARF);

        PlayerUpdater.updateHealthAtEndOfTurn(player);

        assertThat(player.getCurrentHealthPoints(), is(41));
    }

    @Test
    @DisplayName("Holy Elixir doubles the Dwarf's healing amount")
    void testDwarfWithHolyElixir() {
        Player dwarf = createPlayer(CharacterType.DWARF);

        Item holyElixir = new Item(ItemType.HOLY_ELIXIR);
        dwarf.addItem(holyElixir);

        int normalHealing = 1;
        int elixirBonus = 1;
        int expectedHealth = dwarf.getCurrentHealthPoints() + normalHealing + elixirBonus;

        PlayerUpdater.updateHealthAtEndOfTurn(dwarf);

        assertThat(dwarf.getCurrentHealthPoints(), is(expectedHealth));
    }

    // --- Goblin ---
    @Test
    @DisplayName("Goblin regenerates two health points")
    void testGoblinHealing() {
        Player goblin = createPlayer(CharacterType.GOBLIN);

        PlayerUpdater.updateHealthAtEndOfTurn(goblin);

        assertThat(goblin.getCurrentHealthPoints(), is(42));
    }

}