public class AvoidDragon extends Avoid{

     //Location of image file to be drawn for an AvoidDragon
    public static final String AVOID_DRAGON_IMAGE_FILE = "game_assets/avoid_dragon.gif";
     //Dimensions of the AvoidDragon    
    public static final int AVOID_DRAGON_WIDTH = 113;
    public static final int AVOID_DRAGON_HEIGHT = 133;

    //health of the AvoidDragon
    public static final int STARTING_HP = 3;
    private int hp;

    public AvoidDragon(){
        this(0, 0);        
    }

    public AvoidDragon(int x, int y){
        super(x, y, AVOID_DRAGON_WIDTH, AVOID_DRAGON_HEIGHT, AVOID_DRAGON_IMAGE_FILE);
        this.hp = STARTING_HP;  
    }

    public AvoidDragon(int x, int y, int width, int height, String imageName){
        super(x, y, width, height, imageName);
    }

    //Retrieve the AvoidDragon's current HP
    public int getHP(){
        return hp;
    }
    
    //Set the AvoidDragon's HP to a specific value.
    //Returns an boolean indicating if AvoidDragon still has HP remaining
    public boolean setHP(int newHP){
        this.hp = newHP;
        return (this.hp > 0);
    }
 
    //Set the AvoidDragon's HP to a specific value.
    //Returns an boolean indicating if the AvoidDragon still has HP remaining
    public boolean modifyHP(int delta){
        this.hp += delta;
        return (this.hp > 0);
    }    

    




}
