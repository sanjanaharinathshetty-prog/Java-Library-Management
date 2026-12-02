
import java.util.ArrayList;
import java.util.Scanner;

public class LibrarySystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> books = new ArrayList<>();

        books.add("Java Programming");
        books.add("Python Basics");
        books.add("Web Development");

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT =====");
            System.out.println("1. View Books");
            System.out.println("2. Add Book");
            System.out.println("3. Search Book");
            System.out.println("4. Borrow Book");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Books:");
                    for (String book : books) {
                        System.out.println(book);
                    }
                    break;

                case 2:
                    System.out.print("Enter book name: ");
                    String newBook = sc.nextLine();
                    books.add(newBook);
                    System.out.println("Book added successfully!");
                    break;

                case 3:
                    System.out.print("Enter book name: ");
                    String search = sc.nextLine();

                    if (books.contains(search)) {
                        System.out.println("Book found!");
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter book name: ");
                    String borrow = sc.nextLine();

                    if (books.remove(borrow)) {
                        System.out.println("Book borrowed successfully!");
                    } else {
                        System.out.println("Book unavailable!");
                    }
                    break;

                case 5:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
