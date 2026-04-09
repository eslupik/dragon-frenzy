import java.util.ArrayList;
import java.util.Collection;

public class SlupikGame extends ScrollingGame{

    public static final String BACKGROUND_FILE = "game_assets/sky_background.jpg";
    public static final int SCORE_TO_WIN = 500; //I am making my game a little harder...
    public static final String INTRO_SPLASH_FILE = "game_assets/dragon_splash.gif";
    
    public static final int MAX_NUMBER_SPAWN_ATTEMPTS = 10;


    public SlupikGame(){
        super();
    }
    
    public SlupikGame(int gameWidth, int gameHeight){
        super(gameWidth, gameHeight);
    }
    
    //Performs all of the initialization operations that need to be done before the game starts
    protected void pregame(){
        super.setBackgroundImage(BACKGROUND_FILE);
        player = new PlayerDragon(STARTING_PLAYER_X, STARTING_PLAYER_Y);
        displayList.add(player); 
        score = 0;
        super.setSplashImage(INTRO_SPLASH_FILE);
        super.setTitleText("Dragon Frenzy!");
    }

    //Called on each game tick
    protected void updateGame(){
        //scroll all scrollable Entities on the game board
        super.scrollEntities();   
        //Spawn new entities only at a certain interval
        if (super.getTicksElapsed() % SPAWN_INTERVAL == 0){
            this.spawnEntities();
        }
        if (super.getTicksElapsed() % Cloud.CLOUD_SPAWN_INTERVAL == 0){
            this.spawnCloud();
        }
        if (super.getTicksElapsed() % Hill.HILL_SPAWN_INTERVAL == 0){
            this.spawnHill();
        }
        //Update the title text on the top of the window
        super.setTitleText("HP: " + player.getHP() + ", Score: " + this.score + ", Fireballs: " + ((PlayerDragon)player).getFireballs());
        super.gcOffWindow();
        super.checkCollisions();
        this.checkFireballCollisions();
        this.checkFlashing();
        this.checkEvilFireballs();
    }

    protected Entity generateType(){
        int windowWidth = super.getWindowWidth();
        int roll = rand.nextInt(1, 101);
        Entity entity;
        if (roll <= RareGet.RARE_GET_FREQ){
            entity = new RareGetDragon(windowWidth, 0);
        }
        else if (roll <= (Avoid.AVOID_FREQ + RareGet.RARE_GET_FREQ)){
                if (super.score >= 200 && roll <= BigAvoidDragon.BIG_AVOID_DRAGON_FREQ + RareGet.RARE_GET_FREQ){
                    entity = new BigAvoidDragon(windowWidth, 0);
                }
                else{
                    entity = new AvoidDragon(windowWidth, 0);
                }
        }
        else{
            entity = new GetDragon(windowWidth, 0);
        }
        return entity;
    }

    private void spawnCloud(){
        int numberToSpawn = rand.nextInt(Cloud.CLOUD_MAX_TO_SPAWN + 1); //Randomly determines how many clouds to spawn (between zero and two)
        int windowWidth = super.getWindowWidth();
        for (int i = 0; i < numberToSpawn; i++){
            Entity cloud = new Cloud(windowWidth, 0);
            boolean isspawnable = this.adjustHeight(cloud); //Places the cloud at a height so that it does not overlap others being spawned
            if (isspawnable){
                displayList.add(cloud);
            }
        }
    }

    protected void spawnEntities(){
        int numberToSpawn = rand.nextInt(MAX_TO_SPAWN + 1); //Randomly determines how many entities to spawn (between zero and three)
        for (int i = 0; i < numberToSpawn; i++){
            Entity entity = this.generateType();
            boolean isspawnable = this.adjustHeight(entity); //Places the entity at a height so that it does not overlap others being spawned
            if (isspawnable){
                displayList.add(entity);
            }
        } 
    }

    protected boolean adjustHeight(Entity entity){
        int windowHeight = super.getWindowHeight();
        int height = entity.getHeight();
        int roll = rand.nextInt(0, windowHeight - height);
        entity.setY(roll);
        Collection<Entity> collisions = super.findCollisions(entity);
        if (entity instanceof Consumable){
            removeNotFlying(collisions);
        }
        else{
            removeConsumables(collisions);
        }
        int numberattempts = MAX_NUMBER_SPAWN_ATTEMPTS;
        while (collisions.size() != 0 && numberattempts > 0){
            roll = rand.nextInt(0, windowHeight - height);
            entity.setY(roll);
            collisions = super.findCollisions(entity);
            if (entity instanceof Consumable){
                removeNotFlying(collisions);
            }
            else{
                removeConsumables(collisions);
            }
            numberattempts--;
        }
        return (numberattempts > 0);
    }

    private void removeNotFlying(Collection<Entity> collisions){
        ArrayList<Entity> toRemove = new ArrayList<Entity>();
        for (Entity collision : collisions){
            if (collision instanceof Passive || collision instanceof Knight){
                toRemove.add(collision);
            }
        }
        collisions.removeAll(toRemove);
    }

