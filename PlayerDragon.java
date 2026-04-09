public class PlayerDragon extends Player {

    //Location of image file to be drawn for a Player
    public static final String PLAYER_DRAGON_IMAGE_FILE = "game_assets/player_dragon.gif";
    //Dimensions of the Player
    public static final int PLAYER_DRAGON_WIDTH = 107;
    public static final int PLAYER_DRAGON_HEIGHT = 75;

    public static final int STARTING_FIREBALLS = 10;

    private int fireballs;

    public PlayerDragon(){
        this(0, 0);        
    }
     
    public PlayerDragon(int x, int y){
        super(x, y, PLAYER_DRAGON_WIDTH, PLAYER_DRAGON_HEIGHT, PLAYER_DRAGON_IMAGE_FILE);
        this.fireballs = STARTING_FIREBALLS;
    }
    //Retrieve the PlayerDragon's current Fireballs
    public int getFireballs(){
        return this.fireballs;
    }
    
    //Set the PlayerDragon's Fireballs to a specific value.
    //Returns an boolean indicating if Player still has Fireballs remaining
    public boolean setFireballs(int newFireballs){
        this.fireballs = newFireballs;
        return (this.fireballs > 0);
    }





}
