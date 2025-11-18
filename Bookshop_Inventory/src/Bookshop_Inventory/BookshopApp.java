package Bookshop_Inventory;


import java.util.Scanner;

public class BookshopApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InventoryManager manager = new InventoryManager();
        int choice;

        do {
            System.out.println("\n===== Bookshop Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Update Book");
            System.out.println("4. Display Inventory");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1 : {
                    Book book = createBook(sc);
                    manager.addBook(book);
                }
                case 2 : {
                    System.out.print("Enter title of book to remove: ");
                    String title = sc.nextLine();
                    manager.removeBook(title);
                }
                case 3 : {
                    System.out.print("Enter title to update: ");
                    String title = sc.nextLine();
                    Book updatedBook = createBook(sc);
                    manager.updateBook(title, updatedBook);
                }
                case 4 : manager.displayInventory();
                case 5 : System.out.println("👋 Exiting Bookshop App.");
                default : System.out.println("❌ Invalid choice.");
            }

        } while (choice != 5);
    }

    // Method Overloading: different ways to create a Book
    public static Book createBook(Scanner sc) {
        String title = "", author = "", type = "";
        double price = 0.0;
        int quantity = 0;

        // Validate title
        while (true) {
            try {
                System.out.print("Enter title: ");
                title = sc.nextLine();
                if (title.matches(".*\\d.*")) throw new IllegalArgumentException("Title should not contain numbers.");
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("❌ " + e.getMessage());
            }
        }

        // Validate author
        while (true) {
            try {
                System.out.print("Enter author: ");
                author = sc.nextLine();
                if (author.matches(".*\\d.*")) throw new IllegalArgumentException("Author name should not contain numbers.");
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("❌ " + e.getMessage());
            }
        }

        // Validate price
        while (true) {
            try {
                System.out.print("Enter price: ");
                String priceInput = sc.nextLine();
                price = Double.parseDouble(priceInput);
                if (price < 0) throw new IllegalArgumentException("Price must be non-negative.");
                break;
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Enter a valid price (e.g., 250.50).");
            } catch (IllegalArgumentException e) {
                System.out.println("❌ " + e.getMessage());
            }
        }

        // Validate quantity
        while (true) {
            try {
                System.out.print("Enter quantity: ");
                String quantityInput = sc.nextLine();
                quantity = Integer.parseInt(quantityInput);
                if (quantity < 0) throw new IllegalArgumentException("Quantity must be non-negative.");
                break;
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Enter a valid quantity (e.g., 10).");
            } catch (IllegalArgumentException e) {
                System.out.println("❌ " + e.getMessage());
            }
        }

        // Validate type
        while (true) {
            System.out.print("Enter type (novel/biography/technical): ");
            type = sc.nextLine().toLowerCase();
            if (type.equals("novel") || type.equals("biography") || type.equals("technical")) break;
            else System.out.println("❌ Invalid type. Choose from novel, biography, or technical.");
        }

        return switch (type) {
            case "novel" -> new Novel(title, author, price, quantity);
            //case "biography" -> new Biography(title, author, price, quantity);
            case "technical" -> new TechnicalBook(title, author, price, quantity);
            default -> new Book(title, author, price, quantity);
        };
    }

    
    
    
    
}
