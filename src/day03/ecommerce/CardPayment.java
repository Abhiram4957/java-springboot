package day03.ecommerce;

public class CardPayment implements Payment {

	private final String lastFourDigits;

	public CardPayment(String lastFourDigits) {
		this.lastFourDigits = lastFourDigits;
	}

	@Override
	public boolean pay(double amount) {

		log();

		if (amount <= 0 || !lastFourDigits.matches("[0-9]{4}")) {
			System.out.println("Invalid card payment details.");
			return false;
		}

		System.out.println("Card: XXXX XXXX XXXX " + lastFourDigits);

		System.out.printf(
				"Rs. %.2f paid successfully using Card.%n",
				amount
		);

		return true;
	}

	@Override
	public String getPaymentMethod() {
		return "Card";
	}
}