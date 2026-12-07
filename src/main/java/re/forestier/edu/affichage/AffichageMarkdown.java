package re.forestier.edu.affichage;

import re.forestier.edu.items.Item;
import re.forestier.edu.rpg.Player;

/**
 * Creates a Markdown text with the player's information
 * 
 * @author Erkin Tunc Boya
 */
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
                .append(markdownLevelAndXp(player))
                .append(markdownAbilities(player))
                .append(markdownInventory(player));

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

    private static String markdownAbilities(Player player) {
        StringBuilder result = new StringBuilder();

        result
                .append("\n")
                .append("## Capacités")
                .append("\n");

        player.getAbilities().forEach((name, level) -> {

            result
                    .append("* ")
                    .append(name)
                    .append(" : ")
                    .append(level)
                    .append("\n");
        });

        return result.toString();
    }

    private static String markdownInventory(Player player) {
        StringBuilder result = new StringBuilder();

        result
                .append("\n")
                .append("## Inventaire")
                .append("\n");

        for (Item item : player.getInventory()) {
            result
                    .append("* ")
                    .append(item.getName())
                    .append(" : *")
                    .append(item.getDescription())
                    .append("*\n");
        }

        return result.toString();
    }

}