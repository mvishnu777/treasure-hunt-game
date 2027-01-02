import java.util.Scanner;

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

            if (manager.checkGameOver()) {
                gameRunning = false;
            } else if (manager.checkWin()) {
                gameRunning = false;
            }
        }

        sc.close();
    }
}
