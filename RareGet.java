//A RareGet is a rare kind of Get that spawns more infrequently than the regular Get
//When consumed, RareGets restores the Player's HP in addition to awarding points
//Otherwise, behaves the same as a regular Get
public class RareGet extends Get{
    
    //Location of image file to be drawn for a RareGet
    public static final String RARE_GET_IMAGE_FILE = "game_assets/rare_get.gif";

    public static final double RARE_GET_FREQ = 15;


    public RareGet(){
        this(0, 0);        
    }
    
    public RareGet(int x, int y){
        super(x, y, RARE_GET_IMAGE_FILE);  
    }

    public RareGet(int x, int y, String imageFileName){
        super(x, y, GET_WIDTH, GET_HEIGHT, imageFileName);
    }
    public RareGet(int x, int y, int width, int height, String imageName){
        super(x, y, width, height, imageName);
    }




    
    //I'm missing something here...
    //What's special about RareGets?
    public int getDamage(){
        return 1;
    }
   
}
