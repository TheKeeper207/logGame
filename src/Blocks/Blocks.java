package Blocks;

import Player.Avatar;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public abstract class Blocks{
    protected int posX;
    protected int posY;
    protected  int width;
    protected  int height;

    public Blocks(int posX, int posY, int width, int height){
        this.posX = posX;
        this.posY = posY;
        this.width = width;
        this.height = height;
     
    }

    public abstract Rectangle mainHitbox();
    public abstract void showHitbox(Graphics2D g2d, int posX, int posY);
    public abstract void draw(Graphics2D g2D);
    
    //used if collsion occurs 
    public abstract void whenColided(Avatar player);
    
    //  getters and setters things about the entity
    public int getPosX(){
        return posX;

    }

    public int getPosY(){
        return posY;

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

    public void setWidth(int value){
         width = value;

    }

    public void setHeight(int value){
        height = value;

    }
    
}
