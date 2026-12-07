package re.forestier.edu;

import re.forestier.edu.rpg.UpdatePlayer;
import re.forestier.edu.affichage.Affichage;
import re.forestier.edu.characters.CharacterType;
import re.forestier.edu.rpg.Player;

import java.util.ArrayList;

/**
 * Demonstrates basic player progression and inventory behavior.
 */
public class Main {

    /**
     * Runs a demonstration of player creation,
     * experience progression and player summary display.
     *
     * @param args command-line arguments, currently unused
     */
    public static void main(String[] args) {

        Player firstPlayer = new Player(
                "Florian",
                "Ruzberg de Rivehaute",
                CharacterType.DWARF,
                200,
                new ArrayList<>());

        firstPlayer.addGameMoney(400);

        UpdatePlayer.addXp(firstPlayer, 15);
        System.out.println(Affichage.getPlayerSummary(firstPlayer));

        System.out.println("------------------");

        UpdatePlayer.addXp(firstPlayer, 20);
        System.out.println(Affichage.getPlayerSummary(firstPlayer));
    }

}