
package day02;

class BankAccount {
	private int accountNumber;
	private String accountHolder;
	private double balance;

	public BankAccount(int accountNumber,
	                   String accountHolder,
	                   double balance) {

		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;

		if (balance >= 0) {
			this.balance = balance;
		} else {
			this.balance = 0;
			System.out.println("Invalid initial balance");
		}
	}

	public double getBalance() {
		return balance;
	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public String getAccountHolder() {
		return accountHolder;
	}

	public void deposit(double amount) {
		if (amount > 0) {
			balance += amount;
			System.out.println("Amount deposited successfully");
		} else {
			System.out.println("Invalid deposit amount");
		}
	}

	public void withdraw(double amount) {
		if (amount <= 0) {
			System.out.println("Invalid withdrawal amount");
		} else if (amount <= balance) {
			balance -= amount;
			System.out.println("Amount withdrawn successfully");
		} else {
			System.out.println("Insufficient balance");
		}
	}

	public void displayDetails() {
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Account Holder: " + accountHolder);
		System.out.println("Account Balance: " + balance);
	}
}

public class Encapsulation {
	public static void main(String[] args) {
		BankAccount acc1 = new BankAccount(111, "Abhiram", 5000);

		acc1.deposit(2000);
		acc1.withdraw(1500);
		acc1.withdraw(10000);
		acc1.deposit(-500);
		acc1.displayDetails();
	}
}
