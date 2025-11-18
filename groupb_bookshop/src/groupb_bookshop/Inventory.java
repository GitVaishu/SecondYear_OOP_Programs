package groupb_bookshop;
import java.util.*;

public class Inventory {
 private ArrayList<Product> products = new ArrayList<>();
 private ArrayList<String> salesLog = new ArrayList<>();
 public void addProduct(Book book)
 {
	 products.add(book);
 }
 public void addProduct(Magazine magazine) {
     products.add(magazine);
 }

 public void addProduct(CD cd) {
     products.add(cd);
 }
 public void removeProduct(String title)
 {
	 products.removeIf(p->p.getTitle().equalsIgnoreCase(title));
 }
 public void updateProductQuantity(String title, int newQuantity) {
     for (Product p : products) {
         if (p.getTitle().equalsIgnoreCase(title)) {
             p.updateQuantity(newQuantity);
             break;
         }
     }
 }
 public void updateProductPrice(String title, double newPrice) {
     for (Product p : products) {
         if (p.getTitle().equalsIgnoreCase(title)) {
             p.updatePrice(newPrice);
             break;
         }
     }
 }
 public void displayInventory() {
     if (products.isEmpty()) {
         System.out.println("Inventory is empty.");
         return;
     }
     System.out.println("\n--- Current Inventory ---");
     for (Product p : products) {
         p.display();  // Polymorphism (dynamic method dispatch)
     }
 }
 public void sellProduct(String title, int quantitySold) {
     for (Product p : products) {
         if (p.getTitle().equalsIgnoreCase(title)) {
             if (p.quantity >= quantitySold) {
                 p.quantity -= quantitySold;
                 salesLog.add("Sold " + quantitySold + " of " + p.getTitle() + " at ₹" + p.price + " each.");
                 System.out.println("Sale successful.");
             } else {
                 System.out.println("Insufficient quantity in stock.");
             }
             return;
         }
     }
     System.out.println("Product not found.");
 }

 public void displaySalesLog() {
     if (salesLog.isEmpty()) {
         System.out.println("No sales yet.");
         return;
     }
     System.out.println("\n--- Sales Log ---");
     for (String log : salesLog) {
         System.out.println(log);
     }
 }
}
