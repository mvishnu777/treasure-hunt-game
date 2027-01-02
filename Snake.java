class Snake extends GameItem {
    public void action(Player p) {
        if (p.shield) {
            System.out.println("Your shield protected you from the snake!");
            p.shield = false;
        } else {
            p.health -= 20;
            if (p.health < 0) p.health = 0;
            System.out.println("A snake attacked! -20 health");
        }
    }
}
