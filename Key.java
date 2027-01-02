class Key extends GameItem {
    public void action(Player p) {
        p.keys++;
        System.out.println("You found a key!");
    }
}
