import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameSetTest {

    private GameSet gameSet;

    @BeforeEach
    public void setUp() {
        gameSet = new GameSet(3);
    }

    @Test
    public void testGameSetIsEmpty() {
        assertTrue(gameSet.isEmpty());
    }

    @Test
    public void testGameSetIsNotEmpty() {
        gameSet.add("Minecraft");

        assertFalse(gameSet.isEmpty());
    }

    @Test
    public void testAddGame() {
        assertTrue(gameSet.add("Minecraft"));
    }

    @Test
    public void testContainsGame() {
        gameSet.add("Minecraft");

        assertTrue(gameSet.contains("Minecraft"));
    }

    @Test
    public void testDoesNotContainGame() {
        assertFalse(gameSet.contains("Minecraft"));
    }

    @Test
    public void testAddDuplicateGame() {
        gameSet.add("Minecraft");

        assertThrows(IllegalArgumentException.class, () -> {
            gameSet.add("Minecraft");
        });
    }

    @Test
    public void testAddGameWhenFull() {
        gameSet.add("Minecraft");
        gameSet.add("Dark Souls");
        gameSet.add("Pokémon");

        assertThrows(IllegalArgumentException.class, () -> {
            gameSet.add("Elden Ring");
        });
    }

    @Test
    public void testRemoveGame() {
        gameSet.add("Minecraft");

        assertTrue(gameSet.remove("Minecraft"));
    }

    @Test
    public void testRemoveGameNotInSet() {
        assertThrows(IllegalArgumentException.class, () -> {
            gameSet.remove("Minecraft");
        });
    }

    @Test
    public void testRemoveGameFromEmptySet() {
        assertThrows(IllegalArgumentException.class, () -> {
            gameSet.remove("Minecraft");
        });
    }

    @Test
    public void testSize() {
        gameSet.add("Minecraft");
        gameSet.add("Dark Souls");

        assertEquals(2, gameSet.size());
    }

    @Test
    public void testInvalidCapacity() {
        assertThrows(IllegalArgumentException.class, () -> {
            new GameSet(0);
        });
    }
}