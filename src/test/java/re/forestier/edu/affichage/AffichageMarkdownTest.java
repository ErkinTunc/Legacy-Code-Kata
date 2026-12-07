
package re.forestier.edu.affichage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import re.forestier.edu.affichage.AffichageMarkdown;
import re.forestier.edu.characters.CharacterType;
import re.forestier.edu.items.Item;
import re.forestier.edu.items.ItemType;
import re.forestier.edu.rpg.Player;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class AffichageMarkdownTest {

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

    // ----------- Markdown Player Information Tests -----------

    @Test
    void testMarkdownPlayerTitle() {
        String markdown = AffichageMarkdown.getPlayerSummary(player1);

        assertTrue(markdown.startsWith("# Joueur Grognak le barbare\n"));
    }

    @Test
    void testMarkdownPlayerName() {
        String markdown = AffichageMarkdown.getPlayerSummary(player1);

        assertTrue(markdown.contains("**Joué par :** Florian"));
    }

    @Test
    void testMarkdownLevelAndXp() {
        String markdown = AffichageMarkdown.getPlayerSummary(player1);

        assertTrue(markdown.contains("**Niveau :** 1"));
        assertTrue(markdown.contains("**XP totale :** 0"));
    }

    @Test
    void testMarkdownAbilities() {
        String markdown = AffichageMarkdown.getPlayerSummary(player1);

        assertTrue(markdown.contains("## Capacités\n"));
        assertTrue(markdown.contains("* INT : 1\n"));
        assertTrue(markdown.contains("* DEF : 1\n"));
        assertTrue(markdown.contains("* ATK : 3\n"));
        assertTrue(markdown.contains("* CHA : 2\n"));
    }

    // ----- Inventory Tests -----

    @Test
    void testMarkdownEmptyInventory() {
        String markdown = AffichageMarkdown.getPlayerSummary(player1);

        assertTrue(markdown.contains("## Inventaire\n"));
    }

    @Test
    void testMarkdownInventoryWithItem() {
        Item item = new Item(ItemType.LOOKOUT_RING);
        assertTrue(player1.addItem(item));

        String markdown = AffichageMarkdown.getPlayerSummary(player1);

        assertTrue(markdown.contains("## Inventaire\n"));
        assertTrue(markdown.contains("* Lookout Ring : *Prevents surprise attacks*"));
    }

    @Test
    void testMarkdownInventoryWithMultipleItems() {
        player1.addItem(new Item(ItemType.LOOKOUT_RING));
        player1.addItem(new Item(ItemType.HOLY_ELIXIR));

        String markdown = AffichageMarkdown.getPlayerSummary(player1);

        assertTrue(markdown.contains("* Lookout Ring : *Prevents surprise attacks*"));
        assertTrue(markdown.contains("* Holy Elixir : *Recover your HP*"));
    }

}
