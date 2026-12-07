package re.forestier.edu;

import java.util.ArrayList;
import java.util.Scanner;

import re.forestier.edu.characters.CharacterType;
import re.forestier.edu.formatting.TextFormatter;
import re.forestier.edu.formatting.MarkdownFormatter;
import re.forestier.edu.rpg.Player;
import re.forestier.edu.rpg.PlayerUpdater;

/**
 * Demonstrates player progression and the available display formats.
 */
public class Main {

    private static final int STARTING_MONEY = 200;
    private static final int XP_REWARD = 20;

    public static void main(String[] args) {

        Player player = new Player(
                "Florian",
                "Ruzberg de Rivehaute",
                CharacterType.DWARF,
                STARTING_MONEY,
                new ArrayList<>());

        try (Scanner scanner = new Scanner(System.in)) {

            while (true) {

                displayMenu();

                if (!scanner.hasNextLine()) {
                    return;
                }

                switch (scanner.nextLine().trim()) {

                    case "1" -> {
                        PlayerUpdater.addXp(player, XP_REWARD);
                        System.out.println("You gained 20 XP!");
                    }

                    case "2" -> System.out.println(
                            TextFormatter.getPlayerSummary(player));

                    case "3" -> System.out.println(
                            MarkdownFormatter.getPlayerSummary(player));

                    case "0" -> {
                        return;
                    }

                    default -> System.out.println("Invalid option.");
                }
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n===== RPG MENU =====");
        System.out.println("1. Gain XP");
        System.out.println("2. Display Text");
        System.out.println("3. Display Markdown");
        System.out.println("0. Exit");
        System.out.print("Choice: ");
    }
}