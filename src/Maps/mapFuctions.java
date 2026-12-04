
package Maps;

import Entity.Entity;
import Entity.Spawner;
import Entity.pinky;
import Main.GamePanel;
import Player.Player;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;

/*
 * this class is used to print all the
 * Entity's, Blocks and other unique types of Object.
 *
 * A grid is made to put the entities in a certain order
 * though entities after spawn are no longer tied to their spot.
 *
 * what this class can do as of 12/03/26:
 *
 * 1. Paint all items from the image that was used to create the map
 * 2. Print the entities (useful for keeping them for long scrolling stages)
 * 3. handles spawners aprox to the player
 * 4. Convert image to a grid by using the colors
 * 5. Looking at the colors to assign numbers to print blocks or entities
 */

public class mapFuctions {

    // variables for grids
    private static int[][] tempGrid;

    public static int[][] grid;

    //spawners that are NEVER DELETED unless deloaded -- not needed till around 1.0.
    public static Map<String, Spawner> spawnerList = new HashMap<>();

    //currently spawned entities
    public static ArrayList<Entity> activeEntities = new ArrayList<>();

    // temporary lists for entities
    public static ArrayList<Entity> tempAddList = new ArrayList<>();

    public static ArrayList<Entity> tempRemList = new ArrayList<>();

    // X and Y cords for tiles and entity's
    public double tileSizeX = 40;
    public double tileSizeY = 40;

     final private int GRID_HEIGHT;
     final private int GRID_WIDTH;

     int screenX;
     int screenY;

    // defines start of end of the rows and columns
    private int startRow = 0;
    private int startCol = 0;
    private int endRow = 0;
    private int endCol = 0;

    // spawner culling
    private final double SPAWNER_UPDATE_DISTANCE = 800;
    private final double SPAWNER_UPDATE_DISTANCE_SQ =
            SPAWNER_UPDATE_DISTANCE * SPAWNER_UPDATE_DISTANCE;

    final GamePanel GAMEPANEL;
    final Player PLAYER;

    // creates grid and gets size of grid
    public mapFuctions(String imagePath, GamePanel gamePanel) {

        try {
            grid = convertImageToMap(imagePath);
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }

        this.GAMEPANEL = gamePanel;

        PLAYER = gamePanel.player;

        this.GRID_HEIGHT = grid.length;

        this.GRID_WIDTH = (grid.length > 0) ? grid[0].length : 0;

        endRow = GRID_HEIGHT;
        endCol = GRID_WIDTH;
    }

    /*
     * this is where all entities and blocks are created
     * by running through each row and col in the grid map
     */
    public void paint(Graphics2D g2D) throws IOException {

        int cameraX = PLAYER.getWorldX();
        int cameraY = PLAYER.getWorldY();

        startCol = Math.max(0,(int)(-PLAYER.getWorldY() / tileSizeY));

        endCol = Math.min(GRID_WIDTH,(int)((PLAYER.getWorldY() + GAMEPANEL.getWidth() + 40) / tileSizeY) + 1);

        startRow = Math.max(0,(int)(-PLAYER.getWorldX() / tileSizeX));

        endRow = Math.min(GRID_HEIGHT,(int)((PLAYER.getWorldX()+ GAMEPANEL.getHeight() + 40) / tileSizeX) + 1);

        // decrease render distance
        for (int row = startRow; row < endRow; row++) {

            for (int col = startCol; col < endCol; col++) {

                // sets up cords relative to the camera -- planned only for hard mode.
                int x = (int)(col * tileSizeX);
                int y = (int)(row * tileSizeY);

                screenX = x - cameraX;
                screenY = y - cameraY;

                // spawns based on hexes gathered from the map
                switch (grid[row][col]) {

                    // grass
                    case 0x1 -> {
                        g2D.setColor(Color.GREEN);
                        g2D.fillRect(screenX,screenY,(int)tileSizeX,(int)tileSizeY);

                    }

                    //stone - placeholder
                    case 0x7 -> {
                        g2D.setColor(Color.LIGHT_GRAY);
                        g2D.fillRect(screenX,screenY,(int)tileSizeX,(int)tileSizeY);

                    }

                    //dirt mound - place holder
                    case 0x8 -> {
                        g2D.setColor(Color.LIGHT_GRAY);
                        g2D.fillRect(screenX,screenY,(int)tileSizeX,(int)tileSizeY);

                    }

                    //dugged hole - placeholder
                    case 0x9 -> {
                        g2D.setColor(Color.LIGHT_GRAY);
                        g2D.fillRect(screenX,screenY,(int)tileSizeX,(int)tileSizeY);

                    }

                    //darkness
                    case 0xA -> {
                        g2D.setColor(Color.BLACK);
                        g2D.fillRect(screenX,screenY,(int)tileSizeX,(int)tileSizeY);

                    }

                    //power up? - undecided
                    case 0xB -> {
                        g2D.setColor(Color.LIGHT_GRAY);
                        g2D.fillRect(screenX,screenY,(int)tileSizeX,(int)tileSizeY);

                    }


                    // Trees -- placeholder
                    case 0x2 -> {
                        g2D.setColor(Color.LIGHT_GRAY);
                        g2D.fillRect(screenX,screenY,(int)tileSizeX,(int)tileSizeY);
                    }

                    // Pinky spawner -- not planning as of 12/04/26 to spawn on it's own.
                    // semi finished 
                    case 0x3 -> {
                        String key = col + " " + row;

                        // only make one spawner 
                        if (!spawnerList.containsKey(key)) {

                            // creates a spawner that creates pinkies
                            Spawner spawner = new Spawner(y,x,() -> new pinky(y,x,(int)tileSizeX,(int)tileSizeY));
                            spawnerList.put(key, spawner);
 
                        }

                    }

                    //bird spawner - placeholder
                    case 0x4 -> {
                        g2D.setColor(Color.LIGHT_GRAY);
                        g2D.fillRect(screenX,screenY,(int)tileSizeX,(int)tileSizeY);

                    }

                    //worm spawner - placeholder
                    case 0x5 -> {
                        g2D.setColor(Color.LIGHT_GRAY);
                        g2D.fillRect(screenX,screenY,(int)tileSizeX,(int)tileSizeY);

                    }

                    //rando spawner - placeholder
                    case 0x6 -> {
                        g2D.setColor(Color.LIGHT_GRAY);
                        g2D.fillRect(screenX,screenY,(int)tileSizeX,(int)tileSizeY);

                    }

                }
            }
        }
    }

