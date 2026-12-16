
package day02;

class Employe {
	private int id;
	private String name;
	private double salary;

	public Employe(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public double getSalary() {
		return salary;
	}

	public void displayDetails() {
		System.out.println("Id: " + id);
		System.out.println("Name: " + name);
		System.out.println("Salary: " + salary);
	}

	public double calculateAnnualSalary() {
		return salary * 12;
	}
}

class Manager extends Employe {
	private int teamSize;
	private String department;

	public Manager(int id, String name, double salary,
	               int teamSize, String department) {

		super(id, name, salary);

		this.teamSize = teamSize;
		this.department = department;
	}

	public void displayManagerDetails() {
		super.displayDetails();

		System.out.println("Team Size: " + teamSize);
		System.out.println("Department: " + department);
	}

	public void manageTeam() {
		System.out.println(
				"Managing a team of " + teamSize + " employees"
		);
	}
}

public class Inheritance {
	public static void main(String[] args) {
		Employe emp = new Employe(101, "Abhiram", 30000);

		Manager mgr = new Manager(
				102, "Rahul", 60000, 5, "Engineering"
		);

		emp.displayDetails();

		System.out.println();

		mgr.displayManagerDetails();
		mgr.manageTeam();

		System.out.println(
				"Annual Salary: " + mgr.calculateAnnualSalary()
		);
	}
}
