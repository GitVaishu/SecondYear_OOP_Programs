package groupb_bookshop;

public class Magazine extends Product {
	private String publisher;

    public Magazine(String title, String publisher, double price, int quantity) {
        super(title, price, quantity);
        this.publisher = publisher;
    }

    @Override
    public void display() {
        System.out.println("Magazine - Title: " + title + ", Publisher: " + publisher +
                           ", Price: ₹" + price + ", Quantity: " + quantity);
    }
}
