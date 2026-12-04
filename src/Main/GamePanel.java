
package Main;

import Maps.mapFuctions;
import Player.Avatar;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.Toolkit;
import java.awt.image.BufferStrategy;
import java.io.IOException;
import java.util.Random;

/*
*This class is whats responsable for bring all the drawed elements together on the screen,
*and has the functions that updates them, Finally it displays the debug menu that will be toggable later
*
*It can do the following as of 12/04/26
*
*1. sets the map and game size 
*2. sets up buffer strat with the things rendered in order.
*3. draws the debug screen
*4. math used for the debug screen
*
*/

public class GamePanel extends Canvas {

    // establishes player object
    public final Avatar player;

    //debug toggle
    private static final boolean DEBUG = true;

    // debug variables 
    private long lastFrameTime = System.nanoTime();
    private double frameTimeMs = 0;
    final private Random rand = new Random();
    private int lastFrameUpdate;

    // screen size settings
    private final int SCREEN_WIDTH = 440;
    private final int SCREEN_HEIGHT = 525;

    // player variables
    public int playerX = 100;
    public int playerY = 100;
    public boolean posUp;
    public boolean posDown;
    public boolean posLeft;
    public boolean posRight;

    //  map function
    public mapFuctions map;

    // for now generates the playfield file that mapfunctions needs
    public GamePanel(Avatar player) {
        this.player = player;

        map = new mapFuctions("src\\pictures\\yosakhMap.png", this);

        /*demoworld0.2 is from a cancelled project, 
        and was used for testing maps in older versions
        MARKED FOR DEPERCATION AND IT'S VARIENTS ->  //src\pictures\demoWorld0.2.png
        */

        /*Other planned maps
        
        1. yosakhMapEasy -> map with 2 trees, 1 pinky, 1 bird, and 2 worms
        2  yosakhMapEndless -> map with planned random spawner object that will spawn objects in
                                   diffent area within a radius -- NOT FINAL.
        3. yosakhMapHard -> map scrolls with "hills" and extra decor -- will not be in "finished" ver.
                                             but will be added some time form  start of 27 to end as version 1.3.
        */
        //src\\pictures\\yosakhMap.png

        // set size
        setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));

    }

    // init buffer
    private BufferStrategy bufferStrategy;

    //buffer system init
    public void initBufferStrat() {
        createBufferStrategy(4);
        bufferStrategy = getBufferStrategy();
    }

    //Update logic
    public void updateLogic() {
        player.UpdateMovement(map);
        player.playerBounds(this);
        player.applyGravity(map);
    }

    public int getScreenWidth() {
        return SCREEN_WIDTH;
    }

    public int getScreenHeight() {
        return SCREEN_HEIGHT;
    }

    // show graphics on screen
    public void render() {
        // buffer strat has to be applied 
        if (bufferStrategy == null) return;

        //Does not have to check loop init
        do {
            do {
                Graphics2D g2d = (Graphics2D) bufferStrategy.getDrawGraphics();

                try {

                    // basic backgound
                    g2d.setColor(Color.BLACK);
                    g2d.fillRect(0, 0, getWidth(), getHeight());

                    //draws map
                    try {
                        map.paint(g2d);
                        map.handleEntities(g2d);
                    }
                    catch (IOException e) {}

                    player.drawPlayer(g2d);

                    // draws debug display
                    if (DEBUG) {
                        drawDebug(g2d);
                    }

                } finally {
                    g2d.dispose();
                }

            } while (bufferStrategy.contentsRestored());

            bufferStrategy.show();

        } while (bufferStrategy.contentsLost());

        // sync is important for reading the mouse (mouse is slower then keys actionwise)
        Toolkit.getDefaultToolkit().sync();

        //records completed frames after rendering
        updateFrameStats();
    }

    //debug information
    private void drawDebug(Graphics2D g2d) {

        // calcs frame by single frame divide by 100 and does 10 divide by itself.
        g2d.setColor(Color.GREEN);

        g2d.drawString("FPS: " + lastFrameUpdate, 10, 20);

        if(rand.nextInt(20) == 1 || lastFrameUpdate == 0){
            g2d.drawString("FPS: " + lastFrameUpdate, 10, 20);
            lastFrameUpdate = (int) Math.round(10/(frameTimeMs/100)) < 60 
            ? (int) Math.round(10/(frameTimeMs/100)) : 60;

        }

        // maybe it should be unformated?
        g2d.drawString(
            String.format("Frame time: %.2f ms", frameTimeMs),
            10, 40
        );

        g2d.drawString(
            "Resolution: " + getWidth() + "x" + getHeight(),
            10, 60
        );
    }

    //updates FPS based on completed frames
    private void updateFrameStats() {

        long currentTime = System.nanoTime();

        frameTimeMs = (currentTime - lastFrameTime) / 1_000_000.0;
        lastFrameTime = currentTime;

    }
}
