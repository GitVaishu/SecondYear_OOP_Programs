package Bookshop_Inventory;

import java.util.ArrayList;

public class InventoryManager {
    private ArrayList<Book> inventory = new ArrayList<>();

    public void addBook(Book book) {
        inventory.add(book);
        System.out.println("✅ Book added to inventory.");
    }

    public void removeBook(String title) {
        boolean removed = inventory.removeIf(book -> book.title.equalsIgnoreCase(title));
        if (removed) System.out.println("❌ Book removed.");
        else System.out.println("⚠️ Book not found.");
    }

    public void updateBook(String title, Book updatedBook) {
        for (int i = 0; i < inventory.size(); i++) {
            if (inventory.get(i).title.equalsIgnoreCase(title)) {
                inventory.set(i, updatedBook);
                System.out.println("🔁 Book updated.");
                return;
            }
        }
        System.out.println("⚠️ Book not found.");
    }

    public void displayInventory() {
        if (inventory.isEmpty()) {
            System.out.println("📦 Inventory is empty.");
        } else {
            for (Book book : inventory) {
                // Polymorphism at work
                book.display(true);
            }
        }
    }
}
