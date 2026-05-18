import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Customer");
            System.out.println("2. Show Queue");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                System.out.print("Enter name: ");
                String name = sc.nextLine();

                System.out.print("Enter priority (1=Normal, 2=Urgent): ");
                int priority = sc.nextInt();

                QueueService.addCustomer(name, priority);

            } else if (choice == 2) {
                QueueService.showQueue();

            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            }
        }
    }
}