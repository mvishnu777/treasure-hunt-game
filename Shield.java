public class Shield extends GameItem {
    @Override
    public void activate(Player player, GameManager manager) {
        player.giveShield();
        System.out.println("You found a shield. It will block one snake attack.");
    }

    @Override
    public String getSymbol() { return "H"; }
}
