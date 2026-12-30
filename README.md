# Treasure Hunt Adventure

A beginner-friendly Java console game based on the project brief.

## Files

- `Game.java` starts the game and reads keyboard input.
- `Player.java` stores the player's health, coins, keys, position, and shield.
- `GameMap.java` creates and displays the 5 by 5 grid.
- `GameItem.java` is the parent class for items.
- `Coin.java`, `Snake.java`, `Trap.java`, `Key.java`, `HealthPotion.java`, `Shield.java`, `Clue.java`, and `Treasure.java` define item actions.
- `GameManager.java` handles movement and game rules.

## Run the game

Open a terminal in this folder and run:

```text
javac *.java
java Game
```

Use W to move up, A to move left, S to move down, and D to move right. Enter Q to quit.

The treasure is always at `(4, 4)`. Find the randomly placed key before reaching it. The map shows `?` for a hidden square, `P` for your position, and the item's letter after you visit that square.
