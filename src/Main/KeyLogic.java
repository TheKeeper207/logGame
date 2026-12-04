package Main;
import Player.Avatar;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/*
*This class takes the inputs of your keys and put them into actions on the screen
* Heres what it can do as of 12/03/2026
*1. get inputs of player
*
*/

public class KeyLogic implements KeyListener{
    //private final GamePanel gp;
    private final Avatar player;

    public KeyLogic(Avatar player){
        this.player = player;

    }

    @Override
    public void keyTyped(KeyEvent e) {
       
    }

    //wanted to keep player inputs in the subclass as basic movements.
    @Override
    public void keyPressed(KeyEvent e) {
       player.keyPress(e);

    }

    @Override
    public void keyReleased(KeyEvent e) {
       player.keyRelease(e);

    }

}