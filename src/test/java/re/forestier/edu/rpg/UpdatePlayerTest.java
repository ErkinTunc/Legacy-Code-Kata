package re.forestier.edu.rpg;

import org.junit.jupiter.api.*;

import re.forestier.edu.rpg.UpdatePlayer;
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
                "ADVENTURER",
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

    private Player createPlayer(String type) {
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
        var abilities = UpdatePlayer.abilitiesPerTypeAndLevel()
                .get("ADVENTURER");

        assertThat(abilities.get(1),
                is(Map.of("INT", 1, "DEF", 1,
                        "ATK", 3, "CHA", 2)));

        assertThat(abilities.get(2),
                is(Map.of("INT", 2, "CHA", 3)));

        assertThat(abilities.get(3),
                is(Map.of("ATK", 5, "ALC", 1)));

        assertThat(abilities.get(4),
                is(Map.of("DEF", 3)));

        assertThat(abilities.get(5),
                is(Map.of("VIS", 1, "DEF", 4)));
    }

    @Test
    void testArcherAbilities() {
        var abilities = UpdatePlayer.abilitiesPerTypeAndLevel()
                .get("ARCHER");

        assertThat(abilities.get(1),
                is(Map.of("INT", 1, "ATK", 3,
                        "CHA", 1, "VIS", 3)));

        assertThat(abilities.get(2),
                is(Map.of("DEF", 1, "CHA", 2)));

        assertThat(abilities.get(3),
                is(Map.of("ATK", 3)));

        assertThat(abilities.get(4),
                is(Map.of("DEF", 2)));

        assertThat(abilities.get(5),
                is(Map.of("ATK", 4)));
    }

    @Test
    void testDwarfAbilities() {
        var abilities = UpdatePlayer.abilitiesPerTypeAndLevel()
                .get("DWARF");

        assertThat(abilities.get(1),
                is(Map.of("ALC", 4, "INT", 1, "ATK", 3)));

        assertThat(abilities.get(2),
                is(Map.of("DEF", 1, "ALC", 5)));

        assertThat(abilities.get(3),
                is(Map.of("ATK", 4)));

        assertThat(abilities.get(4),
                is(Map.of("DEF", 2)));

        assertThat(abilities.get(5),
                is(Map.of("CHA", 1)));
    }

    @Test
    void testGoblinAbilities() {
        var abilities = UpdatePlayer.abilitiesPerTypeAndLevel()
                .get("GOBLIN");

        assertThat(abilities.get(1),
                is(Map.of("INT", 2, "ATK", 2, "ALC", 1)));

        assertThat(abilities.get(2),
                is(Map.of("ATK", 3, "ALC", 4)));

        assertThat(abilities.get(3),
                is(Map.of("VIS", 1)));

        assertThat(abilities.get(4),
                is(Map.of("DEF", 1)));

        assertThat(abilities.get(5),
                is(Map.of("DEF", 2, "ATK", 4)));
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

        assertThat(player1.getAbilities().get("INT"), is(2));
        assertThat(player1.getAbilities().get("CHA"), is(3));
    }

    @Test
    void testAddXpUpdatesAbilities() {
        UpdatePlayer.addXp(player1, 27);

        assertThat(player1.getLevel(), is(3));
        assertThat(player1.getAbilities().get("ATK"), is(5));
        assertThat(player1.getAbilities().get("ALC"), is(1));
    }

    @Test
    void testAdventurerSkippedLevelAbilities() {
        Player adventurer = createPlayer("ADVENTURER");

        boolean result = UpdatePlayer.addXp(adventurer, 57);

        assertThat(result, is(true));
        assertThat(adventurer.getLevel(), is(4));
        assertThat(adventurer.getInventory().size(), is(1));

        assertThat(adventurer.getAbilities(),
                is(Map.of(
                        "INT", 2,
                        "ATK", 5,
                        "CHA", 3,
                        "ALC", 1,
                        "DEF", 3)));
    }

    @Test
    void testArcherLevelUpAbilities() {
        Player archer = createPlayer("ARCHER");

        UpdatePlayer.addXp(archer, 10);

        assertThat(archer.getLevel(), is(2));
        assertThat(archer.getAbilities(),
                is(Map.of(
                        "INT", 1,
                        "ATK", 3,
                        "CHA", 2,
                        "VIS", 3,
                        "DEF", 1)));
    }

    @Test
    void testDwarfSkippedLevelAbilities() {
        Player dwarf = createPlayer("DWARF");

        UpdatePlayer.addXp(dwarf, 27);

        assertThat(dwarf.getLevel(), is(3));
        assertThat(dwarf.getAbilities(),
                is(Map.of(
                        "INT", 1,
                        "ATK", 4,
                        "ALC", 5,
                        "DEF", 1)));
    }

    @Test
    void testGoblinSkippedLevelAbilities() {
        Player goblin = createPlayer("GOBLIN");

        UpdatePlayer.addXp(goblin, 111);

        assertThat(goblin.getLevel(), is(5));
        assertThat(goblin.getAbilities(),
                is(Map.of(
                        "INT", 2,
                        "ATK", 4,
                        "ALC", 4,
                        "VIS", 1,
                        "DEF", 2)));
    }

    @Test
    void testAbilitiesPreservedAfterLevel5() {
        String[] avatarClasses = {
                "ADVENTURER", "ARCHER", "DWARF", "GOBLIN"
        };

        for (String avatarClass : avatarClasses) {
            Player player = createPlayer(avatarClass);

            UpdatePlayer.addXp(player, 111);
            Map<String, Integer> level5Abilities = Map.copyOf(player.getAbilities());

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
        Player player = createPlayer("ARCHER");

        UpdatePlayer.updateHealthAtEndOfTurn(player);

        assertThat(player.getCurrentHealthPoints(), is(41));
    }

    @Test
    void testArcherWithMagicBow() {
        Player archer = createPlayer("ARCHER");
        Item magicBow = new Item(ItemType.MAGIC_BOW);

        boolean itemAdded = archer.addItem(magicBow);
        assertTrue(itemAdded);

        UpdatePlayer.updateHealthAtEndOfTurn(archer);

        assertThat(archer.getCurrentHealthPoints(), is(45));
    }

    // --- Dwarf ---
    @Test
    void testDwarfHealing() {
        Player player = createPlayer("DWARF");

        UpdatePlayer.updateHealthAtEndOfTurn(player);

        assertThat(player.getCurrentHealthPoints(), is(41));
    }

    @Test
    void testDwarfWithHolyElixir() {
        Player dwarf = createPlayer("DWARF");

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
        Player goblin = createPlayer("GOBLIN");

        UpdatePlayer.updateHealthAtEndOfTurn(goblin);

        assertThat(goblin.getCurrentHealthPoints(), is(42));
    }

}