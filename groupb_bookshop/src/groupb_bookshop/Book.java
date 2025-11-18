package groupb_bookshop;

public class Book extends Product {
	private String author;
	public Book(String title, String author, double price, int quantity) {
        super(title, price, quantity);
        this.author = author;
    }
	public void display() {
        System.out.println("Book - Title: " + title + ", Author: " + author +
                           ", Price: ₹" + price + ", Quantity: " + quantity);
    }

}
