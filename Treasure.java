class Treasure extends GameItem {
    public void action(Player p) {
        if (p.keys > 0) {
            System.out.println("Congratulations! You found the treasure!");
        } else {
            System.out.println("The treasure is locked. Find a key first!");
        }
    }
}
