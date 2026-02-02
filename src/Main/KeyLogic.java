package Main;
import Player.Avatar;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyLogic implements KeyListener{
    //private final GamePanel gp;
    private final Avatar player;

    public KeyLogic(Avatar player){
        this.player = player;

    }

    @Override
    public void keyTyped(KeyEvent e) {
       
    }

    @Override
    public void keyPressed(KeyEvent e) {
       player.keyPress(e);

    }

    @Override
    public void keyReleased(KeyEvent e) {
       player.keyRelease(e);

    }

}