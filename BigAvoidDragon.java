public class BigAvoidDragon extends AvoidDragon {

    //Location of image file to be drawn for a BigAvoidDragon
    public static final String BIG_AVOID_DRAGON_IMAGE_FILE = "game_assets/big_avoid_dragon.gif";
     //Dimensions of the BigAvoidDragon    
    public static final int BIG_AVOID_DRAGON_WIDTH = 170;
    public static final int BIG_AVOID_DRAGON_HEIGHT = 280;
    //Spawn frequency of the BigAvoidDragon as opposed to an AvoidDragon after 200 points have been scored
    public static final int BIG_AVOID_DRAGON_FREQ = 10;

    //health of the BigAvoidDragon
    public static final int STARTING_HP = 7;

    public static final int BIG_AVOID_DRAGON_DEFAULT_SCROLL_SPEED = 3;

    private int hp;
    private int scrollSpeed;

    public BigAvoidDragon(){
        this(0, 0);        
    }

    public BigAvoidDragon(int x, int y){
        super(x, y, BIG_AVOID_DRAGON_WIDTH, BIG_AVOID_DRAGON_HEIGHT, BIG_AVOID_DRAGON_IMAGE_FILE);
        this.hp = STARTING_HP; 
        this.scrollSpeed = BIG_AVOID_DRAGON_DEFAULT_SCROLL_SPEED;
    }

     //Retrieve the Dragon's current HP
     public int getHP(){
        return hp;
    }
    
    //Set the Dragon's HP to a specific value.
    //Returns an boolean indicating if Dragon still has HP remaining
    public boolean setHP(int newHP){
        this.hp = newHP;
        return (this.hp > 0);
    }
 
    //Set the Dragon's HP to a specific value.
    //Returns an boolean indicating if Dragon still has HP remaining
    public boolean modifyHP(int delta){
        this.hp += delta;
        return (this.hp > 0);
    }
    
    //Colliding with a BigAvoidDragon reduces player's HP by 3
    public int getDamage(){
        return -3;
    }

    public int getScrollSpeed(){
        return this.scrollSpeed;
    }
    
    //Sets the scroll speed to the argument amount
    public void setScrollSpeed(int newSpeed){
       this.scrollSpeed = newSpeed;
    }
    
    //Move the BigAvoidDragon left by its scroll speed
    public void scroll(){
       setX(getX() - this.scrollSpeed);
    }

    




}
