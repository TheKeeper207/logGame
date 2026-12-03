package Maps;

import Main.GamePanel;
import Player.Player;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import javax.imageio.ImageIO;

import Entity.Entity;
import Entity.pinky;

 /*  
    * this class is used to print all the
    * Entity's,Blocks and other unique type of Object.
     A grid is made to put the entitys in a certain order though entity's after spawn 
     are no longer tied to their spot.
    * what this class can do as of 9/2/25
    * 1. Paint all items form the image that was used to create the map
    * 2. print the entitys(useful for keeping them for long scrolling stages)
    * 3. covert image to a grid by using the colors 
    * 4. looking at the colors to assign numbers to print blocks or entity's
*/

public class mapFuctions {
    // variables for grids
    private static int[][] tempGrid;
    public static int[][] grid;
    private static Map<String,Entity> entityList = new HashMap<>();

    // X cords for spawn various entitys
    public double tileSizeX = 40;
    public double tileSizeY = 40;
    private int GRID_HEIGHT, GRID_WIDTH;
    public Random fun_val = new Random();

    private int startRow = 0;
    private int startCol = 0;
    private int endRow = 0;
    private int endCol = 0;

    final GamePanel gamePanel;
    final Player player;


    // creates grid and gets size of grid
    public mapFuctions(String imagePath, GamePanel gamePanel){
        try {grid = convertImageToMap(imagePath);}
        catch (IOException e) {}
        this.gamePanel = gamePanel;
        player = gamePanel.player;

        this.GRID_HEIGHT = grid.length;
        this.GRID_WIDTH = (grid.length > 0) ? grid[0].length : 0; 
        endRow = tempGrid.length;
        endCol = tempGrid[0].length;

    }

    /*
     * this is where all entitys and blocks are created
     * by running though each row and col in the grid map
     */
    public void paint(Graphics2D g2D) throws IOException{

        startCol = Math.max(0, (int) (-player.getWorldX() / tileSizeX));
        endCol = Math.min(GRID_WIDTH, (int) ((player.getWorldX() + gamePanel.getWidth()+40) / tileSizeX));
        startRow = Math.max(0, (int) (-player.getWorldY() / tileSizeY));
        endRow = Math.min(GRID_HEIGHT, (int) ((player.getWorldY() + gamePanel.getHeight()+40) / tileSizeY));

        // decrease render distance
        for ( int row = 0; row < endRow; row++) {
                
            for (int col = 0; col < endCol; col++) {

         /*for ( int row = startRow; row < endRow; row++) {

            for (int col = startCol; col < endCol; col++) {*/

                int x = (int) (col * tileSizeX);
                int y = (int) (row * tileSizeY);

                switch (grid[row][col]){

                    case 0x1 -> {
                       g2D.setColor(Color.GREEN);
                       //scrolling code
                       //x - player.getWorldX() + player.getPosX()
                       //y - player.getWorldY() + player.getPosY()
                       g2D.fillRect(x - player.getWorldX(),y - player.getWorldY(), (int)tileSizeX, (int)tileSizeY);
                    
                    }

                    case 0x2 -> {
                       g2D.setColor(Color.lightGray);
                       g2D.fillRect(x - player.getWorldX(),y - player.getWorldY(), (int)tileSizeX, (int)tileSizeY);
        
                    }

                    case 0x3 -> {
                        Entity pink = new pinky(x - player.getWorldX(), y - player.getWorldY(), (int)tileSizeX, (int)tileSizeY);
                        if (entityList.get(pink.getOriginX()+ " " +pink.getOriginY()) != null){ 
                            break;
                        }

                        else if (fun_val.nextInt(500) == 1){
                        entityList.put(pink.getOriginX()+ " " +pink.getOriginY(), pink);

                        }
        
                    }

                    case 0x4 -> {
                       g2D.setColor(Color.lightGray);
                       g2D.fillRect(x - player.getWorldX(), y - player.getWorldY(), (int)tileSizeX, (int)tileSizeY);
        
                    }

                    case 0x5 -> {
                       g2D.setColor(Color.lightGray);
                       g2D.fillRect(x - player.getWorldX(), y - player.getWorldY(), (int)tileSizeX, (int)tileSizeY);
        
                    }


                }

            }

        }
    }

    /*
     * this is where all entitys are handled and updated
     * by running though all entitys that have spawned
     */
    public void handleEntities(Graphics2D g2D) throws IOException{
        ArrayList<String> tempList = new ArrayList<>();
        for(Entity e : entityList.values()){
            if (e.updateInstructions(g2D) == 0){
                e.deathInstructions(g2D);
                tempList.add(e.getOriginX()+ " " +e.getOriginY());

            }
        }

        for(String s : tempList){
            entityList.remove(s);
        }

    }

    /*
     * Gets images width and height 
     * these getters are put into tempGrid
     * for every spot in tempGrid it gets the color and 
     * decides what that color means (explan later in the next method)
     * adds number it gets form the method
     */

    public static int[][] convertImageToMap(String imagePath) throws IOException{
        BufferedImage image = ImageIO.read(new File(imagePath));  
        int imageWidth = image.getWidth();               
        int imageHeight = image.getHeight();    
        tempGrid = new int[imageHeight][imageWidth];   

        for (int y = 0; y < imageHeight; y++) {
            for (int x = 0; x < imageWidth; x++) {
                Color pixelColor = new Color(image.getRGB(x, y));  
                tempGrid[y][x] = getTileTypeFromColor(pixelColor);      
            }

        }
            
        return tempGrid;  

    }

    /*
     * uses color to see how red it is
     * then matches it to a number that will be used to create an Object on screen
     * if none apply then it will be blank
    */

    private static int getTileTypeFromColor(Color color) {
        //Dirt
       // if (color.getRed() >= 1 && color.getBlue() >= 1 && color.getGreen() >= 1){
        if (color.getRed() == 34 && color.getBlue() == 76 && color.getGreen() == 177) {
            return 0x1;

        }

        //trees
        if (color.getRed() == 245 && color.getBlue() == 156 && color.getGreen() == 228) {
            return 0x2;

        }

        //pink thing
        if (color.getRed() == 255 && color.getBlue() ==177 && color.getGreen() == 163) {
            return 0x3;

        }

        return 0x0;    

    }

}