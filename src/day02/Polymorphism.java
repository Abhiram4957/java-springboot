package day02;

abstract class Payment{
	private double amount;
	public Payment(double amount){
		this.amount=amount;
	}

	public double getAmount() {
		return amount;
	}
	abstract void pay();
	public void generateReceipt(){
		System.out.println("Receipt Amount:"+amount);
	}
}

class UPIPayment extends Payment{
	private String upiId;
	public UPIPayment(double amount,String upiId){
		super(amount);
		this.upiId=upiId;
	}
	@Override
	public void pay(){
		    System.out.println("Payment of Rs."+super.getAmount()+" through UPI");
			System.out.println("UPI ID:"+upiId);
	}
}
class CardPayment extends Payment{
	private String cardNum;
	public CardPayment(double amount,String cardNum){
		super(amount);
		this.cardNum=cardNum;
	}
	@Override
	public void pay(){
		System.out.println("Payment of Rs."+super.getAmount()+" through Card");
		System.out.println("Card Number:"+cardNum);
	}
}
class CashPayment extends Payment{
	private double cashReceived;
	public CashPayment(double amount,double cashReceived){
		super(amount);
		this.cashReceived=cashReceived;
	}
	@Override
	public void pay(){
		System.out.println("Payment of Rs."+super.getAmount()+" through Cash");
		System.out.println("Change Returned:"+(cashReceived-super.getAmount()));
	}
}


public class Polymorphism {
		public static void main(String[] args) {

			Payment[] payments = {
					new UPIPayment(1500, "abhiram@upi"),
					new CardPayment(2500, "1234567812345678"),
					new CashPayment(800, 1000)
			};

			for (Payment payment : payments) {
				payment.pay();
				payment.generateReceipt();
				System.out.println();
			}
		}
	}
