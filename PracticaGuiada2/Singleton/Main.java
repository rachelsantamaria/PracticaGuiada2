public class Main {
    public static void main(String[] args) {
        PlayerSystem player = new PlayerSystem();
        EnemySystem enemy = new EnemySystem();

        player.showPlayerConfig();
        enemy.showEnemyConfig();
        GameConfig.getInstance().setLives(4);
        player.showPlayerConfig();
        GameConfig.getInstance().setEnemySpeed(5);
        enemy.showEnemyConfig();
    }
}
