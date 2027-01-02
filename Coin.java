class Coin extends GameItem {
    public void action(Player p) {
        p.coins += 10;
        System.out.println("You found a coin! +10 coins");
    }
}
