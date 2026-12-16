import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameMapTest {

    private GameMap gameMap;

    @BeforeEach
    public void setUp() {
        gameMap = new GameMap(3);
    }

    @Test
    public void testIfTheLibraryIsEmpty() {

        assertTrue(gameMap.isEmpty());
    }

    @Test
    public void testIfTheLibraryIsNotEmpty() {

        gameMap.add("Minecraft", "Sandbox");

        assertFalse(gameMap.isEmpty());
    }

    @Test
    public void testAddOneGame() {

        assertTrue(gameMap.add("Minecraft", "Sandbox"));
    }

    @Test
    public void testIfTheLibraryContainsGameAdded() {

        gameMap.add("Minecraft", "Sandbox");

        assertTrue(gameMap.contains("Minecraft"));
    }

    @Test
    public void testDoesNotContainGame() {

        assertFalse(gameMap.contains("Minecraft"));
    }

    @Test
    public void testAddDuplicateGame() {

        gameMap.add("Minecraft", "Sandbox");

        assertThrows(IllegalArgumentException.class, () -> {
            gameMap.add("Minecraft", "RPG");
        });
    }

    @Test
    public void testAddGameWhenFull() {

        gameMap.add("Minecraft", "Sandbox");
        gameMap.add("Dark Souls", "RPG");
        gameMap.add("Dead Cells", "Roguelike");

        assertThrows(IllegalArgumentException.class, () -> {
            gameMap.add("Elden Ring", "RPG");
        });
    }

    @Test
    public void testGetGenre() {

        gameMap.add("Minecraft", "Sandbox");

        assertEquals("Sandbox", gameMap.getGenre("Minecraft"));
    }

    @Test
    public void testGetGenreOfGameNotInMap() {

        assertThrows(IllegalArgumentException.class, () -> {
            gameMap.getGenre("Minecraft");
        });
    }

    @Test
    public void testRemoveGame() {

        gameMap.add("Minecraft", "Sandbox");

        assertTrue(gameMap.remove("Minecraft"));
    }

    @Test
    public void testRemoveGameNotInMap() {

        assertThrows(IllegalArgumentException.class, () -> {
            gameMap.remove("Minecraft");
        });
    }

    @Test
    public void testSize() {

        gameMap.add("Minecraft", "Sandbox");
        gameMap.add("Dark Souls", "RPG");

        assertEquals(2, gameMap.size());
    }

    @Test
    public void testInvalidCapacity() {

        assertThrows(IllegalArgumentException.class, () -> {
            new GameMap(0);
        });
    }
}