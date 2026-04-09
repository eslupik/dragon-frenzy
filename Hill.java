public class Hill extends Passive{

    //Location of image file to be drawn for a Hill
    public static final String HILL_IMAGE_FILE = "game_assets/hill.png";
    //Dimensions of the Hill  
    public static final int HILL_WIDTH = 460;
    public static final int HILL_HEIGHT = 208;
    //Speed that the Hill moves (in pixels) each time the game scrolls
    public static final int HILL_DEFAULT_SCROLL_SPEED = 2;

    public static final int HILL_MAX_TO_SPAWN = 1;
    public static final int HILL_SPAWN_INTERVAL = 1000;
    

    public Hill(){
        this(0, 0);        
    }
    
    public Hill(int x, int y){
        super(x, y, HILL_WIDTH, HILL_HEIGHT, HILL_IMAGE_FILE, HILL_DEFAULT_SCROLL_SPEED);  
    }

    public Hill(int x, int y, String imageFileName){
        super(x, y, HILL_WIDTH, HILL_HEIGHT, imageFileName, HILL_DEFAULT_SCROLL_SPEED);
    }
    

}
