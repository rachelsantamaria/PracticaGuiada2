public class EnemySystem {
    private GameConfig config;
    public EnemySystem() {
        this.config = GameConfig.getInstance();
    }

    public void showEnemyConfig(){
        System.out.println("The enemy speed is: "+config.getEnemySpeed());;
    }
}
