package Player;
import Main.GamePanel;
import Maps.mapFuctions;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;

/*
 * this player class is the blueprint of a player
 * this has no ties to the entity class
 * what this class can do as of 1/12/26
 * 1. Draw sprite persenting itself
 * 2. Create a hitbox
 * 3. Create a render hitbox (if an entity or later "block" is inside-
 *    then it gets to interact with player) this is to save processing power.
 * 4. Display hitbox
 * 5. Update players movments (done by using KeyLogic)
 * 6. updates if keys are pressed or released (done by using KeyList)
 * 7. Can update players movments without keys
 * 8. getter and setters for it's position and size on screen
 * 9. decide if player jumps
 * 10. sets gravity for player
 * 11. gets if it's on the ground
 * 12. checks if it is tries to escape set bounds (useful for keeping player on screen)
 */
public abstract class Player {
    protected int posX;
    protected int posY;

    protected int worldX;
    protected int worldY;

    protected int displacementX;

    protected int width;
    protected int height;


    protected boolean posUp;
    protected boolean posDown;
    protected boolean posLeft;
    protected boolean posRight;
    protected boolean posSpace = false;
    protected boolean spaceLock = false;

    protected boolean onGround = false;
    final protected double gravity = 0.360d;
    final protected int jumpForce = -10;
    final protected int terminalVelocity = 16;
    final private int VELOCITYX = 4;
    protected double velocityY = 0;

    public Player(int posY, int posX, int width, int height){
        this.posY = posY;
        this.posX = posX;
        this.width = width;
        this.height = height;
        worldX = posX;
        displacementX = posX;

    }

    
    //please @override 
    //draws player
    public void drawPlayer(Graphics2D g2d){
        g2d.setColor(Color.WHITE);
        g2d.fillRect(posX, posY, width, height);

    }

    //creates player based on it's sprite 
    public abstract Rectangle mainHitbox();
    //reveals players hitbox
    public abstract void showHitbox(Graphics2D g2d);
    // creates the hitbox for what to interact with player
    public abstract Rectangle interactHitbox();

    // check if player intersected a tile 
    public boolean isSolid(int x, int y,mapFuctions map){
    double xIndex = ((x  + getWorldX() /*- getPosX()*/) / map.tileSizeX);
    double yIndex = ((y /*+  getWorldY() - getPosY()*/) / map.tileSizeY);

    int place;
    try {place = mapFuctions.grid[(int)yIndex][(int)xIndex];} 
    catch (Exception e) {place = 0;}
        return place == 1;

    }

    // detects if the player can move via points.
    public boolean canMove(int x, int y, int width, int height, mapFuctions map){
        //top left
        if(!isSolid(x,y,map)) 
            //bottom right
            if(!isSolid(x + width,y + height,map))
                //top right
                if(!isSolid(x + width,y,map))
                    //bottom left
                    if(!isSolid(x,y + height,map))
                        //bottom middle
                        if(!isSolid(x + (width/2),y + height,map))
                            return true;
                    

        return false;            

    }

    // updates the players movement
    public void UpdateMovement(mapFuctions map) {
        //detects if keys were pressed
        if(!posUp && !posDown && !posLeft && !posRight && !posSpace) return;

        float xSpeed = 0,ySpeed = 0;

        // movement of player
        for(int i = 0; i < VELOCITYX; i++){
            xSpeed = posLeft ? -1 : posRight ? 1 : xSpeed;
            if(posSpace && !spaceLock) jump(map);

            //updates movement if possible 
            if(canMove(posX + (int)xSpeed, posY -1, width, height,map)) { 
                //one screen code
                posX += xSpeed;

                //scrolling code
                //setWorldX(worldX += xSpeed);

            }

            //if(canMove(posX, posY + (int)ySpeed, width, height,map)) posY += ySpeed;
              
        }

    }

