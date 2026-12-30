public class HealthPotion extends GameItem {
    @Override
    public void activate(Player player, GameManager manager) {
        player.gainHealth(20);
        System.out.println("You found a health potion. Health is now " + player.getHealth() + ".");
    }

    @Override
    public String getSymbol() { return "P"; }
}
