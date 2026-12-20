package day03.ecommerce;

import java.util.Scanner;

public class OrderManagementSystem {

	private static final Scanner sc = new Scanner(System.in);

	private static final int MAX_PRODUCTS = 100;
	private static final int MAX_ORDERS = 100;

	private static final Product[] products =
			new Product[MAX_PRODUCTS];

	private static final Order[] orders =
			new Order[MAX_ORDERS];

	private static int productCount = 0;
	private static int orderCount = 0;
	private static int customerCount = 0;

	public static void main(String[] args) {

		loadSampleProducts();

		while (true) {

			displayMenu();

			int choice = readInt("Enter your choice: ");

			switch (choice) {

				case 1 -> addProduct();

				case 2 -> displayProducts();

				case 3 -> createOrder();

				case 4 -> addProductToOrder();

				case 5 -> removeProductFromOrder();

				case 6 -> processOrderPayment();

				case 7 -> updateOrderStatus();

				case 8 -> generateReceipt();

				case 9 -> displayAllOrders();

				case 10 -> displayTotalOrders();

				case 11 -> displaySingleOrder();

				case 0 -> {
					System.out.println("Thank you! Exiting...");
					sc.close();
					return;
				}

				default -> System.out.println("Invalid choice.");
			}
		}
	}

	// Display main menu
	private static void displayMenu() {

		System.out.println("\n========================================");
		System.out.println("     E-COMMERCE ORDER MANAGEMENT");
		System.out.println("========================================");

		System.out.println("1. Add Product");
		System.out.println("2. Display Products");
		System.out.println("3. Create Order");
		System.out.println("4. Add Product to Order");
		System.out.println("5. Remove Product from Order");
		System.out.println("6. Process Payment");
		System.out.println("7. Update Order Status");
		System.out.println("8. Generate Receipt");
		System.out.println("9. Display All Orders");
		System.out.println("10. Display Total Orders");
		System.out.println("11. Display Single Order");
		System.out.println("0. Exit");

		System.out.println("========================================");
	}

	// Load sample products
	private static void loadSampleProducts() {

		products[productCount++] =
				new Product(101, "Laptop", 50000);

		products[productCount++] =
				new Product(102, "Mouse", 500);

		products[productCount++] =
				new Product(103, "Keyboard", 1000);

		products[productCount++] =
				new Product(104, "Headphones", 2000);

		products[productCount++] =
				new Product(105, "Monitor", 12000);
	}

	// Add new product
	private static void addProduct() {

		if (productCount >= MAX_PRODUCTS) {
			System.out.println("Product storage is full.");
			return;
		}

		int id = readInt("Enter product ID: ");

		if (id <= 0) {
			System.out.println("Invalid product ID.");
			return;
		}

		if (findProduct(id) != null) {
			System.out.println("Product ID already exists.");
			return;
		}

		String name = readString("Enter product name: ");

		double price = readDouble("Enter product price: ");

		if (name.isBlank() || price <= 0) {
			System.out.println("Invalid product details.");
			return;
		}

		Product product = new Product(id, name, price);

		products[productCount++] = product;

		System.out.println("Product added successfully.");
	}

	// Display all products
	private static void displayProducts() {

		System.out.println("\n---------- PRODUCTS ----------");

		if (productCount == 0) {
			System.out.println("No products available.");
			return;
		}

		for (int i = 0; i < productCount; i++) {
			products[i].displayProduct();
		}
	}

	// Find product using ID
	private static Product findProduct(int id) {

		for (int i = 0; i < productCount; i++) {

			if (products[i].getProductId() == id) {
				return products[i];
			}
		}

		return null;
	}

	// Create a new order
	private static void createOrder() {

		if (orderCount >= MAX_ORDERS) {
			System.out.println("Order storage is full.");
			return;
		}

		String name = readString("Enter customer name: ");

		String email = readString("Enter customer email: ");

		String phone = readString("Enter customer phone: ");

		if (name.isBlank() || email.isBlank()) {
			System.out.println("Invalid customer details.");
			return;
		}

		Customer customer = new Customer(
				++customerCount,
				name,
				email,
				phone
		);

		Order order = new Order(customer);

		orders[orderCount++] = order;

		System.out.println("Order created successfully.");
		System.out.println("Order ID: " + order.getOrderId());

		// Add products while creating the order
		while (true) {

			displayProducts();

			int productId = readInt(
					"Enter product ID (0 to finish): "
			);

			if (productId == 0) {
				break;
			}

			Product product = findProduct(productId);

			if (product == null) {
				System.out.println("Product not found.");
				continue;
			}

			int quantity = readInt("Enter quantity: ");

			order.addProduct(product, quantity);
		}

		order.displayOrder();
	}

