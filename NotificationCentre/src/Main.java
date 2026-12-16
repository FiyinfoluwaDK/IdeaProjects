import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        NotificationCentre centre = new NotificationCentre();

        boolean running = true;
        while (running) {

            System.out.println("""
                    ===== Notification Centre =====
                    
                    1. Email
                    2. SMS
                    3. Push Notification
                    4. Exit Program
                    """);

            System.out.println("Choose a channel:");
            int choice = input.nextInt();
            input.nextLine();

            if (choice == 4) {
                running = false;
            }

            Notification notification = NotificationChannels.values()[choice - 1].notification();

            System.out.println("Enter your message:");
            String message = input.nextLine();

            centre.sendNotification(notification, message);


        }
        input.close();
    }
} 