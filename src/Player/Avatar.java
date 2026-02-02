package Player;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Avatar extends Player {
    public Avatar(int posY, int posX, int width, int height){
        super(posY,posX,width,height);
        setWorldX( 40);

    }

    @Override
    public void drawPlayer(Graphics2D g2d){
        g2d.setColor(Color.RED);
        g2d.fillRect(getPosX(), getPosY(), getWidth(), getHeight());

    }

    @Override
    public Rectangle mainHitbox() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'mainHitbox'");
    }

    @Override
    public void showHitbox(Graphics2D g2d) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'showHitbox'");
    }

    @Override
    public Rectangle interactHitbox() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'interactHitbox'");
    }

    @Override
    public void moveLeft() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'moveLeft'");
    }

    @Override
    public void moveRight() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'moveRight'");
    }

    @Override
    public void moveUp() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'moveUp'");
    }

    @Override
    public void moveDown() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'moveDown'");
    }

}
