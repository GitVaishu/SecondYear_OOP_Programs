package groupb_bookshop;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Bookshop Inventory Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add Magazine");
            System.out.println("3. Add CD");
            System.out.println("4. Remove Product");
            System.out.println("5. Update Quantity");
            System.out.println("6. Update Price");
            System.out.println("7. Display Inventory");
            System.out.println("8. Sell Product");
            System.out.println("9. View Sales Log");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String bTitle = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter price: ");
                    double bPrice = sc.nextDouble();
                    System.out.print("Enter quantity: ");
                    int bQty = sc.nextInt();
                    inventory.addProduct(new Book(bTitle, author, bPrice, bQty));
                    break;

                case 2:
                    System.out.print("Enter title: ");
                    String mTitle = sc.nextLine();
                    System.out.print("Enter publisher: ");
                    String publisher = sc.nextLine();
                    System.out.print("Enter price: ");
                    double mPrice = sc.nextDouble();
                    System.out.print("Enter quantity: ");
                    int mQty = sc.nextInt();
                    inventory.addProduct(new Magazine(mTitle, publisher, mPrice, mQty));
                    break;

                case 3:
                    System.out.print("Enter title: ");
                    String cTitle = sc.nextLine();
                    System.out.print("Enter genre: ");
                    String genre = sc.nextLine();
                    System.out.print("Enter price: ");
                    double cPrice = sc.nextDouble();
                    System.out.print("Enter quantity: ");
                    int cQty = sc.nextInt();
                    inventory.addProduct(new CD(cTitle, genre, cPrice, cQty));
                    break;

                case 4:
                    System.out.print("Enter title to remove: ");
                    String rTitle = sc.nextLine();
                    inventory.removeProduct(rTitle);
                    break;

                case 5:
                    System.out.print("Enter title to update quantity: ");
                    String qTitle = sc.nextLine();
                    System.out.print("Enter new quantity: ");
                    int newQty = sc.nextInt();
                    inventory.updateProductQuantity(qTitle, newQty);
                    break;

                case 6:
                    System.out.print("Enter title to update price: ");
                    String pTitle = sc.nextLine();
                    System.out.print("Enter new price: ");
                    double newPrice = sc.nextDouble();
                    inventory.updateProductPrice(pTitle, newPrice);
                    break;

                case 7:
                    inventory.displayInventory();
                    break;
                case 8:
                    System.out.print("Enter title of product to sell: ");
                    String sTitle = sc.nextLine();
                    System.out.print("Enter quantity to sell: ");
                    int qty = sc.nextInt();
                    inventory.sellProduct(sTitle, qty);
                    break;

                case 9:
                    inventory.displaySalesLog();
                    break;



                case 0:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
        sc.close();
    }
}

