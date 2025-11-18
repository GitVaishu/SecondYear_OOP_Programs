package Bookshop_Inventory;

public class Novel extends Book {
	public Novel(String title, String author, double price, int quantity) {
		 super(title, author, price, quantity);
    }

    @Override
    public String toString() {
        return "[Novel] " + super.toString();
    }
}
