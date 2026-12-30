public class Snake extends GameItem {
    @Override
    public void activate(Player player, GameManager manager) {
        if (player.hasShield()) {
            player.useShield();
            System.out.println("A snake attacked, but your shield protected you!");
        } else {
            player.loseHealth(20);
            System.out.println("A snake attacked! You lost 20 health.");
        }
    }

    @Override
    public String getSymbol() { return "S"; }
}
