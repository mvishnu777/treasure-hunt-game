public class Player {
    private int row;
    private int column;
    private int health;
    private int coins;
    private int keys;
    private boolean hasShield;

    public Player() {
        row = 0;
        column = 0;
        health = 100;
        coins = 0;
        keys = 0;
        hasShield = false;
    }

    public int getRow() { return row; }
    public int getColumn() { return column; }
    public int getHealth() { return health; }
    public int getCoins() { return coins; }
    public int getKeys() { return keys; }
    public boolean hasShield() { return hasShield; }

    public void setPosition(int newRow, int newColumn) {
        row = newRow;
        column = newColumn;
    }

    public void addCoins(int amount) { coins += amount; }
    public void addKey() { keys++; }
    public void takeKey() { keys--; }
    public void giveShield() { hasShield = true; }
    public void useShield() { hasShield = false; }

    public void loseHealth(int amount) {
        health -= amount;
        if (health < 0) {
            health = 0;
        }
    }

    public void gainHealth(int amount) {
        health += amount;
        if (health > 100) {
            health = 100;
        }
    }

    public void displayStatus() {
        System.out.println("Position: (" + row + ", " + column + ")"
                + " | Health: " + health
                + " | Coins: " + coins
                + " | Keys: " + keys
                + " | Shield: " + (hasShield ? "Yes" : "No"));
    }
}
