package Entity;

import java.awt.Graphics2D;
import java.util.Random;

import Maps.mapFuctions;

public class Spawner extends Entity{
    Entity entity;
    mapFuctions field;
    public Random rand = new Random();
    public int fun_val = 500;

    public Spawner(int posY, int posX, Entity entity,mapFuctions field) {
        super(posY, posX, 10, 10);
        this.entity = entity;
        this.field = field;

    
    }

    @Override
    public int updateInstructions(Graphics2D g2d) {
        if (field.getEntityList().get(entity.getOriginX()+ " " +entity.getOriginY()) == null){
            if (rand.nextInt(fun_val) == 1){
                field.getEntityList().put(entity.getOriginX()+ " " +entity.getOriginY(), entity);
            } 

        }

        return -1;
    }

    @Override
    public void deathInstructions(Graphics2D g2d) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deathInstructions'");
    }

    public void setFunVal(int value){
        fun_val = value;

    }
    
}
