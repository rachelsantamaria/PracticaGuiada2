public class PlayerSystem {
    private GameConfig config;

    public PlayerSystem() {
       this.config = GameConfig.getInstance();
    }

    public void showPlayerConfig(){
        System.out.println("The player has " + config.getLives() + " lives");
    }

    
}
