import java.util.ArrayList;

public class ConsecutiveNumbers {

    private int totalNumbers;
    private int consecutiveNumbers;
    ArrayList<Integer> numbers = new ArrayList<>();

    public void addNumber(int number) {
        numbers.add(number);
    }

    public void clearNumbers() {
        numbers.clear();
    }

    public int getTotalNumbers() {
        return totalNumbers;
    }

    public int consecutiveNumbersCounter() {
        for (int count = 1; count < numbers.size(); count++) {
            if (numbers.get(count) - numbers(count-1) == 1)
                consecutiveNumbers++;
        }
    }
}
