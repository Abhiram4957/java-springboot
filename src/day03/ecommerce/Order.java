package day03.ecommerce;

public class Order {

	private static int totalOrders = 0;

	public static final int MAX_PRODUCTS = 20;

	private final int orderId;
	private final Customer customer;

	private final Product[] products;
	private final int[] quantities;

	private int productCount;

	private OrderStatus status;

	private boolean paid;
	private String paymentMethod;

	// Constructor
	public Order(Customer customer) {

		this.orderId = ++totalOrders;
		this.customer = customer;

		this.products = new Product[MAX_PRODUCTS];
		this.quantities = new int[MAX_PRODUCTS];

		this.productCount = 0;
		this.status = OrderStatus.PENDING;

		this.paid = false;
		this.paymentMethod = "Not paid";
	}

	// Getters

	public int getOrderId() {
		return orderId;
	}

	public Customer getCustomer() {
		return customer;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public boolean isPaid() {
		return paid;
	}

	public int getProductCount() {
		return productCount;
	}

	public static int getTotalOrders() {
		return totalOrders;
	}

	// Add product to order
	public void addProduct(Product product, int quantity) {

		if (status != OrderStatus.PENDING) {
			System.out.println("Cannot modify this order.");
			return;
		}

		if (product == null || quantity <= 0) {
			System.out.println("Invalid product or quantity.");
			return;
		}

		// Check if product already exists in order
		for (int i = 0; i < productCount; i++) {

			if (products[i].getProductId()
					== product.getProductId()) {

				quantities[i] += quantity;

				System.out.println("Product quantity updated.");
				return;
			}
		}

		if (productCount >= MAX_PRODUCTS) {
			System.out.println("Order is full.");
			return;
		}

		products[productCount] = product;
		quantities[productCount] = quantity;

		productCount++;

		System.out.println("Product added to order.");
	}

	// Remove product from order
	public void removeProduct(int productId) {

		if (status != OrderStatus.PENDING) {
			System.out.println("Cannot modify this order.");
			return;
		}

		for (int i = 0; i < productCount; i++) {

			if (products[i].getProductId() == productId) {

				// Shift remaining elements to the left
				for (int j = i; j < productCount - 1; j++) {

					products[j] = products[j + 1];
					quantities[j] = quantities[j + 1];
				}

				products[productCount - 1] = null;
				quantities[productCount - 1] = 0;

				productCount--;

				System.out.println("Product removed.");
				return;
			}
		}

		System.out.println("Product not found in order.");
	}

	// Calculate total amount
	public double calculateTotal() {

		double total = 0;

		for (int i = 0; i < productCount; i++) {

			total += products[i].getPrice() * quantities[i];
		}

		return total;
	}

	// Calculate total quantity of items
	public int getTotalItems() {

		int total = 0;

		for (int i = 0; i < productCount; i++) {
			total += quantities[i];
		}

		return total;
	}

	// Process payment using polymorphism
	public void processPayment(Payment payment) {

		if (paid) {
			System.out.println("Order is already paid.");
			return;
		}

		if (status != OrderStatus.PENDING) {
			System.out.println("Payment is not allowed.");
			return;
		}

		if (productCount == 0) {
			System.out.println("Cannot pay for an empty order.");
			return;
		}

		boolean success = payment.pay(calculateTotal());

		if (success) {

			paid = true;
			paymentMethod = payment.getPaymentMethod();

			status = OrderStatus.CONFIRMED;

			System.out.println("Order confirmed.");

		} else {

			System.out.println("Payment failed.");
		}
	}

	// Update order status
	public void updateStatus(OrderStatus newStatus) {

		if (newStatus == status) {
			System.out.println("Order already has this status.");
			return;
		}

		boolean validTransition = switch (status) {

			case PENDING ->
					newStatus == OrderStatus.CANCELLED;

			case CONFIRMED ->
					newStatus == OrderStatus.SHIPPED
							|| newStatus == OrderStatus.CANCELLED;

			case SHIPPED ->
					newStatus == OrderStatus.DELIVERED;

			case DELIVERED, CANCELLED -> false;
		};

		if (!validTransition) {

			System.out.println(
					"Invalid status change: "
							+ status + " -> " + newStatus
			);

			return;
		}

		status = newStatus;

		System.out.println("Order status updated to " + status);

		if (status == OrderStatus.CANCELLED && paid) {
			System.out.println(
					"Paid order cancelled. Refund required."
			);
		}
	}

	// Generate receipt
	public OrderReceipt generateReceipt() {

		if (!paid) {
			System.out.println("Complete payment first.");
			return null;
		}

		return new OrderReceipt(
				orderId,
				customer.getName(),
				getTotalItems(),
				calculateTotal(),
				paymentMethod,
				status
		);
	}

	// Display order details
	public void displayOrder() {

		System.out.println("\n================================");
		System.out.println("Order ID: " + orderId);
		System.out.println("Customer: " + customer.getName());
		System.out.println("Status: " + status);
		System.out.println("Paid: " + (paid ? "Yes" : "No"));
		System.out.println("Payment Method: " + paymentMethod);

		System.out.println("--------------------------------");

		if (productCount == 0) {
			System.out.println("No products in order.");
		}

		for (int i = 0; i < productCount; i++) {

			double subtotal =
					products[i].getPrice() * quantities[i];

			System.out.printf(
					"%s | Qty: %d | Rs. %.2f%n",
					products[i].getName(),
					quantities[i],
					subtotal
			);
		}

		System.out.println("--------------------------------");

		System.out.println("Total Items: " + getTotalItems());

		System.out.printf(
				"Total Amount: Rs. %.2f%n",
				calculateTotal()
		);

		System.out.println("================================");
	}
}