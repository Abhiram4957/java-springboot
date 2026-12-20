package day03.ecommerce;

public final class Customer {

	private final int customerId;
	private final String name;
	private final String email;
	private final String phone;

	public Customer(int customerId, String name, String email) {
		this(customerId, name, email, "Not provided");
	}

	public Customer(int customerId, String name,
	                String email, String phone) {

		this.customerId = customerId;
		this.name = name;
		this.email = email;
		this.phone = phone;
	}

	public int getCustomerId() {
		return customerId;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public String getPhone() {
		return phone;
	}

	public void displayCustomer() {
		System.out.println("Customer ID: " + customerId);
		System.out.println("Name: " + name);
		System.out.println("Email: " + email);
		System.out.println("Phone: " + phone);
	}
}