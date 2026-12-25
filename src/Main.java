
import java.util.Scanner;

public class Main {

    public static int readInt(Scanner input, String message) {
        System.out.print(message);

        while (!input.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            input.next(); // Remove the invalid input
            System.out.print(message);
        }

        int number = input.nextInt();
        input.nextLine(); // Clear the rest of the line
        return number;
    }

    public static void main(String[] args) throws LibraryException {

        Scanner input = new Scanner(System.in);
        Library library = new Library();
        boolean endLoop = true;

        do {
            System.out.println("===== Library Lending System =====");
            System.out.println("1. Add Item");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("5. List Catalog");
            System.out.println("6. Report");
            System.out.println("7. Exit");

            int choice = readInt(input, "Enter choice: ");

            switch (choice) {
                case 1:
                    System.out.println("1. Book");
                    System.out.println("2. Magazine");
                    System.out.println("3. DVD");

                    int type = readInt(input, "Choose item type: ");
                    System.out.print("Enter title: ");
                    String title = input.nextLine();

                    if (type == 1) {
                        System.out.print("Enter author: ");
                        String author = input.nextLine();

                        int pages = readInt(input, "Enter pages: ");
                        library.addItem(new Book(title, author, pages));
                        System.out.println("Book added successfully.");

                    } else if (type == 2) {
                        int issue = readInt(input, "Enter issue number: ");
                        library.addItem(new Magazine(title, issue));
                        System.out.println("Magazine added successfully.");

                    } else if (type == 3) {
                        int runtime = readInt(input, "Enter runtime minutes: ");
                        library.addItem(new DVD(title, runtime));
                        System.out.println("DVD added successfully.");

                    } else {
                        System.out.println("Invalid item type.");
                    }
                    break;

                case 2:
                    System.out.print("Enter member ID: ");
                    String memberId = input.nextLine();

                    System.out.print("Enter member name: ");
                    String name = input.nextLine();

                    int max = readInt(input, "Enter maximum allowed items: ");
                    library.addMember(new Member(memberId, name, max));
                    System.out.println("Member added successfully.");
                    break;

                case 3:
                    System.out.print("Enter member ID: ");
                    String borrowMember = input.nextLine();

                    System.out.print("Enter item ID: ");
                    String borrowItem = input.nextLine();

                    library.borrowItem(borrowMember, borrowItem);
                    break;

                case 4:
                    System.out.print("Enter member ID: ");
                    String returnMember = input.nextLine();

                    System.out.print("Enter item ID: ");
                    String returnItem = input.nextLine();

                    library.returnItem(returnMember, returnItem);
                    break;

                case 5:
                    library.listCatalog();
                    break;

                case 6:
                    library.printReport();
                    break;

                case 7:
                    endLoop = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please choose from 1 to 7.");
            }
        }while(endLoop);

        input.close();
    }
}
