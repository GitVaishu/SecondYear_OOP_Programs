package groupb_bookshop;

public class CD extends Product {
    private String genre;

    public CD(String title, String genre, double price, int quantity) {
        super(title, price, quantity);
        this.genre = genre;
    }

    @Override
    public void display() {
        System.out.println("CD - Title: " + title + ", Genre: " + genre +
                           ", Price: ₹" + price + ", Quantity: " + quantity);
    }
}