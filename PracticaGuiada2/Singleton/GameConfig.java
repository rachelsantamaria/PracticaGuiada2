public class GameConfig {
    private static GameConfig instance;
    private String difficulty;
    private int lives;
    private double enemySpeed;

    private GameConfig(){
        this.difficulty = "Easy";
        this.lives = 5;
        this.enemySpeed = 3;
    }

    public String getDifficulty() {
        return difficulty;
    }
    public double getEnemySpeed() {
        return enemySpeed;
    }
    public int getLives() {
        return lives;
    }
    public static GameConfig getInstance() {
        if (instance == null) {
            instance = new GameConfig();
        }
        return instance;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
    public void setEnemySpeed(double enemySpeed) {
        this.enemySpeed = enemySpeed;
    }
    public static void setInstance(GameConfig instance) {
        GameConfig.instance = instance;
    }
    public void setLives(int lives) {
        this.lives = lives;
    }

    public void showConfig(){
       System.out.println("Difficulty: " + difficulty);
       System.out.println("Lives: " + lives);
       System.out.println("Enemy speed: " + enemySpeed);
    }
}
