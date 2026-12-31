import java.util.Scanner;

class GameItem {
    public void action(Player p) {
    }
}

class Player {
    int health = 100;
    int coins = 0;
    int keys = 0;
    int row = 0;
    int col = 0;
    boolean shield = false;
}

class Coin extends GameItem {
    public void action(Player p) {
        p.coins += 10;
        System.out.println("You found a coin! +10 coins");
    }
}

class Snake extends GameItem {
    public void action(Player p) {
        if (p.shield) {
            System.out.println("Your shield protected you from the snake!");
            p.shield = false;
        } else {
            p.health -= 20;
            if (p.health < 0) p.health = 0;
            System.out.println("A snake attacked! -20 health");
        }
    }
}

class Trap extends GameItem {
    public void action(Player p) {
        p.health -= 10;
        if (p.health < 0) p.health = 0;
        System.out.println("You fell into a trap! -10 health");
    }
}

class Key extends GameItem {
    public void action(Player p) {
        p.keys++;
        System.out.println("You found a key!");
    }
}

class Shield extends GameItem {
    public void action(Player p) {
        p.shield = true;
        System.out.println("You found a shield!");
    }
}

class HealthPotion extends GameItem {
    public void action(Player p) {
        p.health += 20;
        if (p.health > 100) p.health = 100;
        System.out.println("You found a health potion! +20 health");
    }
}

class Clue extends GameItem {
    public void action(Player p) {
        System.out.println("Hint: The treasure is at the bottom-right corner.");
    }
}

class Treasure extends GameItem {
    public void action(Player p) {
        if (p.keys > 0) {
            System.out.println("Congratulations! You found the treasure!");
        } else {
            System.out.println("The treasure is locked. Find a key first!");
        }
    }
}

class GameMap {
    GameItem[][] map = new GameItem[5][5];

    GameMap() {
        map[0][1] = new Coin();
        map[0][2] = new Snake();
        map[1][1] = new Trap();
        map[1][2] = new Key();
        map[2][1] = new Shield();
        map[2][2] = new Coin();
        map[3][1] = new HealthPotion();
        map[3][3] = new Clue();
        map[4][4] = new Treasure();
    }

    void display(Player p) {
        System.out.println("\nGAME MAP");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (p.row == i && p.col == j) {
                    System.out.print(" P ");
                } else if (map[i][j] != null) {
                    System.out.print(" ? ");
                } else {
                    System.out.print(" . ");
                }
            }
            System.out.println();
        }
    }
}

class GameManager {
    Player player;
    GameMap gameMap;

    GameManager(Player p, GameMap m) {
        player = p;
        gameMap = m;
    }

    void move(char direction) {
        int newRow = player.row;
        int newCol = player.col;

        if (direction == 'W') newRow--;
        else if (direction == 'S') newRow++;
        else if (direction == 'A') newCol--;
        else if (direction == 'D') newCol++;
        else {
            System.out.println("Invalid direction! Use W, A, S or D.");
            return;
        }

        if (newRow < 0 || newRow >= 5 || newCol < 0 || newCol >= 5) {
            System.out.println("You cannot move outside the map!");
            return;
        }

        player.row = newRow;
        player.col = newCol;

        GameItem item = gameMap.map[newRow][newCol];
        if (item != null) {
            item.action(player);
            if (!(item instanceof Treasure) || player.keys > 0) {
                gameMap.map[newRow][newCol] = null;
            }
        } else {
            System.out.println("Nothing found here.");
        }
    }

    boolean checkGameOver() {
        if (player.health <= 0) {
            System.out.println("\nGAME OVER! Your health reached zero.");
            return true;
        }
        return false;
    }

    boolean checkWin() {
        if (player.row == 4 && player.col == 4 && player.keys > 0) {
            System.out.println("\nTREASURE FOUND!");
            System.out.println("Total Coins: " + player.coins);
            System.out.println("Remaining Health: " + player.health);
            System.out.println("You are the Treasure Hunt Champion!");
            return true;
        }
        return false;
    }
}

public class Game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Player player = new Player();
        GameMap gameMap = new GameMap();
        GameManager manager = new GameManager(player, gameMap);

        System.out.println("==============================");
        System.out.println("   TREASURE HUNT ADVENTURE");
        System.out.println("==============================");
        System.out.println("Find the hidden treasure!");
        System.out.println("Collect a key and avoid danger.");

        boolean gameRunning = true;
        while (gameRunning) {
            gameMap.display(player);
            System.out.println("\nHealth: " + player.health);
            System.out.println("Coins: " + player.coins);
            System.out.println("Keys: " + player.keys);
            System.out.print("Enter move (W/A/S/D): ");

            char direction = sc.next().toUpperCase().charAt(0);
            manager.move(direction);

            if (manager.checkGameOver()) gameRunning = false;
            else if (manager.checkWin()) gameRunning = false;
        }
        sc.close();
    }
}
