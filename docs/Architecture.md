# Architecture

This project separates the RPG logic from how player information is displayed.

## Project Structure

```text
src/main/java/re/forestier/edu/
├── Main.java                  Example entry point
├── rpg/
│   ├── Player.java            Player state, level and inventory
│   ├── UpdatePlayer.java      XP, level-up and health updates
│   ├── CharacterRules.java    Class abilities, healing and carry limits
│   ├── Item.java              Item data
│   └── ItemCatalog.java       Predefined items and their properties
└── affichage/
    ├── Affichage.java         Plain-text player summary
    └── AffichageMarkdown.java Markdown player summary
```

## How It Works

- `Main` creates a player and runs a small example.
- `UpdatePlayer` updates the `Player` using rules from `CharacterRules` and items from `ItemCatalog`.
- `Affichage` and `AffichageMarkdown` read player data and return formatted text without changing game state.

## Testing

Tests are under `src/test/java`. JUnit checks behavior, ApprovalTests protects existing text output, JaCoCo measures coverage and PIT checks how well the tests detect code changes.

## UML Class Diagram

The diagram below shows the main classes, packages and their relationships.

![UML Class Diagram](/docs/imgs/Legacy_Code_Kata_UML.png)
