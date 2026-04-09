public class Knight extends Get{

    //Location of image file to be drawn for a Knight
    public static final String KNIGHT_IMAGE_FILE = "game_assets/knight.gif";
    //Dimensions of the Knight  
    public static final int KNIGHT_WIDTH = 66;
    public static final int KNIGHT_HEIGHT = 60;
    //Speed that the Knight moves (in pixels) each time the game scrolls
    public static final int KNIGHT_DEFAULT_SCROLL_SPEED = 2;
    public static final int KNIGHT_SPAWN_CHANCE = 1;

    //Spawn location offset in relation to the Hill a Knight spawns on
    public static final int KNIGHT_SPAWNX_OFFSET = 95;
    public static final int KNIGHT_SPAWNY_OFFSET = 70;


    private int scrollSpeed;

    
    public Knight(){
        this(0, 0);        
    }
    
    public Knight(int x, int y){
        super(x, y, KNIGHT_WIDTH, KNIGHT_HEIGHT, KNIGHT_IMAGE_FILE);  
        this.scrollSpeed = KNIGHT_DEFAULT_SCROLL_SPEED;
    }

    public int getScrollSpeed(){
        return this.scrollSpeed;
    }
    
    //Sets the scroll speed to the argument amount
    public void setScrollSpeed(int newSpeed){
       this.scrollSpeed = newSpeed;
    }
    
    //Move the Knight left by its scroll speed
    public void scroll(){
       setX(getX() - this.scrollSpeed);
    }

    public int getPoints(){
        return 0;
    }

    //Returns the number of fireballs the Knight gives the player once consumed
    public int getFireballs(){
        return 3;
    }


 


}
