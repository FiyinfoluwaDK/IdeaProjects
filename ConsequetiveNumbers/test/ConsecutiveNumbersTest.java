import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ConsecutiveNumbersTest {

    @Test
    public void testEmptyList() {

        ConsecutiveNumbers consecutiveNumbers = new ConsecutiveNumbers();

        assertEquals(0, consecutiveNumbers.getTotalNumbers());
        assertEquals(0, consecutiveNumbers.consecutiveNumbersCounter());
    }

    @Test
    public void testConsecutiveNumbers() {

        ConsecutiveNumbers consecutiveNumbers = new ConsecutiveNumbers();

        consecutiveNumbers.addNumber(1);
        consecutiveNumbers.addNumber(2);
        consecutiveNumbers.addNumber(3);
        consecutiveNumbers.addNumber(5);
        consecutiveNumbers.addNumber(6);

        assertEquals(5, consecutiveNumbers.getTotalNumbers());
        assertEquals(3, consecutiveNumbers.consecutiveNumbersCounter());
    }

    @Test
    public void testNoConsecutiveNumbers() {

        ConsecutiveNumbers consecutiveNumbers = new ConsecutiveNumbers();

        consecutiveNumbers.addNumber(1);
        consecutiveNumbers.addNumber(3);
        consecutiveNumbers.addNumber(5);
        consecutiveNumbers.addNumber(7);

        assertEquals(0, consecutiveNumbers.consecutiveNumbersCounter());
    }

    @Test
    public void testClearNumbers() {

        ConsecutiveNumbers consecutiveNumbers = new ConsecutiveNumbers();

        consecutiveNumbers.addNumber(1);
        consecutiveNumbers.addNumber(2);
        consecutiveNumbers.addNumber(3);

        consecutiveNumbers.clearNumbers();

        assertEquals(0, consecutiveNumbers.getTotalNumbers());
        assertEquals(0, consecutiveNumbers.consecutiveNumbersCounter());
    }

    @Test
    public void testCounterDoesNotAccumulate() {

        ConsecutiveNumbers consecutiveNumbers = new ConsecutiveNumbers();

        consecutiveNumbers.addNumber(1);
        consecutiveNumbers.addNumber(2);
        consecutiveNumbers.addNumber(3);

        assertEquals(2, consecutiveNumbers.consecutiveNumbersCounter());

        assertEquals(2, consecutiveNumbers.consecutiveNumbersCounter());
    }
}