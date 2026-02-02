package Blocks;

import Player.Avatar;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Ground extends Blocks {

    public Ground(int posX, int posY, int width, int height) {
        super(posX, posY, width, height);
       
    }

    @Override
    public Rectangle mainHitbox() {
        return new Rectangle(posX, posY, width, height);

    }

    @Override
    public void showHitbox(Graphics2D g2d, int posX, int posY) {
        g2d.clearRect(posX, posY, width, height);

    }

    @Override
    public void draw(Graphics2D g2d) {
        g2d.clearRect(posX, posY, width, height);
    }

    @Override
    public void whenColided(Avatar player) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'whenColided'");

    }

}
