public class Clue extends GameItem {
    @Override
    public void activate(Player player, GameManager manager) {
        System.out.println("Clue: The treasure is hidden in the bottom-right corner.");
    }

    @Override
    public String getSymbol() { return "?"; }
}
