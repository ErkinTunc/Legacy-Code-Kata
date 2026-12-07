package re.forestier.edu.formatting;

import re.forestier.edu.items.Item;
import re.forestier.edu.rpg.Player;

/**
 * Formats player information as plain text.
 * Keeps presentation logic separate from the game rules.
 *
 * @author Erkin Tunc Boya
 */
public class TextFormatter {

    /**
     * Builds a plain-text summary containing player information,
     * abilities and inventory without modifying the player's state.
     *
     * @param player the player to display
     * @return the formatted player summary
     */
    public static String getPlayerSummary(Player player) {

        String playerDescription = "";

        playerDescription += formatPlayerInfo(player);
        playerDescription += formatAbilities(player);
        playerDescription += formatInventory(player);

        return playerDescription;
    }

    // -------- Helper-Methods -------------

    private static String formatPlayerInfo(Player player) {
        StringBuilder result = new StringBuilder();

        result.append("Joueur ")
                .append(player.getAvatarName())
                .append(" joué par ")
                .append(player.getPlayerName());

        result.append("\nNiveau : ")
                .append(player.getLevel())
                .append(" (XP totale : ")
                .append(player.getXp())
                .append(")");

        return result.toString();
    }

    /**
     * Formats the player's abilities in their defined iteration order
     * to keep the displayed output consistent.
     *
     * @param player the player whose abilities are displayed
     * @return the formatted abilities section
     */
    private static String formatAbilities(Player player) {
        StringBuilder result = new StringBuilder("\n\nCapacités :");

        player.getAbilities().forEach((name, level) -> {
            result.append("\n   ")
                    .append(name)
                    .append(" : ")
                    .append(level);
        });

        return result.toString();
    }

    private static String formatInventory(Player player) {
        StringBuilder result = new StringBuilder("\n\nInventaire :");

        for (Item item : player.getInventory()) {
            result.append("\n   ")
                    .append(item.getName())
                    .append(" : ")
                    .append(item.getDescription());
        }

        return result.toString();
    }
}
