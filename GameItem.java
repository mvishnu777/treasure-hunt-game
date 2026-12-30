public abstract class GameItem {
    private boolean used;

    public GameItem() {
        used = false;
    }

    public boolean isUsed() { return used; }

    public void markUsed() { used = true; }

    public abstract void activate(Player player, GameManager manager);

    public abstract String getSymbol();
}
