public class Fireball extends Entity implements Consumable, Scrollable {

    //Location of image file to be drawn for an Fireball
    public static final String FIREBALL_IMAGE_FILE = "game_assets/fireball.gif";
    //Dimensions of the Fireball   
    public static final int FIREBALL_WIDTH = 23;
    public static final int FIREBALL_HEIGHT = 13;
    //Speed that the fireball moves each time the game scrolls
    public static final int FIREBALL_DEFAULT_SCROLL_SPEED = 10;


    private int scrollSpeed = FIREBALL_DEFAULT_SCROLL_SPEED;

        
    public Fireball(){
        this(0, 0);        
    }
    
    public Fireball(int x, int y){
        super(x, y, FIREBALL_WIDTH, FIREBALL_HEIGHT, FIREBALL_IMAGE_FILE);  
    }

    public Fireball(int x, int y, int width, int height, String imageName){
        super(x, y, width, height, imageName);
    }
    
    
    public int getScrollSpeed(){
        return this.scrollSpeed;
    }
    
    //Sets the scroll speed to the argument amount
    public void setScrollSpeed(int newSpeed){
       this.scrollSpeed = newSpeed;
    }
    
    //Move the Fireball right by the scroll speed
    public void scroll(){
        setX(getX() + this.scrollSpeed);
    }
    
    //Colliding with a Fireball does not affect the player's score
    public int getPoints(){
       return 0;
    }
    
    //Colliding with a Fireball reduces an Avoid's HP by 1
    public int getDamage(){
        return -1;
    }
    
}




