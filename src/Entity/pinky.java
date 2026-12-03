package Entity;

import java.awt.Color;
import java.awt.Graphics2D;

import javax.lang.model.util.Elements.Origin;

import Player.Player;

public class pinky extends Entity{

   public pinky(int posY, int posX, int width, int height){
        super(posX,posY,width,height);
        health = 1;

    }

     public void drawPink(Graphics2D g2d){
        g2d.setColor(Color.PINK);
        g2d.fillRect(posX,posY,width,height);

    }

    public void move(int speed){
        if (getOriginX()*40 < 20){
           posX += speed;
        }

        else  posX -= speed;
        

    }

    @Override
    public int updateInstructions(Graphics2D g2d) {
        drawPink(g2d);
        move(2);

        if (posX > 480 || posX < -40){health = 0;}

        return health;
    }

    @Override
    public void deathInstructions(Graphics2D g2d) {
        return;
    }
     
}
