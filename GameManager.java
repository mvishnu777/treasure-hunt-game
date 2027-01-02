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
