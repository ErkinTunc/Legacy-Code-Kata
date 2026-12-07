package re.forestier.edu.formatting;

import re.forestier.edu.items.Item;
import re.forestier.edu.rpg.Player;

/**
 * Formats player information as a Markdown document.
 * Keeps Markdown formatting separate from the game rules.
 *
 * @author Erkin Tunc Boya
 */
public class MarkdownFormatter {

    /**
     * Builds a Markdown summary containing player information,
     * abilities and inventory without modifying the player's state.
     *
     * @param player the player to display
     * @return the player summary in Markdown format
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

    /**
     * Formats the player's abilities as a Markdown list
     * while preserving their defined iteration order.
     *
     * @param player the player whose abilities are displayed
     * @return the Markdown abilities section
     */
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