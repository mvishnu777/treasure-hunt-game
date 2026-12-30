public class GameManager {
    private final Player player;
    private final GameMap map;
    private boolean playing;

    public GameManager(Player player, GameMap map) {
        this.player = player;
        this.map = map;
        playing = true;
    }

    public boolean isPlaying() { return playing; }

    public void endGame(boolean won) {
        playing = false;
        if (won) {
            System.out.println("========================================");
            System.out.println("TREASURE FOUND! YOU ARE THE CHAMPION!");
            player.displayStatus();
            System.out.println("========================================");
        }
    }

    public void movePlayer(char direction) {
        int newRow = player.getRow();
        int newColumn = player.getColumn();

        if (direction == 'W') newRow--;
        if (direction == 'S') newRow++;
        if (direction == 'A') newColumn--;
        if (direction == 'D') newColumn++;

        if (!map.isInside(newRow, newColumn)) {
            System.out.println("You cannot move outside the grid.");
            player.displayStatus();
            return;
        }

        player.setPosition(newRow, newColumn);
        map.markVisited(newRow, newColumn);
        GameItem item = map.getItem(newRow, newColumn);

        if (item == null) {
            System.out.println("This space is empty.");
        } else if (item instanceof Treasure && item.isUsed()) {
            System.out.println("The treasure spot is empty now.");
        } else if (!item.isUsed()) {
            item.activate(player, this);
            if (!(item instanceof Treasure) || !playing) {
                item.markUsed();
            }
        } else {
            System.out.println("You have already visited this item.");
        }

        if (player.getHealth() <= 0) {
            playing = false;
            System.out.println("Your health reached zero. Game over!");
        }
        player.displayStatus();
    }
}
