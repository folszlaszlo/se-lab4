package hu.bme.mit.spaceship;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TorpedoStoreTest {

    private TorpedoStore store;

    @BeforeEach
    void init() {
        store = new TorpedoStore(5);
    }

    @Test
    void fire_Success() {
        TorpedoStore singleStore = new TorpedoStore(1);
        boolean result = singleStore.fire(1);
        assertTrue(result, "sikeres lövés");
        assertEquals(0, singleStore.getTorpedoCount(), "1-1=0");
    }

    @Test
    void fire_MultipleTorpedos() {
        boolean result = store.fire(3);
        assertTrue(result, "sikeres lövés");
        assertEquals(2, store.getTorpedoCount(), "5-3=2");
    }

    @Test
    void fire_TooManyTorpedos_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            store.fire(10);
        }, "Túl sok torpedó kilövése");
    }

    @Test
    void fire_ZeroTorpedos_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            store.fire(0);
        }, "0 torpedó kilövés");
    }

    @Test
    void fire_EmptyStore_ShouldThrowException() {
        TorpedoStore emptyStore = new TorpedoStore(0);
        assertThrows(IllegalArgumentException.class, () -> {
            emptyStore.fire(1);
        }, "Üres");
    }
}
