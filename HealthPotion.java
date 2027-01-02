class HealthPotion extends GameItem {
    public void action(Player p) {
        p.health += 20;
        if (p.health > 100) p.health = 100;
        System.out.println("You found a health potion! +20 health");
    }
}
