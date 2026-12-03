package Entity;

import java.awt.Color;
import java.awt.Graphics2D;

public abstract class Entity {

    protected int posX;
    protected int posY;
    protected int originX;
    protected int originY;
    protected int width;
    protected int height;
    protected int health;

    public Entity(int posY, int posX, int width, int height){
        this.posY = posY;
        this.posX = posX;
        this.width = width;
        this.height = height;
        originY = posX/40;
        originX = posY/40;


    }

    public void drawEntity(Graphics2D g2d){
        g2d.setColor(Color.WHITE);
        g2d.fillRect(posX, posY, width, height);

    }

    public int getHealth(){
        return health;
    }

    public int getPosX(){
        return  posX;

    }

    public int getPosY(){
        return  posY;

    }

    public int getWidth(){
        return width;

    }

    public int getHeight(){
        return height;

    }

    public int getOriginX(){
        return originY;
    }

    public int getOriginY(){
        return originX;
    }

    public abstract int updateInstructions(Graphics2D g2d);

    public abstract void deathInstructions(Graphics2D g2d);

}