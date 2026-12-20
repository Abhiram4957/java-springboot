package day03.ecommerce;

public class CashPayment implements Payment {

	private final double cashReceived;

	public CashPayment(double cashReceived) {
		this.cashReceived = cashReceived;
	}

	@Override
	public boolean pay(double amount) {

		log();

		if (amount <= 0 || cashReceived < amount) {
			System.out.println("Insufficient cash.");
			return false;
		}

		double change = cashReceived - amount;

		System.out.printf("Cash received: Rs. %.2f%n", cashReceived);
		System.out.printf("Change returned: Rs. %.2f%n", change);
		System.out.printf("Rs. %.2f paid successfully.%n", amount);

		return true;
	}

	@Override
	public String getPaymentMethod() {
		return "Cash";
	}
}