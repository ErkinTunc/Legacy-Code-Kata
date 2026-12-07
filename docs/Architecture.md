# Architecture

This project separates the RPG logic from how player information is displayed.

## Project Structure

```text
src/main/java/re/forestier/edu/
├── Main.java                   Interactive console
├── rpg/
│   ├── Player.java             Player state, level and inventory
│   └── PlayerUpdater.java      XP, level-up and health updates
├── characters/
│   ├── Capabilities.java       Character strategy interface
│   ├── CharacterType.java      Character enum and Simple Factory
│   ├── Ability.java            Available character abilities
│   ├── Adventurer.java         Adventurer rules
│   ├── Archer.java             Archer rules
│   ├── Dwarf.java              Dwarf rules
│   └── Goblin.java             Goblin rules
├── items/
│   ├── Item.java               Individual inventory item
│   └── ItemType.java           Item types and shared properties
└── formatting/
    ├── TextFormatter.java      Plain-text player summary
    └── MarkdownFormatter.java  Markdown player summary
```

## How It Works

- `Main` provides an interactive console for gaining XP and displaying player summaries.
- `Player` manages player state and delegates character-specific rules to a `Capabilities` strategy.
- `PlayerUpdater` manages XP progression, loot and health updates.
- `CharacterType` uses a Simple Factory to create the appropriate character strategy.
- `Adventurer`, `Archer`, `Dwarf` and `Goblin` define their own abilities, healing rules and carrying limits.
- `Item` represents an inventory item and uses `ItemType` for its properties.
- `TextFormatter` and `MarkdownFormatter` read player data and return formatted text without changing game state.

## Testing

Tests are under `src/test/java`. JUnit checks behavior, ApprovalTests protects existing text output, JaCoCo measures coverage and PIT checks how well the tests detect code changes.

## UML Class Diagrams

The diagrams below show how the original architecture evolved
through refactoring, encapsulation and the introduction of design patterns.

### Before - v0.1.0

![Original UML Class Diagram](/docs/imgs/Legacy_Code_Kata_UML_v0.1.0.png)

### After - v0.4.3

![Refactored UML Class Diagram](/docs/imgs/Legacy_Code_Kata_UML.png)
