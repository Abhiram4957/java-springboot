package day03.ecommerce;

public record OrderReceipt(
		int orderId,
		String customerName,
		int totalItems,
		double totalAmount,
		String paymentMethod,
		OrderStatus status
) {

	public void displayReceipt() {

		System.out.println("\n================================");
		System.out.println("          ORDER RECEIPT");
		System.out.println("================================");

		System.out.println("Order ID: " + orderId);
		System.out.println("Customer: " + customerName);
		System.out.println("Total Items: " + totalItems);

		System.out.printf("Total Amount: Rs. %.2f%n", totalAmount);

		System.out.println("Payment Method: " + paymentMethod);
		System.out.println("Order Status: " + status);

		System.out.println("================================");
		System.out.println("     Thank you for shopping!");
		System.out.println("================================");
	}
}