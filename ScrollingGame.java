import java.awt.*;
import java.awt.event.*;
import java.util.*;

//A Simple version of the scrolling game, featuring Avoids, Gets, and RareGets
//Players must reach a score threshold to win
//If player runs out of HP (via too many Avoid collisions) they lose
public class ScrollingGame extends GameEngine {
    
    
    //Starting Player coordinates
    protected static final int STARTING_PLAYER_X = 0;
    protected static final int STARTING_PLAYER_Y = 100;
    
    //Score needed to win the game
    protected static final int SCORE_TO_WIN = 300;
    
    //Maximum that the game speed can be increased to
    //(a percentage, ex: a value of 300 = 300% speed, or 3x regular speed)
    protected static final int MAX_GAME_SPEED = 300;
    protected static final int MIN_GAME_SPEED = 1;
    //Interval that the speed changes when pressing speed up/down keys
    protected static final int SPEED_CHANGE_INTERVAL = 20;    
    
    public static final String INTRO_SPLASH_FILE = "game_assets/splash.gif";        
    //Key pressed to advance past the splash screen
    public static final int ADVANCE_SPLASH_KEY = KeyEvent.VK_ENTER;
    
    //Interval that Entities get spawned in the game window
    //ie: once every how many ticks does the game attempt to spawn new Entities
    protected static final int SPAWN_INTERVAL = 45;
    protected static final int MAX_TO_SPAWN = 3;

    

    
    //A Random object for all your random number generation needs!
    public static final Random rand = new Random();
    
    //Player's current score
    protected int score;
    
    
    //Stores a reference to game's Player object for quick reference
    //(This Player will also be in the displayList)
    protected Player player;

    //Boolean determining if the player won the game
    protected boolean isWinner = false;
    
    
    public ScrollingGame(){
        super();
    }
    
    public ScrollingGame(int gameWidth, int gameHeight){
        super(gameWidth, gameHeight);
    }
    
    
    //Performs all of the initialization operations that need to be done before the game starts
    protected void pregame(){
        super.setBackgroundColor(Color.BLACK);
        player = new Player(STARTING_PLAYER_X, STARTING_PLAYER_Y);
        displayList.add(player); 
        score = 0;
        super.setSplashImage(INTRO_SPLASH_FILE);
        super.setTitleText("Super Scrolling Game!");
    }
    
    //Called on each game tick
    protected void updateGame(){
        //scroll all scrollable Entities on the game board
        this.scrollEntities();   
        //Spawn new entities only at a certain interval
        if (super.getTicksElapsed() % SPAWN_INTERVAL == 0){
            this.spawnEntities();
        }
        //Update the title text on the top of the window
        super.setTitleText("HP: " + player.getHP() + ", Score: " + this.score);
        this.gcOffWindow();
        this.checkCollisions();
    }
    
    
    //Scroll all scrollable entities per their respective scroll speeds
    protected void scrollEntities(){
        for (Entity entity : displayList){
            if (entity instanceof Scrollable){
                ((Scrollable)entity).scroll();
            }
        }
    }

    //Garbage collects entities that have scrolled past the game window
    protected void gcOffWindow(){
        for (Entity entity : displayList){
            if (entity.getX() < (0 - entity.getWidth())){
                toBeGC.add(entity);
            }
        }
    }
    
    //Determines if the player has collided with any entity and handles the collision(s) accordingly
    protected void checkCollisions(){
        Collection<Entity> collisions = super.findCollisions(player);
        for (Entity collision : collisions){
            if (collision instanceof Consumable)
            this.handlePlayerCollision((Consumable)collision);
        }
    }

    //Called whenever it has been determined that the Player collided with a consumable
    protected void handlePlayerCollision(Consumable collidedWith){
        int points = collidedWith.getPoints();
        score += points;

        int damage = collidedWith.getDamage();
        int hp = player.getHP();
        player.setHP(damage + hp);

        toBeGC.add((Entity)collidedWith);

    }
    
    
    //Spawn new Entities on the right edge of the game board
    protected void spawnEntities(){
        int numberToSpawn = rand.nextInt(MAX_TO_SPAWN + 1); //Randomly determines how many entities to spawn (between zero and three)
        for (int i = 0; i < numberToSpawn; i++){
            Entity entity = this.generateType();
            this.adjustHeight(entity); //Places the entity at a height so that it does not overlap others being spawned
            displayList.add(entity);
            
        }
        
   }
    //Determines a randomized spawn height for the Entity that does not overlap another Entity
    protected boolean adjustHeight(Entity entity){
        int windowHeight = super.getWindowHeight();
        int height = entity.getHeight();
        int roll = rand.nextInt(0, windowHeight - height);
        entity.setY(roll);
        Collection<Entity> collisions = super.findCollisions(entity);

        while (collisions.size() != 0){
            roll = rand.nextInt(0, windowHeight - height);
            entity.setY(roll);
            collisions = super.findCollisions(entity);
        }
        return true;
    }

