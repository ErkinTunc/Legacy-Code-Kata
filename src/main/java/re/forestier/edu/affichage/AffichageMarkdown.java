package re.forestier.edu.affichage;

import re.forestier.edu.rpg.Player;

public class AffichageMarkdown {

    /**
     * @param player the chosen player
     * @return the player's information, abilities and inventory as a String
     *         in markdown format
     */
    public static String getPlayerSummary(Player player) {
        return "# Joueur " + player.getAvatarName() + "\n";
    }
}