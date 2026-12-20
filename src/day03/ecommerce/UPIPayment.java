package day03.ecommerce;

public class UPIPayment implements Payment {

	private final String upiId;

	public UPIPayment(String upiId) {
		this.upiId = upiId;
	}

	@Override
	public boolean pay(double amount) {

		log();

		if (amount <= 0 || !upiId.contains("@")) {
			System.out.println("Invalid UPI payment details.");
			return false;
		}

		System.out.println("UPI ID: " + upiId);

		System.out.printf(
				"Rs. %.2f paid successfully using UPI.%n",
				amount
		);

		return true;
	}

	@Override
	public String getPaymentMethod() {
		return "UPI";
	}
}