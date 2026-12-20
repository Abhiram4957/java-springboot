package day03;

interface Payment {
	void pay(double amount);
}

class UPI implements Payment {

	@Override
	public void pay(double amount) {
		System.out.println("Paid " + amount + " using UPI");
	}
}

class Card implements Payment {

	@Override
	public void pay(double amount) {
		System.out.println("Paid " + amount + " using Card");
	}
}

public class interfaces {
	public static void main(String[] args) {

		Payment p1 = new UPI();
		Payment p2 = new Card();

		p1.pay(1000);
		p2.pay(2000);
	}
}