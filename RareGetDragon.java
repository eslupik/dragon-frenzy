public class RareGetDragon extends RareGet {

     //Location of image file to be drawn for a RareGetDragon
    public static final String RARE_GET_DRAGON_IMAGE_FILE = "game_assets/rare_get_dragon.gif";
    //Dimensions of the RareGetDragon
    public static final int RARE_GET_DRAGON_WIDTH = GetDragon.GET_DRAGON_WIDTH;
    public static final int RARE_GET_DRAGON_HEIGHT = GetDragon.GET_DRAGON_HEIGHT;

    public RareGetDragon(){
        this(0, 0);        
    }
     
    public RareGetDragon(int x, int y){
        super(x, y, RARE_GET_DRAGON_WIDTH, RARE_GET_DRAGON_HEIGHT, RARE_GET_DRAGON_IMAGE_FILE);  
    }

    
 


}
