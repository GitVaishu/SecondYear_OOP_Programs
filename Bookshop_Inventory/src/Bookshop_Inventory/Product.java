package Bookshop_Inventory;


public class Product {
    protected String title;
    protected double price;
    protected int quantity;

    public Product(String title, double price, int quantity) {
        this.title = title;
        this.price = price;
        this.quantity = quantity;
    }

    public void display() {
        System.out.println("Title: " + title + ", Price: ₹" + price + ", Quantity: " + quantity);
    }

    public void updateQuantity(int newQuantity) {
        this.quantity = newQuantity;
    }

    public void updatePrice(double newPrice) {
        this.price = newPrice;
    }

    public String getTitle() {
        return title;
    }
}
