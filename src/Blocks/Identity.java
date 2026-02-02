package Blocks;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

public interface Identity {
    default void setUuid(UUID id,int posX, int posY) {
        id = generateCharacteristicUUID(posX,posY);
    }

    private UUID generateCharacteristicUUID(int posX, int posY) {
        String characteristics = posX + ":" + posY;
        byte[] bytes = characteristics.getBytes(StandardCharsets.UTF_8);
        return UUID.nameUUIDFromBytes(bytes);

    }

}