    //Checks what key is pressed
    public void keyPress(KeyEvent e){
        switch(e.getKeyCode()){
            case KeyEvent.VK_W -> posUp = true;
            case KeyEvent.VK_A -> posLeft = true;
            case KeyEvent.VK_S -> posDown = true;
            case KeyEvent.VK_D -> posRight = true;
            case KeyEvent.VK_SPACE -> posSpace = true;

        }

    }

    //Checks what key is released
    public void keyRelease(KeyEvent e){
        switch(e.getKeyCode()){
            case KeyEvent.VK_W -> posUp = false;
            case KeyEvent.VK_A -> posLeft = false;
            case KeyEvent.VK_S -> posDown = false;
            case KeyEvent.VK_D -> posRight = false;
            case KeyEvent.VK_SPACE -> {posSpace = false; spaceLock = false;}

        }

    }

    public abstract void moveLeft();
    public abstract void moveRight();
    public abstract void moveUp();
    public abstract void moveDown();
       

    //moves the player, modify's the size and gets velocity
    public int getPosX(){
        return (int) posX;

    }

    public int getPosY(){
        return (int) posY;

    }

    public int getWorldX(){
        return (int) worldX;

    }

    public int getWorldY(){
        return (int) worldY;

    }

    public int getDisplacementX(){
        return (int) displacementX;

    }

    public int getWidth(){
        return width;

    }

    public int getHeight(){
        return height;

    }

    public void setPosX(int value){
        posX = value;

    }

    public void setPosY(int value){
        posY = value;

    }

    public void setWorldX(int value){
        worldX = value;

    }

    public void setWorldY(int value){
        worldY = value;

    }

    public void setDisplacementX(int value){
        displacementX = value;

    }

    public void setWidth(int value){
         width = value;

    }

    public void setHeight(int value){
        height = value;

    }

    public int getAbsVelocity(){
         return VELOCITYX;

    }

    //sets whether it's on ground or not
    public void setOnGround(boolean value){
        onGround = value;

    }

    /*
     * when space lock is true, the player cannot jump when not pressing space 
     * (without causes a bug where pressing the jump button mid drop still registers after landing) 
     * checks if player is on ground
     * launches player to what jumpforce is and they are no longer on ground
     * 
     */
    public void jump(mapFuctions map) {
        spaceLock = true; onGround = false;
        //checks if player is on ground
        if(!canMove(posX, posY + (int)velocityY, width, height,map))velocityY = jumpForce; 

    }

      /*
     * if not on the ground then the velocityY (later added to players Y pos) increases by gravity
     * eventally velocityY is capped by it's terminal velocity
     * 
     */

    public void applyGravity(mapFuctions map){ 
        // sees if player is in fallfall
        if(canMove(posX , posY + (int)velocityY, width, height,map)){
            //adds gravity(0.375) to velocityY
            velocityY += gravity;

            //checks if velocityY is at terminal velocity
            if (velocityY > terminalVelocity) velocityY = terminalVelocity;

            // adds velocity to the players Y position
            posY += velocityY;

            // for Y scrolling
            //worldY += velocityY;

        }

        //checks if player bonks a wall
        else if (velocityY < 0) velocityY = 0.5;

        //checks if player hits ground 
        else velocityY = 0;  
        
    }

    //A big entity is put on screen to block the player form moving outside the screen
    public void playerBounds(GamePanel gp){

        // Left boundary (can't go past left edge)
        if (posX < 0) posX = (VELOCITYX/2);

        // Right boundary (can't go past right edge)
        if (posX + width > gp.getWidth()) posX = (VELOCITYX/2) + gp.getWidth() - width;
 
        // Top boundary (can't go past top edge)
        if (posY < 0) posY = (VELOCITYX/2);
        
        // Bottom boundary (can't go past bottom edge)
        if (posY + height > gp.getHeight()) {
            onGround = true;
            posY =  gp.getHeight() - height;
        
        } 

    }

}