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
                .append(markdownPlayerName(player))
                .append(markdownLevelAndXp(player));

        return result.toString();
    }

    // ------------- Helper Methods -------------

    private static String markdownPlayerTitle(Player player) {
        return "# Joueur " + player.getAvatarName() + "\n";
    }

    private static String markdownPlayerName(Player player) {
        return "**Joué par :** " + player.getPlayerName() + "\n";
    }

    private static String markdownLevelAndXp(Player player) {
        StringBuilder result = new StringBuilder();

        result
                .append("**Niveau :** ")
                .append(player.getLevel())
                .append("\n")
                .append("**XP totale :** ")
                .append(player.getXp())
                .append("\n");

        return result.toString();
    }

}