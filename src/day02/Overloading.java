
package day02;

class Product {
	private int id;
	private String name;
	private double price;
	private int quantity;

	public Product() {
		this(0, "Unknown", 0.0, 0);
	}

	public Product(int id, String name) {
		this(id, name, 0.0, 0);
	}

	public Product(int id, String name, double price, int quantity) {
		this.id = id;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}

	public void displayDetails() {
		System.out.println("Id: " + id);
		System.out.println("Name: " + name);
		System.out.println("Price: " + price);
		System.out.println("Quantity: " + quantity);
	}

	public double calculateTotal() {
		return price * quantity;
	}
}

public class Overloading {
	public static void main(String[] args) {
		Product p1 = new Product();
		Product p2 = new Product(101, "chips");
		Product p3 = new Product(201, "bottles", 100, 9);

		p1.displayDetails();
		System.out.println("Total: " + p1.calculateTotal());

		p2.displayDetails();
		System.out.println("Total: " + p2.calculateTotal());

		p3.displayDetails();
		System.out.println("Total: " + p3.calculateTotal());
	}
}
