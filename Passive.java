public abstract class Passive extends Entity implements Scrollable {
    //A passive entity scrolls through the game but does not affect the player in any way (is not consumable)

    private int scrollSpeed;

    public Passive(int x, int y, int width, int height, String imageName, int scrollSpeed){
        super(x, y, width, height, imageName);
        this.scrollSpeed = scrollSpeed;
    }
    
    public int getScrollSpeed(){
        return this.scrollSpeed;
    }
    
    //Sets the scroll speed to the argument amount
    public void setScrollSpeed(int newSpeed){
       this.scrollSpeed = newSpeed;
    }
    
    //Move the Passive left by its scroll speed
    public void scroll(){
       setX(getX() - this.scrollSpeed);
    }

}

