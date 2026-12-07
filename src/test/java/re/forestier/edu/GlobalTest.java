
package re.forestier.edu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import re.forestier.edu.rpg.Player;
import re.forestier.edu.rpg.UpdatePlayer;
import re.forestier.edu.affichage.Affichage;
import re.forestier.edu.characters.CharacterType;
import re.forestier.edu.items.Item;

import java.util.ArrayList;

import static org.approvaltests.Approvals.verify;

public class GlobalTest {

    private Player player1;

    @BeforeEach
    void setUp() {
        player1 = new Player(
                "Florian",
                "Gnognak le Barbare",
                CharacterType.ADVENTURER,
                200,
                new ArrayList<>());
    }

    // ----------- Golden Master Test -----------

    @Test
    @DisplayName("Player summary matches the Golden Master")
    void testAffichageBase() {
        UpdatePlayer.addXp(player1, 20);

        clearInventory(player1);

        verify(Affichage.getPlayerSummary(player1));
    }

    // -------- Helper Methods ----------

    private static void clearInventory(Player player) {
        for (Item item : player.getInventory()) {
            boolean sold = player.sellItem(item);

            if (sold) {
                player.removeGameMoney(item.getValue());
            }
        }
    }
}
