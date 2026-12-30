public class Coin extends GameItem {
    @Override
    public void activate(Player player, GameManager manager) {
        player.addCoins(10);
        System.out.println("You found a coin! Coins collected: " + player.getCoins());
    }

    @Override
    public String getSymbol() { return "C"; }
}