	// Find order using ID
	private static Order findOrder(int orderId) {

		for (int i = 0; i < orderCount; i++) {

			if (orders[i].getOrderId() == orderId) {
				return orders[i];
			}
		}

		return null;
	}

	// Read and find an order
	private static Order selectOrder() {

		int orderId = readInt("Enter order ID: ");

		Order order = findOrder(orderId);

		if (order == null) {
			System.out.println("Order not found.");
		}

		return order;
	}

	// Add product to an existing order
	private static void addProductToOrder() {

		Order order = selectOrder();

		if (order == null) {
			return;
		}

		if (order.getStatus() != OrderStatus.PENDING) {
			System.out.println("Only pending orders can be modified.");
			return;
		}

		displayProducts();

		int productId = readInt("Enter product ID: ");

		Product product = findProduct(productId);

		if (product == null) {
			System.out.println("Product not found.");
			return;
		}

		int quantity = readInt("Enter quantity: ");

		order.addProduct(product, quantity);
	}

	// Remove product from existing order
	private static void removeProductFromOrder() {

		Order order = selectOrder();

		if (order == null) {
			return;
		}

		int productId = readInt("Enter product ID to remove: ");

		order.removeProduct(productId);
	}

	// Select and process payment
	private static void processOrderPayment() {

		Order order = selectOrder();

		if (order == null) {
			return;
		}

		if (order.isPaid()) {
			System.out.println("Order is already paid.");
			return;
		}

		if (order.getStatus() != OrderStatus.PENDING) {
			System.out.println("Payment is not allowed.");
			return;
		}

		if (order.getProductCount() == 0) {
			System.out.println("Order is empty.");
			return;
		}

		System.out.printf(
				"Amount to pay: Rs. %.2f%n",
				order.calculateTotal()
		);

		System.out.println("\nSelect Payment Method");

		System.out.println("1. UPI");
		System.out.println("2. Card");
		System.out.println("3. Cash");

		int choice = readInt("Enter choice: ");

		Payment payment;

		switch (choice) {

			case 1 -> {

				String upiId = readString("Enter UPI ID: ");

				payment = new UPIPayment(upiId);
			}

			case 2 -> {

				String digits = readString(
						"Enter last 4 digits of card: "
				);

				payment = new CardPayment(digits);
			}

			case 3 -> {

				double cash = readDouble("Enter cash received: ");

				payment = new CashPayment(cash);
			}

			default -> {

				System.out.println("Invalid payment method.");
				return;
			}
		}

		order.processPayment(payment);
	}

	// Update status of an order
	private static void updateOrderStatus() {

		Order order = selectOrder();

		if (order == null) {
			return;
		}

		System.out.println("Current Status: " + order.getStatus());

		System.out.println("1. PENDING");
		System.out.println("2. CONFIRMED");
		System.out.println("3. SHIPPED");
		System.out.println("4. DELIVERED");
		System.out.println("5. CANCELLED");

		int choice = readInt("Select new status: ");

		OrderStatus[] statuses = OrderStatus.values();

		if (choice < 1 || choice > statuses.length) {
			System.out.println("Invalid status.");
			return;
		}

		OrderStatus newStatus = statuses[choice - 1];

		order.updateStatus(newStatus);
	}

	// Generate order receipt
	private static void generateReceipt() {

		Order order = selectOrder();

		if (order == null) {
			return;
		}

		OrderReceipt receipt = order.generateReceipt();

		if (receipt != null) {
			receipt.displayReceipt();
		}
	}

	// Display all orders
	private static void displayAllOrders() {

		if (orderCount == 0) {
			System.out.println("No orders available.");
			return;
		}

		for (int i = 0; i < orderCount; i++) {
			orders[i].displayOrder();
		}
	}

	// Display a single order
	private static void displaySingleOrder() {

		Order order = selectOrder();

		if (order != null) {
			order.displayOrder();
		}
	}

	// Display total number of orders
	private static void displayTotalOrders() {

		System.out.println(
				"Total orders created: " + Order.getTotalOrders()
		);
	}

	// Input helper methods

	private static int readInt(String message) {

		while (true) {

			System.out.print(message);

			if (sc.hasNextInt()) {

				int value = sc.nextInt();
				sc.nextLine();

				return value;
			}

			System.out.println("Please enter a valid integer.");

			sc.nextLine();
		}
	}

	private static double readDouble(String message) {

		while (true) {

			System.out.print(message);

			if (sc.hasNextDouble()) {

				double value = sc.nextDouble();
				sc.nextLine();

				if (Double.isFinite(value)) {
					return value;
				}
			} else {
				sc.nextLine();
			}

			System.out.println("Please enter a valid number.");
		}
	}

	private static String readString(String message) {

		System.out.print(message);

		return sc.nextLine().trim();
	}
}