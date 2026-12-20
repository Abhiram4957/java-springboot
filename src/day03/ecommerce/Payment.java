package day03.ecommerce;

public interface Payment {

	boolean pay(double amount);

	String getPaymentMethod();

	default void log() {
		System.out.println("Processing payment...");
	}
}