# Legacy Code Kata

A Java refactoring project for the **Advanced Software Engineering** course at **ISIMA**.

The goal was to improve an existing RPG codebase without breaking its behavior. I started by testing the code, then refactored its architecture, fixed known bugs, and added new features.

<div align="center">
  <img src="docs/imgs/legacy-refactoring.png"
       alt="Architecture Before and After Refactoring"
       width="800">
</div>

## What I Worked On

**Refactoring & Architecture**

- Refactored the code by encapsulating player data and separating RPG logic from display
- Applied Strategy and Simple Factory to separate character-specific rules
- Replaced string-based identifiers and nested maps with enums and `EnumMap`

**Testing & Code Quality**

- Added JUnit 5 tests and ApprovalTests to protect existing behavior
- Fixed Adventurer level-2 abilities and skipped-level progression bugs
- Used JaCoCo and PIT to evaluate test quality, with GitHub Actions for automated builds and tests

**New Features**

- Added the Goblin character, item objects, selling and inventory weight limits
- Extended player level progression from level 5 to level 8
- Implemented Markdown player summaries using TDD
- Added an interactive console for player progression and text/Markdown display

## Example: Fixing Level Progression

In this RPG game, players gain experience points (XP) to reach new levels and improve their abilities.

Before the fix, skipping multiple levels at once could cause players to miss some ability upgrades. For example, a Dwarf jumping from level 1 to level 3 did not receive the defense (DEF) upgrade from level 2.

I fixed this by applying ability updates for every level reached and added JUnit tests to verify the behavior.

[Implementation](src/main/java/re/forestier/edu/rpg/PlayerUpdater.java) | [Tests](src/test/java/re/forestier/edu/rpg/UpdatePlayerTest.java)

## Test Results

<div align="center">

<div align="center">
  <img src="docs/imgs/test_results_table_cropped.png"
       alt="Test Results"
       width="350">
</div>

Both plain-text and Markdown Golden Master tests pass.

[Full test reports](https://github.com/ErkinTunc/Legacy-Code-Kata/releases)

</div>

## Quick Start

**Requirements:** Java 21

From the project root, on Windows PowerShell:

```powershell
# Run tests
.\gradlew.bat clean test

# Generate JaCoCo report
.\gradlew.bat jacocoTestReport

# Run PIT mutation tests
.\gradlew.bat pitest

# Generate Javadoc
.\gradlew.bat javadoc

# Run the example
.\gradlew.bat --console=plain -q run
```

The example creates a Dwarf player, adds XP twice and displays the player's state after each update.

## Reports

- **JUnit:** `build/reports/tests/test/index.html`
- **JaCoCo:** `build/reports/jacoco/test/html/index.html`
- **PIT:** `build/reports/pitest/`
- **Javadoc:** `build/docs/javadoc/index.html`

See [Releases](https://github.com/ErkinTunc/Legacy-Code-Kata/releases) for the development history and test reports.

## Documentation

- [Architecture](docs/Architecture.md)
- [Development Notes & Original Assignment](docs/README.md)

## Original Project

This project is based on a Java kata provided as part of the Advanced Software Engineering course at ISIMA (Université Clermont Auvergne).

Course materials: [Florian Forestier and Justine Bachelard](https://edu.forestier.re/).

The original code was extended and refactored for educational purposes.
## AI Usage

I used AI to help plan my work, identify missing test cases, review Java code, and discuss refactoring options.

AI was used in the following areas:

- **Testing:** Discussing edge cases and providing JUnit test examples
- **Implementation and refactoring:** Exploring alternative solutions, reviewing code and providing Java code examples
- **Documentation:** Helping draft and improve project documentation

I used some of these suggestions during implementation, adapted or simplified them when needed, and verified the changes through testing.

## Author

[Erkin Tunc Boya](https://github.com/ErkinTunc)