public class Key extends GameItem {
    @Override
    public void activate(Player player, GameManager manager) {
        player.addKey();
        System.out.println("You found a key!");
    }

    @Override
    public String getSymbol() { return "K"; }
}
