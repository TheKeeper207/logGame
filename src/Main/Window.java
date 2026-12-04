
package Main;

import Player.Avatar;
import java.util.concurrent.locks.LockSupport;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/*
* This class is used to create the window
*define the window and set up the classes that are used for visuals/inputs.
*Also sets up the loop for the game itself
*
*Heres what the class can do as of 12/03/26
*
*1. Set up gamepanel and Jframe settings
*2. Setting up gameloop such as -- determining frames and executing render logic.
*Setting up thread to start.
*3. Creates window.
*
*
 */

public class Window extends JFrame {

    Avatar player = new Avatar(400, 200, 30, 30);
    KeyLogic inputHandler = new KeyLogic(player);
    GamePanel gp = new GamePanel(player);

    //visible to all threads
    private volatile boolean running = true;

    public Window() {
        setTitle("Log Game Alpha V0.4.1 ");
        setName("logGame v0.4.1");

        // gamepanel settings
        add(gp);
        gp.addKeyListener(inputHandler);
        gp.setFocusable(true);
        gp.requestFocusInWindow();

        // Jframe settings
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        //setResizable(false);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
       
        //init buffer (less screen tearing)
        gp.initBufferStrat();
        startGameLoop(gp);

    }

    //responsable for the loop for the game
    private void startGameLoop(GamePanel gp) {

        Thread gameThread = new Thread(() -> {

            //these slow down game for playability
            final int FPS = 60;
            // since it's in nanotime the big number is exactly 1 second
            final long frameTime = 1_000_000_000L / FPS;
            long nextFrame = System.nanoTime();

            //loop
            while (running) {

                // game panel updates/ playfield and character updates 
                gp.updateLogic();
                gp.render();

                //records current time to later see if it "wasted time"
                nextFrame += frameTime;

                long remaining = nextFrame - System.nanoTime();

                if (remaining > 0) {

                    //screen is frozen for sleep amount of time
                    //keep sleeping until the next frame is actually ready
                    while (remaining > 0) {
                        LockSupport.parkNanos(remaining);
                        remaining = nextFrame - System.nanoTime();
                    }

               } 

               else if (remaining < -frameTime) {

                    //prevents the game from trying to catch up endlessly
                    nextFrame = System.nanoTime();
                }

            }

        });

        //preparing gamethread then starting
        gameThread.setName("pain in ass");
        gameThread.setDaemon(true);
        gameThread.start();

    }

    // creates window
    @SuppressWarnings("unused")
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Window window = new Window();
        });
    }
}
