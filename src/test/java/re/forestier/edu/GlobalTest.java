
package re.forestier.edu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import re.forestier.edu.rpg.Affichage;
import re.forestier.edu.rpg.Player;
import re.forestier.edu.rpg.UpdatePlayer;

import java.util.ArrayList;

import static org.approvaltests.Approvals.verify;

public class GlobalTest {

    private Player player1;

    @BeforeEach
    void setUp() {
        player1 = new Player(
                "Florian",
                "Gnognak le Barbare",
                "ADVENTURER",
                200,
                new ArrayList<>());
    }

    // ----------- Golden Master Test -----------

    @Test
    void testAffichageBase() {
        UpdatePlayer.addXp(player1, 20);

        String fullSummary = Affichage.getPlayerSummary(player1);

        String inventoryHeader = "Inventaire :";
        String[] summaryParts = fullSummary.split(inventoryHeader, 2);

        String summaryWithoutRandomItems = summaryParts[0] + inventoryHeader;

        verify(summaryWithoutRandomItems);
    }
}
