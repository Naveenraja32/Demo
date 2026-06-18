package javasample;
import java.util.Scanner;

// Abstract parent class
abstract class LibraryManagement {

    protected int itemId;
    protected String itemName;
    private double price;

    public LibraryManagement(int itemId, String itemName, double price) {
        this.itemId = itemId;
        this.itemName = itemName;
        setPrice(price);
    }

    // Encapsulation
    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Invalid Price");
        }
    }

    public double getPrice() {
        return price;
    }

    public void display() {
        System.out.println("\nItem Details");
        System.out.println("ID : " + itemId);
        System.out.println("Name : " + itemName);
        System.out.println("Price : " + price);
    }

    // Abstract method
    abstract void issueItem();
}

// Child class Book
class Book extends LibraryManagement{

    public Book(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void issueItem() {
        System.out.println(itemName + " Book Issued Successfully");
    }
}

// Child class Magazine
class Magazine extends LibraryManagement{

    public Magazine(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void issueItem() {
        System.out.println(itemName + " Magazine Issued Successfully");
    }
}

class Library {

    // Method Overloading

    public void addItem() {
        System.out.println("Library Item Added");
    }

    public void addItem(int id, String name) {
        System.out.println("Added Item : " + name);
    }

    public void addItem(int id, String name, double price) {
        System.out.println("Added Item : " + name + "\n"+ "Price : " + price);
    }
}

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sa = new Scanner(System.in);

        Library library = new Library();

        System.out.println("Choose Item Type");
        System.out.println("1. Book");
        System.out.println("2. Magazine");

        int ch= sa.nextInt();
        sa.nextLine();

        System.out.print("Enter Item ID : ");
        int id = sa.nextInt();
        sa.nextLine();

        System.out.print("Enter Item Name : ");
        String name = sa.nextLine();

        System.out.print("Enter Price : ");
        double price = sa.nextDouble();

        LibraryManagement item;

        
        if (ch == 1) {
            item = new Book(id, name, price);
        } else {
            item = new Magazine(id, name, price);
        }

        library.addItem(id, name,price);

        item.display();
        //Polymorphism
        item.issueItem();

        sa.close();
    }
}
