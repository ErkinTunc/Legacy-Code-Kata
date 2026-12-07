package re.forestier.edu.rpg;

import org.junit.jupiter.api.*;

import re.forestier.edu.rpg.UpdatePlayer;
import re.forestier.edu.characters.Ability;
import re.forestier.edu.characters.Adventurer;
import re.forestier.edu.characters.Archer;
import re.forestier.edu.characters.Capabilities;
import re.forestier.edu.characters.CharacterType;
import re.forestier.edu.characters.Dwarf;
import re.forestier.edu.characters.Goblin;
import re.forestier.edu.items.Item;
import re.forestier.edu.items.ItemType;
import re.forestier.edu.rpg.Player;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import java.util.ArrayList;
import java.util.Map;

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

    // ----------- Abilities Tests -----------

    @Test
    void testAdventurerAbilities() {
        Capabilities adventurer = new Adventurer();

        assertThat(adventurer.getAbilitiesForLevel(1),
                is(Map.of(Ability.INT, 1, Ability.DEF, 1, Ability.ATK, 3, Ability.CHA, 2)));

        assertThat(adventurer.getAbilitiesForLevel(2), is(Map.of(Ability.INT, 2, Ability.CHA, 3)));

        assertThat(adventurer.getAbilitiesForLevel(3), is(Map.of(Ability.ATK, 5, Ability.ALC, 1)));

        assertThat(adventurer.getAbilitiesForLevel(4), is(Map.of(Ability.DEF, 3)));

        assertThat(adventurer.getAbilitiesForLevel(5), is(Map.of(Ability.VIS, 1, Ability.DEF, 4)));
    }

    @Test
    void testArcherAbilities() {
        Capabilities archer = new Archer();

        assertThat(archer.getAbilitiesForLevel(1),
                is(Map.of(Ability.INT, 1, Ability.ATK, 3, Ability.CHA, 1, Ability.VIS, 3)));

        assertThat(archer.getAbilitiesForLevel(2), is(Map.of(Ability.DEF, 1, Ability.CHA, 2)));

        assertThat(archer.getAbilitiesForLevel(3), is(Map.of(Ability.ATK, 3)));

        assertThat(archer.getAbilitiesForLevel(4), is(Map.of(Ability.DEF, 2)));

        assertThat(archer.getAbilitiesForLevel(5), is(Map.of(Ability.ATK, 4)));
    }

    @Test
    void testDwarfAbilities() {
        Capabilities dwarf = new Dwarf();

        assertThat(dwarf.getAbilitiesForLevel(1), is(Map.of(Ability.ALC, 4, Ability.INT, 1, Ability.ATK, 3)));

        assertThat(dwarf.getAbilitiesForLevel(2), is(Map.of(Ability.DEF, 1, Ability.ALC, 5)));

        assertThat(dwarf.getAbilitiesForLevel(3), is(Map.of(Ability.ATK, 4)));

        assertThat(dwarf.getAbilitiesForLevel(4), is(Map.of(Ability.DEF, 2)));

        assertThat(dwarf.getAbilitiesForLevel(5), is(Map.of(Ability.CHA, 1)));
    }

    @Test
    void testGoblinAbilities() {
        Capabilities goblin = new Goblin();

        assertThat(goblin.getAbilitiesForLevel(1), is(Map.of(Ability.INT, 2, Ability.ATK, 2, Ability.ALC, 1)));

        assertThat(goblin.getAbilitiesForLevel(2), is(Map.of(Ability.ATK, 3, Ability.ALC, 4)));

        assertThat(goblin.getAbilitiesForLevel(3), is(Map.of(Ability.VIS, 1)));

        assertThat(goblin.getAbilitiesForLevel(4), is(Map.of(Ability.DEF, 1)));

        assertThat(goblin.getAbilitiesForLevel(5), is(Map.of(Ability.DEF, 2, Ability.ATK, 4)));
    }

    // ----------- XP & Level Progression -------------------------

    @Test
    void testAddXpWithoutLevelUp() {
        boolean result = UpdatePlayer.addXp(player1, 5);

        assertThat(player1.getXp(), is(5));
        assertThat(player1.getLevel(), is(1));
        assertThat(result, is(false));
    }

    @Test
    void testAddXpWithLevelUp() {
        boolean result = UpdatePlayer.addXp(player1, 10);

        assertThat(player1.getXp(), is(10));
        assertThat(player1.getLevel(), is(2));
        assertThat(result, is(true));
        assertThat(player1.getInventory().size(), is(1)); // Add a random item

        assertThat(player1.getAbilities().get(Ability.INT), is(2));
        assertThat(player1.getAbilities().get(Ability.CHA), is(3));
    }

    @Test
    void testAddXpUpdatesAbilities() {
        UpdatePlayer.addXp(player1, 27);

        assertThat(player1.getLevel(), is(3));
        assertThat(player1.getAbilities().get(Ability.ATK), is(5));
        assertThat(player1.getAbilities().get(Ability.ALC), is(1));
    }

    @Test
    void testAdventurerSkippedLevelAbilities() {
        Player adventurer = createPlayer(CharacterType.ADVENTURER);

        boolean result = UpdatePlayer.addXp(adventurer, 57);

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
    void testArcherLevelUpAbilities() {
        Player archer = createPlayer(CharacterType.ARCHER);

        UpdatePlayer.addXp(archer, 10);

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
    void testDwarfSkippedLevelAbilities() {
        Player dwarf = createPlayer(CharacterType.DWARF);

        UpdatePlayer.addXp(dwarf, 27);

        assertThat(dwarf.getLevel(), is(3));
        assertThat(dwarf.getAbilities(),
                is(Map.of(
                        Ability.INT, 1,
                        Ability.ATK, 4,
                        Ability.ALC, 5,
                        Ability.DEF, 1)));
    }

    @Test
    void testGoblinSkippedLevelAbilities() {
        Player goblin = createPlayer(CharacterType.GOBLIN);

        UpdatePlayer.addXp(goblin, 111);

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
    void testAbilitiesPreservedAfterLevel5() {

        for (CharacterType characterType : CharacterType.values()) {
            Player player = createPlayer(characterType);

            UpdatePlayer.addXp(player, 111);

            Map<Ability, Integer> level5Abilities = Map.copyOf(player.getAbilities());

            UpdatePlayer.addXp(player, 835);

            assertThat(player.getLevel(), is(8));
            assertThat(player.getAbilities(), is(level5Abilities));
        }
    }

    // ------------ Health - General Rules --------------

    @Test
    void testPlayerKO() {
        player1.setMaxHealthPoints(100);
        player1.setCurrentHealthPoints(0);

        UpdatePlayer.updateHealthAtEndOfTurn(player1);
        assertThat(player1.getCurrentHealthPoints(), is(0));

        assertThat(
                outputStream.toString(),
                containsString("Le joueur est KO !"));
    }

    @Test
    void testHealthBelowHalf() {
        player1.setMaxHealthPoints(100);
        player1.setCurrentHealthPoints(40);

        UpdatePlayer.updateHealthAtEndOfTurn(player1);

        assertThat(player1.getCurrentHealthPoints(), is(41)); // player1 starts with Level1
        // 40 + 2 - 1 = 41
    }

    @Test
    void testHealthExactlyHalf() {
        player1.setMaxHealthPoints(100);
        player1.setCurrentHealthPoints(50);

        UpdatePlayer.updateHealthAtEndOfTurn(player1);

        assertThat(player1.getCurrentHealthPoints(), is(50));
    }

    @Test
    void testHealthAboveMaximum() {
        player1.setMaxHealthPoints(100);
        player1.setCurrentHealthPoints(120);

        UpdatePlayer.updateHealthAtEndOfTurn(player1);

        assertThat(player1.getCurrentHealthPoints(), is(100));
    }

    @Test
    void testInvalidHealthState() {
        UpdatePlayer.addXp(player1, 27);

        player1.setMaxHealthPoints(0);
        player1.setCurrentHealthPoints(-1);

        UpdatePlayer.updateHealthAtEndOfTurn(player1);

        assertThat(player1.getCurrentHealthPoints(), is(0));
    }

    // ------------- Health - Class-specific Rules -----------

    // --- Adventurer ---
    @Test
    void testAdventurerLevel3Healing() {
        player1.setMaxHealthPoints(100);
        player1.setCurrentHealthPoints(40);

        UpdatePlayer.addXp(player1, 27);
        UpdatePlayer.updateHealthAtEndOfTurn(player1);

        assertThat(player1.getCurrentHealthPoints(), is(42));
    }

    // --- Archer ---
    @Test
    void testArcherHealing() {
        Player player = createPlayer(CharacterType.ARCHER);

        UpdatePlayer.updateHealthAtEndOfTurn(player);

        assertThat(player.getCurrentHealthPoints(), is(41));
    }

    @Test
    void testArcherWithMagicBow() {
        Player archer = createPlayer(CharacterType.ARCHER);
        Item magicBow = new Item(ItemType.MAGIC_BOW);

        boolean itemAdded = archer.addItem(magicBow);
        assertTrue(itemAdded);

        UpdatePlayer.updateHealthAtEndOfTurn(archer);

        assertThat(archer.getCurrentHealthPoints(), is(45));
    }

    // --- Dwarf ---
    @Test
    void testDwarfHealing() {
        Player player = createPlayer(CharacterType.DWARF);

        UpdatePlayer.updateHealthAtEndOfTurn(player);

        assertThat(player.getCurrentHealthPoints(), is(41));
    }

    @Test
    void testDwarfWithHolyElixir() {
        Player dwarf = createPlayer(CharacterType.DWARF);

        Item holyElixir = new Item(ItemType.HOLY_ELIXIR);
        dwarf.addItem(holyElixir);

        int normalHealing = 1;
        int elixirBonus = 1;
        int expectedHealth = dwarf.getCurrentHealthPoints() + normalHealing + elixirBonus;

        UpdatePlayer.updateHealthAtEndOfTurn(dwarf);

        assertThat(dwarf.getCurrentHealthPoints(), is(expectedHealth));
    }

    // --- Goblin ---
    @Test
    void testGoblinHealing() {
        Player goblin = createPlayer(CharacterType.GOBLIN);

        UpdatePlayer.updateHealthAtEndOfTurn(goblin);

        assertThat(goblin.getCurrentHealthPoints(), is(42));
    }

}