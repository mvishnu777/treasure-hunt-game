class GameMap {
    GameItem[][] map = new GameItem[5][5];

    GameMap() {
        map[0][1] = new Coin();
        map[0][2] = new Snake();
        map[1][1] = new Trap();
        map[1][2] = new Key();
        map[2][1] = new Shield();
        map[2][2] = new Coin();
        map[3][1] = new HealthPotion();
        map[3][3] = new Clue();
        map[4][4] = new Treasure();
    }

    void display(Player p) {
        System.out.println("\nGAME MAP");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (p.row == i && p.col == j) {
                    System.out.print(" P ");
                } else if (map[i][j] != null) {
                    System.out.print(" ? ");
                } else {
                    System.out.print(" . ");
                }
            }
            System.out.println();
        }
    }
}
