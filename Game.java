import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GameMap map = new GameMap();
        Player player = new Player();
        GameManager manager = new GameManager(player, map);

        System.out.println("========================================");
        System.out.println("       TREASURE HUNT ADVENTURE");
        System.out.println("========================================");
        System.out.println("Welcome, Adventurer!");
        System.out.println("Find the key and reach the treasure.");
        System.out.println("Collect coins and avoid snakes and traps.\n");

        while (manager.isPlaying()) {
            map.display(player);
            player.displayStatus();
            System.out.print("Enter your move (W/A/S/D, Q to quit): ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.equals("Q")) {
                System.out.println("You left the adventure. Thanks for playing!");
                break;
            }

            if (input.length() != 1 || !"WASD".contains(input)) {
                System.out.println("Please enter W, A, S, or D.\n");
                continue;
            }

            manager.movePlayer(input.charAt(0));
        }

        scanner.close();
    }
}
