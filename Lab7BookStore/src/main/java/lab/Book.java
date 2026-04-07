package lab;

/**
 * Name: 
 * Username: 
 */

public class Book {
    private String title;
    private double price;

    public Book (String t, double p) {
        title = t; price = p;
    }

    public double getPrice() { return price; }

    public String toString() {
        return title;
    }
}
