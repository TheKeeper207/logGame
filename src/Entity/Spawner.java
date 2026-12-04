
package Entity;

import Maps.mapFuctions;
import java.awt.Graphics2D;
import java.util.Random;
import java.util.function.Supplier;

// This is the spawner sub class -- not sure if i should leave major notes.

public class Spawner extends Entity {

    // pauses spawning, which accounts for scolling
    private boolean spawnPending = false;

    // stores the function used to create new entities
    final private Supplier<Entity> entityFactory;

    // stores the entity currently spawned by this spawner
    private Entity activeEntity;

    // plans to change value based on future maps.
    public Random rand = new Random();
    public int fun_val = 100;

    public Spawner(int posY, int posX, Supplier<Entity> entityFactory) {
        super(posY, posX, 10, 10);
        this.entityFactory = entityFactory;
    }

    @Override
    public int updateInstructions(Graphics2D g2d) {

        // only spawn if the previous entity has died
        if (!spawnPending) {

            if (rand.nextInt(fun_val) == 1) {

                // creates a new entity based on the supplied factory
                activeEntity = entityFactory.get();

                // connects the entity to its spawner
                activeEntity.setSpawner(this);

                // adds entity to temporary list
                mapFuctions.tempAddList.add(activeEntity);

                spawnPending = true;
            }
        }

        return -1;
    }

    /*
     * this is where different entity types are created
     * based on the entity factory given to the spawner
     */

    public void entityDied(Entity deadEntity) {
        if (deadEntity == activeEntity) {
            activeEntity = null;
            spawnPending = false;
        }
    }

    @Override
    public void deathInstructions(Graphics2D g2d) {

        // well this is just existing
    }

    // will be used for future maps
    public void setFunVal(int value) {

        if (value < 2) {
            throw new IllegalArgumentException(
                    "Spawn value must be at least 2"
            );
        }

        fun_val = value;
    }
}