    /*
     * this is where all entities are handled and updated
     *
     * spawners are handled separately from active entities
     * so that spawners are never removed when an entity dies
     */
    public void handleEntities(Graphics2D g2D) throws IOException {

        int cameraX = PLAYER.getWorldX();
        int cameraY = PLAYER.getWorldY();

        // update all permanent spawners
        for (Spawner s : spawnerList.values()) {

            s.setCameraPosition(cameraX,cameraY);

            double dx = s.getPosX() - cameraX;
            double dy = s.getPosY() - cameraY;

            double distanceSquared = dx * dx + dy * dy;

            // only update spawners close to the player
            if (distanceSquared <= SPAWNER_UPDATE_DISTANCE_SQ) {
                s.updateInstructions(g2D);

            }
        }

        // add newly spawned entities
        activeEntities.addAll(tempAddList);

        tempAddList.clear();

        // update all active entities
        for (int i = activeEntities.size() - 1; i >= 0; i--) {

            Entity e = activeEntities.get(i);

             e.setCameraPosition(PLAYER.getWorldX(),PLAYER.getWorldY());

            if (e.updateInstructions(g2D) <= 0) {
                e.deathInstructions(g2D);
                activeEntities.remove(i);

            }

        }
        
       // depercated
       // tempRemList.clear();

    }

    /*
     * Gets image width and height.
     *
     * These getters are put into tempGrid.
     * For every spot in tempGrid it gets the color and
     * decides what that color means (explained later).
     *
     * Adds the number it gets from the method.
     */
    public static int[][] convertImageToMap(String imagePath)
            throws IOException {

        BufferedImage image = ImageIO.read(new File(imagePath));

        int imageWidth = image.getWidth();
        int imageHeight = image.getHeight();

        tempGrid = new int[imageHeight][imageWidth];

        for (int y = 0; y < imageHeight; y++) {

            for (int x = 0; x < imageWidth; x++) {

                // read pixel directly instead of creating a Color object
                int pixelColor = image.getRGB(x, y);
                tempGrid[y][x] = getTileTypeFromColor(pixelColor);
            }
        }

        return tempGrid;
    }

    /*
     * uses color to see how red it is
     * then matches it to a number that will be used to create
     * a block or entity on screen
     *
     * if none apply then it will be blank
     */
    private static int getTileTypeFromColor(int color) {

        int red = (color >> 16) & 0xFF;
        int green = (color >> 8) & 0xFF;
        int blue = color & 0xFF;

        // Dirt
        if (red == 34 && blue == 76 && green == 177) {
            return 0x1;
        }

        // Trees 
        if (red == 245 && blue == 156 && green == 228) {
            return 0x2;
        }

        // Pink thing
        if (red == 255 && blue == 177 && green == 163) {
            return 0x3;
        }

        return 0x0;
    }
}
