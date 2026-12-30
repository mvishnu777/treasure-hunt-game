public class Trap extends GameItem {
    @Override
    public void activate(Player player, GameManager manager) {
        player.loseHealth(10);
        System.out.println("You stepped in a trap! You lost 10 health.");
    }

    @Override
    public String getSymbol() { return "T"; }
}
