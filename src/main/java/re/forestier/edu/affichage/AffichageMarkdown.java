package re.forestier.edu.affichage;

import re.forestier.edu.rpg.Player;

public class AffichageMarkdown {

    /**
     * @param player the chosen player
     * @return the player's information, abilities and inventory as a String
     *         in markdown format
     */
    public static String getPlayerSummary(Player player) {
        StringBuilder result = new StringBuilder();
        result
                .append(markdownPlayerTitle(player))
                .append(markdownPlayerName(player));

        return result.toString();
    }

    private static String markdownPlayerTitle(Player player) {
        return "# Joueur " + player.getAvatarName() + "\n";
    }

    private static String markdownPlayerName(Player player) {
        return "**Joué par :** " + player.getPlayerName() + "\n";
    }

}