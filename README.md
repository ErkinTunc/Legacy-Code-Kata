# Legacy Code Kata

A Java RPG kata project for the **Advanced Software Engineering** course at **ISIMA**.

The goal was to improve an existing Java codebase. I started by testing its behavior, then refactored the code, fixed known bugs, and added new features.

## What I Worked On

- Added JUnit 5 tests and ApprovalTests to protect existing behavior
- Refactored the code by encapsulating player data and separating RPG logic from display
- Fixed Adventurer level-2 abilities and skipped-level progression bugs
- Added the Goblin character, item objects, selling and inventory weight limits
- Extended player level progression from level 5 to level 8
- Implemented Markdown player summaries using TDD
- Used JaCoCo and PIT to evaluate test quality, with GitHub Actions for automated builds and tests

## Example: Fixing Level Progression

In this RPG game, players gain experience points (XP) to reach new levels and improve their abilities.

Before the fix, skipping multiple levels at once could cause players to miss some ability upgrades. For example, a Dwarf jumping from level 1 to level 3 did not receive the defense (DEF) upgrade from level 2.

I fixed this by applying ability updates for every level reached and added JUnit tests to verify the behavior.

[Implementation](src/main/java/re/forestier/edu/rpg/UpdatePlayer.java) | [Tests](src/test/java/re/forestier/edu/rpg/UpdatePlayerTest.java)

## Test Results

| Tool | Result |
|---|---|
| JUnit | 75 tests passed |
| JaCoCo | 95% instruction, 96% branch coverage |
| PIT | 95% mutation coverage, 98% test strength |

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