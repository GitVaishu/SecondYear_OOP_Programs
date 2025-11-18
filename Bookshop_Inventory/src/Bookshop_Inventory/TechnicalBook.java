package Bookshop_Inventory;



public class TechnicalBook extends Book {
    public TechnicalBook(String title, String author, double price, int quantity) {
        super(title, author, price, quantity);
    }

    @Override
    public String toString() {
        return "[Technical] " + super.toString();
    }
}
