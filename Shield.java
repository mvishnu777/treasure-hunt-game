class Shield extends GameItem {
    public void action(Player p) {
        p.shield = true;
        System.out.println("You found a shield!");
    }
}
