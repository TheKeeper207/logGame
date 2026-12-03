package Main;

import Player.Avatar;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Window extends JFrame{
      Avatar player = new Avatar(400, 200, 30, 30); 
      KeyLogic inputHandler = new KeyLogic(player);
      GamePanel gp = new GamePanel(player);
     

    public Window(){
        setVisible(true);
        setTitle("Log Game V0.3 pre Alpha");
        setName("logGame v0.3");
        setSize(gp.getWidth(),gp.getHeight());
        setLocationRelativeTo(null);
        gp.addKeyListener(inputHandler);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        //setResizable(false);
        add(gp);
        
        //init buffer (less screen tearing)
        gp.initBufferStrat();
        startGameLoop(gp);

    }

    @SuppressWarnings("BusyWait")
    private void startGameLoop(GamePanel gp) {
        new Thread(() -> {
            //variables for slowing down game for playablity 
            final int FPS = 100;
            final long frameTime = 1000 / FPS;

            while (true) {
                //records current time to later see if it "wasted time"
                long start = System.currentTimeMillis();

                gp.render();
                gp.updateLogic();
                
                //this sould always be zero (otherwise frames are dropped)
                long elapsed = System.currentTimeMillis() - start;
                long sleep = frameTime - elapsed;

                if (sleep > 0) {
                    //screen is frozen for sleep amount of time
                    try {Thread.sleep(sleep);}
                    catch (InterruptedException e) {}

                }

            }

        }).start();

    }

    @SuppressWarnings("unused")
    public static void main(String[] args) throws Exception {
      SwingUtilities.invokeLater(()-> {Window window = new Window();});

    }

}
