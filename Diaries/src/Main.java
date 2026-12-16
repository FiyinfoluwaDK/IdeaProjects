import java.util.Scanner;

public class Main {

    private static Diaries diaries = new Diaries();

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while (true) {

            System.out.println("""
                    ===== DIARY APPLICATION =====
                    1. Create Diary
                    2. Open Diary
                    3. Delete Diary
                    4. Exit
                    Enter choice: """);

            int choice = input.nextInt();
            input.nextLine();


            switch (choice) {

                case 1:
                    System.out.print("Enter username: ");
                    String username = input.nextLine();

                    System.out.print("Enter password: ");
                    String password = input.nextLine();

                    diaries.add(username, password);

                    System.out.println("Diary created successfully.");
                    break;

                case 2:
                    System.out.print("Enter username: ");
                    username = input.nextLine();

                    Diary diary = diaries.findByUsername(username);

                    if (diary == null) {
                        System.out.println("Diary not found.");
                        break;
                    }

                    System.out.print("Enter password: ");
                    password = input.nextLine();

                    diary.unlockDiary(password);

                    diaryMenu(input, diary);
                    break;

                case 3:
                    System.out.print("Enter username: ");
                    username = input.nextLine();

                    System.out.print("Enter password: ");
                    password = input.nextLine();

                    diaries.delete(username, password);

                    System.out.println("Diary deleted successfully.");
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }

        }
    }


    public static void diaryMenu(Scanner input, Diary diary) {

        while (!diary.isLocked()) {

            System.out.println("""
                    ===== DIARY MENU =====
                    1. Create Entry
                    2. View Entry
                    3. Update Entry
                    4. Delete Entry
                    5. Lock Diary
                    Enter choice: """);

            int choice = input.nextInt();
            input.nextLine();


            switch (choice) {

                case 1:
                    System.out.print("Enter title: ");
                    String title = input.nextLine();

                    System.out.print("Enter body: ");
                    String body = input.nextLine();

                    diary.createEntry(title, body);

                    System.out.println("Entry created successfully.");
                    break;

                case 2:
                    System.out.print("Enter entry ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    Entry entry = diary.findEntryById(id);

                    System.out.println("ID: " + entry.getId());
                    System.out.println("Title: " + entry.getTitle());
                    System.out.println("Body: " + entry.getBody());
                    System.out.println("Created: " + entry.getDateCreated());
                    break;

                case 3:
                    System.out.print("Enter entry ID: ");
                    id = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter new title: ");
                    title = input.nextLine();

                    System.out.print("Enter new body: ");
                    body = input.nextLine();

                    diary.updateEntry(id, title, body);

                    System.out.println("Entry updated successfully.");
                    break;

                case 4:
                    System.out.print("Enter entry ID: ");
                    id = input.nextInt();
                    input.nextLine();

                    diary.deleteEntry(id);

                    System.out.println("Entry deleted successfully.");
                    break;

                case 5:
                    diary.lockDiary();

                    System.out.println("Diary locked successfully.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        }

    }
}