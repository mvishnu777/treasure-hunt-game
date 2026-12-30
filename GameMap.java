import java.util.Random;

public class GameMap {
    private static final int SIZE = 5;
    private final GameItem[][] items;
    private final boolean[][] visited;

    public GameMap() {
        items = new GameItem[SIZE][SIZE];
        visited = new boolean[SIZE][SIZE];
        makeMap();
    }

    private void makeMap() {
        Random random = new Random();
        GameItem[] possibleItems = {
            new Coin(), new Coin(), new Coin(), new Coin(),
            new Snake(), new Snake(), new Trap(), new Trap(),
            new Key(), new HealthPotion(), new Shield(), new Clue()
        };

        for (GameItem item : possibleItems) {
            int row;
            int column;
            do {
                row = random.nextInt(SIZE);
                column = random.nextInt(SIZE);
            } while ((row == 0 && column == 0) || (row == 4 && column == 4)
                    || items[row][column] != null);
            items[row][column] = item;
        }

        items[4][4] = new Treasure();
    }

    public boolean isInside(int row, int column) {
        return row >= 0 && row < SIZE && column >= 0 && column < SIZE;
    }

    public GameItem getItem(int row, int column) {
        return items[row][column];
    }

    public void markVisited(int row, int column) {
        visited[row][column] = true;
    }

    public void display(Player player) {
        System.out.println("\nGAME MAP (P = you, ? = hidden, . = empty)");
        System.out.print("   ");
        for (int column = 0; column < SIZE; column++) {
            System.out.print(column + " ");
        }
        System.out.println();

        for (int row = 0; row < SIZE; row++) {
            System.out.print(row + "  ");
            for (int column = 0; column < SIZE; column++) {
                if (player.getRow() == row && player.getColumn() == column) {
                    System.out.print("P ");
                } else if (!visited[row][column]) {
                    System.out.print("? ");
                } else if (items[row][column] != null && !items[row][column].isUsed()) {
                    System.out.print(items[row][column].getSymbol() + " ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }
}
