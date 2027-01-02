# Treasure Hunt Adventure (Beginner Java)

A beginner-friendly console-based Java game built using object-oriented programming.

## Files

- `Game.java` - Main method and game start
- `Player.java` - Player health, coins, position, key and shield
- `GameItem.java` - Parent class for game items
- `Coin.java` - Adds coins
- `Snake.java` - Reduces health or is blocked by a shield
- `Trap.java` - Reduces health
- `Key.java` - Gives the player a key
- `Shield.java` - Protects against one snake attack
- `HealthPotion.java` - Restores health
- `Clue.java` - Displays a hint
- `Treasure.java` - Checks whether the player has a key
- `GameMap.java` - Creates and displays the 5 x 5 map
- `GameManager.java` - Controls movement and win/lose conditions

## How to run

Install the Java JDK. Open a terminal in this folder and run:

```bash
javac *.java
java Game
```

## Controls

- W - Move up
- A - Move left
- S - Move down
- D - Move right

## Game rules

- Start at the top-left corner with 100 health.
- Coins add 10 coins.
- A snake removes 20 health unless a shield protects you.
- A trap removes 10 health.
- A health potion restores 20 health, up to 100.
- Find the key before reaching the treasure.
- The game ends when health reaches zero or the treasure is found.
