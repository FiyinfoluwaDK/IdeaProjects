import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ButtonTest {

    @Test
    public void testTheInitialState() {

        Button button = new Button();

        assertEquals(0, button.currentState);
    }

    @Test
    public void testForSingleButtonPressed() {

        Button button = new Button();

        button.buttonPressed();

        assertEquals(1, button.currentState);
    }

    @Test
    public void testStateCycleAfterFourPresses() {

        Button button = new Button();

        button.buttonPressed();
        button.buttonPressed();
        button.buttonPressed();
        button.buttonPressed();

        assertEquals("OFF", button.getCurrentState());
    }

    @Test
    public void testForTwoPresses() {

        Button button = new Button();

        button.buttonPressed();
        button.buttonPressed();

        assertEquals("ON", button.getCurrentState());
    }

    @Test
    public void testForThreePresses() {
        Button button = new Button();

        button.buttonPressed();
        button.buttonPressed();
        button.buttonPressed();

        assertEquals("AUTO ON", button.getCurrentState());
    }
}