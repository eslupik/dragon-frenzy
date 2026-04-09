public class EvilFireball extends Avoid {

    //Location of image file to be drawn for an EvilFireball
    public static final String EVIL_FIREBALL_IMAGE_FILE = "game_assets/evil_fireball.gif";
    //Dimensions of the Fireball   
    public static final int EVIL_FIREBALL_WIDTH = 23;
    public static final int EVIL_FIREBALL_HEIGHT = 13;

    public static final int EVIL_FIREBALL_SPAWN_RATE = 15;

    private int scrollSpeed = 10;

        
    public EvilFireball(){
        this(0, 0);        
    }
    
    public EvilFireball(int x, int y){
        super(x, y, EVIL_FIREBALL_WIDTH, EVIL_FIREBALL_HEIGHT, EVIL_FIREBALL_IMAGE_FILE);  
    }

    public int getScrollSpeed(){
        return this.scrollSpeed;
    }
    
    //Sets the scroll speed to the argument amount
    public void setScrollSpeed(int newSpeed){
       this.scrollSpeed = newSpeed;
    }
    
    //Move the Fireball left by the scroll speed
    public void scroll(){
        setX(getX() - this.scrollSpeed);
    }



}
