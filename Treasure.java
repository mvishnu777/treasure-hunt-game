public class Treasure extends GameItem {
    @Override
    public void activate(Player player, GameManager manager) {
        if (player.getKeys() > 0) {
            player.takeKey();
            System.out.println("You used a key and found the treasure. You win!");
            manager.endGame(true);
        } else {
            System.out.println("The treasure is locked. Find a key first!");
        }
    }

    @Override
    public String getSymbol() { return "D"; }
}