    private void removeConsumables(Collection<Entity> collisions){
        ArrayList<Entity> toRemove = new ArrayList<Entity>();
        for (Entity collision : collisions){
            if (collision instanceof Consumable && !(collision instanceof Knight)){
                toRemove.add(collision);
            }
        }
        collisions.removeAll(toRemove);
        
    }


    protected void handlePlayerCollision(Consumable collidedWith){
        int points = collidedWith.getPoints();
        score += points;

        int damage = collidedWith.getDamage();
        int hp = player.getHP();
        boolean remaining = player.setHP(damage + hp);

        if (collidedWith instanceof Knight){
            int fireballs = ((PlayerDragon)player).getFireballs();
            int newBalls = ((Knight)collidedWith).getFireballs();
            ((PlayerDragon)player).setFireballs(fireballs + newBalls);
        }
        if (collidedWith instanceof AvoidDragon){
            if (remaining){
                player.setFlashing(true);
            }
        }
        toBeGC.add((Entity)collidedWith);
        
    }
        
        
    private void spawnHill(){
        int windowWidth = super.getWindowWidth();
        int windowHeight = super.getWindowHeight();
        Hill hill = new Hill(windowWidth, 0);
        hill.setY(windowHeight - hill.getHeight());
        displayList.add(0, hill);
        int roll = rand.nextInt(Knight.KNIGHT_SPAWN_CHANCE + 1);
        if (roll == Knight.KNIGHT_SPAWN_CHANCE){
            spawnKnight(hill);
        }
    }

    private void spawnKnight(Hill hill){
        int hillX = hill.getX();
        int hillY = hill.getY();
        Knight knight = new Knight(hillX + Knight.KNIGHT_SPAWNX_OFFSET, hillY + Knight.KNIGHT_SPAWNY_OFFSET);
        displayList.add(1, knight);

    }

    private void checkFireballCollisions(){
        for (Entity entity : displayList){
            if (entity instanceof Fireball){
                Collection<Entity> collisions = super.findCollisions(entity);
                for (Entity collision : collisions){
                    if (collision instanceof AvoidDragon){
                        this.handleAvoidCollision((AvoidDragon)collision, (Fireball)entity);
                    }
                }
            }  
        }
    }

    private void handleAvoidCollision(AvoidDragon avoidDragon, Fireball fireball){
        int damage = fireball.getDamage();
        int hp = avoidDragon.getHP();
        boolean remaining = avoidDragon.setHP(damage + hp);
        toBeGC.add((Entity)fireball);
        if (remaining){
            avoidDragon.setFlashing(true);
        }
        else{
            toBeGC.add((Entity)avoidDragon);
        }

    }

    private void checkFlashing(){
        for (Entity entity : displayList){
            if (entity.isFlashing()){
                flashEntity(entity);
            }
        }
    }

    private void flashEntity(Entity entity){
        int flashCounter = entity.getFlashCounter();
        if (flashCounter == 0 || flashCounter == Entity.SECOND_FLASH_COUNT){
            entity.setVisible(false);
        }
        else if (flashCounter == Entity.FIRST_FLASH_COUNT || flashCounter == Entity.THIRD_FLASH_COUNT){
            entity.setVisible(true);
        }
        

        if (flashCounter > Entity.THIRD_FLASH_COUNT){
            entity.setFlashCounter(0);
            entity.setFlashing(false);
        }
        else{
            entity.setFlashCounter(flashCounter + 1);
        }
    }

    protected void checkEvilFireballs(){
        ArrayList<Entity> bigDragons = new ArrayList<Entity>();
        for (Entity entity : displayList){
            if (entity instanceof BigAvoidDragon){
                bigDragons.add(entity);
            }
        }
        for (Entity bigDragon : bigDragons){
            if (super.getTicksElapsed() % EvilFireball.EVIL_FIREBALL_SPAWN_RATE == 0){
                shootEvilFireballs((BigAvoidDragon)bigDragon);
            }
        }  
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

    //Added the ability to shoot fireballs using the space bar
    protected void reactToKey(int key){
        super.reactToKey(key);
        if (key == SPACE_BAR){
            this.generateFireball((PlayerDragon)player);
        }

    }

    //Generates a fireball and sets its location at the mouth of the player dragon
    private void generateFireball(PlayerDragon player){
        int fireballs = player.getFireballs();
        if (fireballs > 0){
            Fireball fireball = new Fireball();
            fireball.setX(player.getX() + player.getWidth());
            fireball.setY(player.getY() + (player.getHeight()/2));
            displayList.add(fireball);
            player.setFireballs(fireballs - 1);
        }
    }

    //Generates a fireball and sets its location at the mouth of a designated BigAvoidDragon
    private void shootEvilFireballs(BigAvoidDragon entity){
        EvilFireball fireball = new EvilFireball();
        fireball.setX(entity.getX());
        fireball.setY(entity.getY() + (entity.getHeight()/2));
        displayList.add(fireball);
    }

}






