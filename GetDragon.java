public class GetDragon extends Get{

     //Location of image file to be drawn for a GetDragon
    public static final String GET_DRAGON_IMAGE_FILE = "game_assets/get_dragon.gif";
     //Dimensions of the Get  
    public static final int GET_DRAGON_WIDTH = 41;
    public static final int GET_DRAGON_HEIGHT = 50;

    public GetDragon(){
        this(0, 0);        
    }
    
    public GetDragon(int x, int y){
        super(x, y, GET_DRAGON_WIDTH, GET_DRAGON_HEIGHT, GET_DRAGON_IMAGE_FILE);  
    }

}
