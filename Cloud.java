public class Cloud extends Passive {
    
    //Location of image file to be drawn for a Cloud
    public static final String CLOUD_IMAGE_FILE = "game_assets/cloud.png";
    //Dimensions of the Cloud  
    public static final int CLOUD_WIDTH = 480;
    public static final int CLOUD_HEIGHT = 120;
    //Speed that the Cloud moves (in pixels) each time the game scrolls
    public static final int CLOUD_DEFAULT_SCROLL_SPEED = 7;

    public static final int CLOUD_MAX_TO_SPAWN = 2;
    public static final int CLOUD_SPAWN_INTERVAL = 100;
    

    public Cloud(){
        this(0, 0);        
    }
    
    public Cloud(int x, int y){
        super(x, y, CLOUD_WIDTH, CLOUD_HEIGHT, CLOUD_IMAGE_FILE, CLOUD_DEFAULT_SCROLL_SPEED);  
    }

    public Cloud(int x, int y, String imageFileName){
        super(x, y, CLOUD_WIDTH, CLOUD_HEIGHT, imageFileName, CLOUD_DEFAULT_SCROLL_SPEED);
    }
    
}
