package re.forestier.edu.affichage;

import org.junit.jupiter.api.*;

import re.forestier.edu.rpg.UpdatePlayer;
import re.forestier.edu.rpg.Player;
import re.forestier.edu.affichage.Affichage;
import re.forestier.edu.characters.CharacterType;
import re.forestier.edu.items.Item;
import re.forestier.edu.items.ItemType;

import java.util.ArrayList;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class AffichageTest {

    private Player player1;

    @BeforeEach
    void setUp() {
        player1 = new Player(
                "Florian",
                "Grognak le barbare",
                CharacterType.ADVENTURER,
                100,
                new ArrayList<>());
    }

    // ----------- Player Information -----------

    @Test
    @DisplayName("Displays the player and avatar names")
    void testPlayerInformation() {
        String result = Affichage.getPlayerSummary(player1);

        assertThat(result, containsString(
                "Joueur Grognak le barbare joué par Florian"));
    }

    // ----------- Level and XP -----------

    @Test
    @DisplayName("Displays the current level and total experience")
    void testLevelAndXp() {
        UpdatePlayer.addXp(player1, 5);

        String result = Affichage.getPlayerSummary(player1);

        assertThat(result, containsString(
                "Niveau : 1 (XP totale : 5)"));
    }

    // ----------- Abilities -----------

    @Test
    @DisplayName("Displays the player's abilities and their values")
    void testAbilities() {
        String result = Affichage.getPlayerSummary(player1);

        assertThat(result, containsString("Capacités :"));
        assertThat(result, containsString("INT : 1"));
        assertThat(result, containsString("DEF : 1"));
        assertThat(result, containsString("ATK : 3"));
        assertThat(result, containsString("CHA : 2"));
    }

    // ----------- Empty Inventory -----------

    @Test
    @DisplayName("Displays an empty inventory section")
    void testEmptyInventory() {
        String result = Affichage.getPlayerSummary(player1);

        assertThat(result, endsWith("Inventaire :"));
    }

    // ----------- Inventory With Items -----------

    @Test
    @DisplayName("Displays items present in the inventory")
    void testInventoryWithItems() {
        player1.addItem(new Item(ItemType.MAGIC_BOW));
        player1.addItem(new Item(ItemType.HOLY_ELIXIR));

        String result = Affichage.getPlayerSummary(player1);

        assertThat(result, containsString("Magic Bow"));
        assertThat(result, containsString("Holy Elixir"));
    }
}