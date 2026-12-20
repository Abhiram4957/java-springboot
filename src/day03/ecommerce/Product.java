package day03.ecommerce;

public class Product {

	private final int productId;
	private final String name;
	private final double price;

	public Product(int productId, String name, double price) {
		this.productId = productId;
		this.name = name;
		this.price = price;
	}

	public int getProductId() {
		return productId;
	}

	public String getName() {
		return name;
	}

	public double getPrice() {
		return price;
	}

	public void displayProduct() {
		System.out.printf(
				"ID: %d | Name: %s | Price: Rs. %.2f%n",
				productId, name, price
		);
	}
}