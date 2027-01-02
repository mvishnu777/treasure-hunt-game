class Trap extends GameItem {
    public void action(Player p) {
        p.health -= 10;
        if (p.health < 0) p.health = 0;
        System.out.println("You fell into a trap! -10 health");
    }
}