    //Generates Avoids, Gets, and RareGets depending on their frequencies
    protected Entity generateType(){
        int windowWidth = super.getWindowWidth();
        int roll = rand.nextInt(1, 101);
        Entity entity;
        if (roll <= RareGet.RARE_GET_FREQ){
            entity = new RareGet(windowWidth, 0);
        }
        else if (roll <= (Avoid.AVOID_FREQ + RareGet.RARE_GET_FREQ)){
                entity = new Avoid(windowWidth, 0);
        }
        else{
                entity = new Get(windowWidth, 0);
        }
        return entity;
    }


    
    
    //Called once the game is over, performs any end-of-game operations
    protected void postgame(){
        String endMessage;
        if (isWinner){
            endMessage = "You won :)";
        }
        else{
            endMessage = "You lost :(";
        }

        super.setTitleText("GAME OVER - " + endMessage);
    }

    
    
    //Determines if the game is over or not
    //Game can be over due to either a win or lose state
    protected boolean isGameOver(){
        if (score >= SCORE_TO_WIN){
            isWinner = true;
            return true;
        }
        else if (player.getHP() <= 0){
            return true;
        }
       return false;
    }
    
    //Reacts to a single key press on the keyboard
    protected void reactToKey(int key){
        for (int movementKey : MOVEMENT_KEYS){
            if (movementKey == key){
                this.moveAvatar(movementKey);
            }
        }

        if (key == KEY_PAUSE_GAME){
            this.pauseGame();
        }

        if (key == SPEED_UP_KEY || key == SPEED_DOWN_KEY){
            this.adjustSpeed(key);
        }

        
        //if a splash screen is up, only react to the advance splash key
        if (getSplashImage() != null){
            if (key == ADVANCE_SPLASH_KEY)
                super.setSplashImage(null);
            return;
        }
  }    

    private void moveAvatar(int movementKey){
        if (isPaused){
            return;
        }
        int movementSpeed = player.getMovementSpeed();
        int playerX = player.getX();
        int playerY = player.getY();
        int windowHeight = this.getWindowHeight();
        int windowWidth = this.getWindowWidth();

        if (movementKey == UP_KEY && playerY > 0 ){
            player.setY(playerY - movementSpeed);
        }
        else if (movementKey == DOWN_KEY && (playerY + Player.PLAYER_HEIGHT)  < windowHeight){
            player.setY(playerY + movementSpeed);
        }
        else if (movementKey == LEFT_KEY && playerX > 0){
            player.setX(playerX - movementSpeed);
        }
        else if (movementKey == RIGHT_KEY && (playerX + Player.PLAYER_WIDTH) < windowWidth) {
            player.setX(playerX + movementSpeed);
        }
    }

    private void adjustSpeed(int key){
        int gameSpeed = getGameSpeed();
            if (key == SPEED_UP_KEY && gameSpeed <= MAX_GAME_SPEED - SPEED_CHANGE_INTERVAL){
                this.setGameSpeed(gameSpeed + SPEED_CHANGE_INTERVAL);
            }
            else if (key == SPEED_DOWN_KEY && gameSpeed >= MIN_GAME_SPEED + SPEED_CHANGE_INTERVAL){
                this.setGameSpeed(gameSpeed - SPEED_CHANGE_INTERVAL);
            }
        }
        
    private void pauseGame(){
        if (!isPaused){
            isPaused = true;
        }
        else{
            isPaused = false;
        }
    }
    
    
    //Handles reacting to a single mouse click in the game window
    protected MouseEvent reactToMouseClick(MouseEvent click){
       
        //Mouse functionality is not used at all in the Simple game...
        //you may want to override this function for a CreativeGame feature though!

        return click;//returns the mouse event for any child classes overriding this method
    }    
        
}
