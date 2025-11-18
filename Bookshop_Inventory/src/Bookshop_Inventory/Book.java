package Bookshop_Inventory;


public class Book {
    protected String title;
    protected String author;
    protected double price;
    protected int quantity;

    public Book(String title, String author, double price, int quantity) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.quantity = quantity;
    }

    // Method Overloading: 2 display methods
    public void display() {
        System.out.println(toString());
    }

    public void display(boolean showStock) {
        System.out.println(toString() + (showStock ? " | Stock: " + quantity : ""));
    }

    // Method Overriding
    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author + ", Price: ₹" + price;
    }
}
