import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Button button = new Button();
        Scanner input = new Scanner(System.in);

        boolean running = true;

        while (running) {

            button.displayStates();

            System.out.println("""
                    1. Press Button
                    2. Stop The Program
                    """);

            String choice = input.nextLine();

            switch (choice) {

                case "1":
                    button.buttonPressed();
                    break;

                case "2":
                    running = false;
                    System.out.println("Program stopped.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

    }
}