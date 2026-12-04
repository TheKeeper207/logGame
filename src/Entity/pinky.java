
package Entity;

import java.awt.Color;
import java.awt.Graphics2D;

// This is the pinky sub class -- not sure if i should leave major notes.

public class pinky extends Entity {

    //while not killable, it needs health while walking
    public pinky(int posY, int posX, int width, int height) {
        super(posY, posX, width, height);
        health = 1;
    }

    // draws itself
    public void drawPink(Graphics2D g2d) {

        g2d.setColor(Color.PINK);

        g2d.fillRect(posX, posY, width, height);
    }

    // simple move command thats screen dependent
    public void move(int speed) {

        if (getOriginX() * 40 < 20) {

            posX += speed;
        }
        else {
            posX -= speed;
        }
    }

    @Override
    public int updateInstructions(Graphics2D g2d) {
        // will draw itself while moving, if it reaches end of screen, it "dies".
        drawPink(g2d);

        move(2);

        if (posX > 480 || posX < -40) {
            health = 0;
        }

        return health;
    }

    @Override
    public void deathInstructions(Graphics2D g2d) {

        // tells the spawner that Pinky has died if linked
        notifySpawner();
    }
}