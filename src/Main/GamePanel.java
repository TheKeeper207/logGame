package Main;
import Maps.mapFuctions;
import Player.Avatar;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Toolkit;
import java.awt.image.BufferStrategy;
import java.io.IOException;

public class GamePanel extends Canvas {
    public final Avatar player;
    private final int SCREEN_WIDTH = 454;
    private final int SCREEN_HEIGHT = 558;
    public int playerX = 100;
    public int playerY = 100;

    public boolean posUp;
    public boolean posDown;
    public boolean posLeft;
    public boolean posRight;
    public mapFuctions map;

    public GamePanel(Avatar player){
        this.player = player;
        map = new mapFuctions("src\\pictures\\yosakhMap.png",this);
        //src\pictures\demoWorld0.2.png
        //src\\pictures\\yosakhMap.png
        setSize(SCREEN_WIDTH, SCREEN_HEIGHT);

    }

    // init buffer
    private BufferStrategy bufferStrategy;

    //buffer system init
    public void initBufferStrat() {
        createBufferStrategy(3);
        bufferStrategy = getBufferStrategy();

    }

    //Update logic
    public void updateLogic() {
       player.UpdateMovement(map);
       player.playerBounds(this);
       player.applyGravity(map);

    }

    public int getScreenWidth(){
        return SCREEN_WIDTH;

    }

    public int getScreenHeight(){
        return SCREEN_HEIGHT;
    }

    // show graphics on screen
    public void render() {
        if (bufferStrategy == null) return;

        Graphics2D g2d = (Graphics2D) bufferStrategy.getDrawGraphics();

        g2d.setColor(Color.BLACK);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        //draws map     
        try {
            map.paint(g2d);
            map.handleEntities(g2d);
            }
        catch (IOException e) {}

        player.drawPlayer(g2d);

        g2d.dispose();
        bufferStrategy.show();
        // sync is important for reading the mouse (mouse is slower then keys actionwise)
        Toolkit.getDefaultToolkit().sync(); 

    }
    
}
