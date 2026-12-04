
package Entity;

import java.awt.Color;
import java.awt.Graphics2D;

/*
*this is the back bone of all entity's like the trees and pinkies. It is the blueprint of the creation,
*design, actions and weither if it's a sub entity or main.
*
*This class can do as of 12/04/2026
*
*1. dictate if it's a spawner or not.
*2. draw itself
*3. getters and setters for it's attrbutes
*4. notifiy spawner that it died
*5 switch itself to being dead
*6 instructions for it's behaviors -- varies by entity.
*7 instructions upon death -- varies by entity.
*
*/

public abstract class Entity {

    // spawner exclusive actions
    protected Spawner spawner;
    protected boolean entityAlive = true;

    // pos and original pos-- for id's for entitys 
    protected int posX;
    protected int posY;
    protected int originX;
    protected int originY;

    // size of entity
    protected int width;
    protected int height;

    // lifeforce
    protected int health;

    // camera position
    protected int cameraX;
    protected int cameraY;

    public Entity(int posY, int posX, int width, int height) {
        // init being
        this.posY = posY;
        this.posX = posX;
        this.width = width;
        this.height = height;
        originX = posX / 40;
        originY = posY / 40;
    }

    // only use if the entity is a sub entity.
    public void setSpawner(Spawner spawner) {
        this.spawner = spawner;
    }

    //draw to life
    public void drawEntity(Graphics2D g2d) {
    g2d.setColor(Color.WHITE);
    g2d.fillRect(posX - cameraX,posY - cameraY,width,height);
    
}

    // getters
    public int getHealth() {
        return health;
    }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getOriginX() {
        return originX;
    }

    public int getOriginY() {
        return originY;
    }

    // tells the spawner that its entity has died
    public void notifySpawner() {
        if (spawner != null) {
            spawner.entityDied(this);
        }
    }

    public void entityDied() {
        entityAlive = false;
    }

// updates camera position
public void setCameraPosition(int x, int y) {
    cameraX = x;
    cameraY = y;
}

    // these could be anything since it's the entity's script.
    public abstract int updateInstructions(Graphics2D g2d);

    public abstract void deathInstructions(Graphics2D g2d);
}
