
package day02.miniproject;

import java.util.Arrays;
import java.util.Scanner;

// Employee Class
class Employee {
	private final int empId;
	private String name;
	private double salary;

	public Employee(int empId, String name, double salary) {
		this.empId = empId;
		this.name = name;
		this.salary = salary;
	}

	public int getEmpId() {
		return empId;
	}

	public String getName() {
		return name;
	}

	public double getSalary() {
		return salary;
	}

	public void setName(String name) {
		if (name != null && !name.isBlank()) {
			this.name = name;
		} else {
			System.out.println("Invalid employee name");
		}
	}

	public void setSalary(double salary) {
		if (Double.isFinite(salary) && salary > 0) {
			this.salary = salary;
			System.out.println("Salary updated successfully");
		} else {
			System.out.println("Invalid salary");
		}
	}

	public double annualSalary() {
		return 12 * salary;
	}

	public double annualBonus() {
		return 0.1 * annualSalary();
	}

	public void displayDetails() {
		System.out.println("Employee ID: " + empId);
		System.out.println("Employee Name: " + name);
		System.out.println("Monthly Salary: " + salary);
		System.out.println("Annual Salary: " + annualSalary());
		System.out.println("Annual Bonus: " + annualBonus());
	}
}


// Manager Class
class Manager extends Employee {
	private int teamSize;

	public Manager(int empId, String name,
	               double salary, int teamSize) {
		super(empId, name, salary);
		this.teamSize = teamSize;
	}

	public int getTeamSize() {
		return teamSize;
	}

	public void setTeamSize(int teamSize) {
		if (teamSize >= 0) {
			this.teamSize = teamSize;
		} else {
			System.out.println("Invalid team size");
		}
	}

	@Override
	public double annualBonus() {
		return 0.2 * annualSalary();
	}

	@Override
	public void displayDetails() {
		super.displayDetails();
		System.out.println("Team Size: " + teamSize);
	}
}


// Department Class
class Department {
	private int deptId;
	private String deptName;
	private Employee[] employees;
	private int empCount;

	private static final int MAX_EMPLOYEES = 10;

	public Department(int deptId, String deptName) {
		this.deptId = deptId;
		this.deptName = deptName;
		this.employees = new Employee[0];
		this.empCount = 0;
	}

	// Add Employee or Manager
	public void addEmployee(Employee emp) {

		if (empCount >= MAX_EMPLOYEES) {
			System.out.println("Department is full");
			return;
		}

		if (searchEmployee(emp.getEmpId()) != null) {
			System.out.println("Employee ID already exists");
			return;
		}

		if (emp.getName() == null || emp.getName().isBlank()) {
			System.out.println("Invalid employee name");
			return;
		}

		if (!Double.isFinite(emp.getSalary()) ||
				emp.getSalary() <= 0) {
			System.out.println("Invalid salary");
			return;
		}

		if (emp instanceof Manager manager &&
				manager.getTeamSize() < 0) {
			System.out.println("Invalid team size");
			return;
		}

		employees = Arrays.copyOf(
				employees, employees.length + 1
		);

		employees[employees.length - 1] = emp;
		empCount++;

		System.out.println("Employee added successfully");
	}

	// Search Employee
	public Employee searchEmployee(int empId) {

		for (Employee emp : employees) {
			if (emp.getEmpId() == empId) {
				return emp;
			}
		}

		return null;
	}

	// Remove Employee
	public void removeEmployee(int id) {

		int index = -1;

		for (int i = 0; i < employees.length; i++) {
			if (employees[i].getEmpId() == id) {
				index = i;
				break;
			}
		}

		if (index == -1) {
			System.out.println("Employee not found");
			return;
		}

		Employee[] newEmployees =
				new Employee[employees.length - 1];

		int j = 0;

		for (int i = 0; i < employees.length; i++) {
			if (i != index) {
				newEmployees[j] = employees[i];
				j++;
			}
		}

		employees = newEmployees;
		empCount--;

		System.out.println("Employee removed successfully");
	}

	// Display All Employees
	public void displayAll() {

		if (empCount == 0) {
			System.out.println("No employees found");
			return;
		}

		for (Employee emp : employees) {
			emp.displayDetails();
			System.out.println("------------------------");
		}
	}

	// Update Employee Salary
	public void updateSalary(int id, double salary) {

		Employee emp = searchEmployee(id);

		if (emp == null) {
			System.out.println("Employee not found");
			return;
		}

		emp.setSalary(salary);
	}

	// Calculate Total Monthly Payroll
	public double totalMonthlyPayroll() {

		double total = 0;

		for (Employee emp : employees) {
			total += emp.getSalary();
		}

		return total;
	}

	// Calculate Total Annual Payroll
	public double totalAnnualPayroll() {
		return 12 * totalMonthlyPayroll();
	}

	// Calculate Total Annual Bonuses
	public double totalAnnualBonus() {

		double total = 0;

		for (Employee emp : employees) {
			total += emp.annualBonus();
		}

		return total;
	}

	// Display Department Details
	public void displayDeptDetails() {

		System.out.println("===== DEPARTMENT DETAILS =====");

		System.out.println("Department ID: " + deptId);
		System.out.println("Department Name: " + deptName);
		System.out.println("Employee Count: " + empCount);
		System.out.println("Maximum Capacity: " + MAX_EMPLOYEES);

		System.out.printf(
				"Monthly Payroll: Rs.%.2f%n",
				totalMonthlyPayroll()
		);

		System.out.printf(
				"Annual Payroll: Rs.%.2f%n",
				totalAnnualPayroll()
		);

		System.out.printf(
				"Annual Bonuses: Rs.%.2f%n",
				totalAnnualBonus()
		);

		System.out.printf(
				"Total Annual Cost: Rs.%.2f%n",
				totalAnnualPayroll() + totalAnnualBonus()
		);
	}
}


// Main Class
public class EmployeeManagementSystem {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Department dept = new Department(1, "Engineering");

		while (true) {

			System.out.println("""
                    
                    ===== EMPLOYEE MANAGEMENT SYSTEM =====
                    
                    1. Add Employee
                    2. Add Manager
                    3. Display All Employees
                    4. Search Employee
                    5. Remove Employee
                    6. Update Employee Salary
                    7. Calculate Monthly Payroll
                    8. Calculate Annual Bonuses
                    9. Display Department Details
                    0. Exit
                    """);

			System.out.print("Enter your choice: ");

			int choice = sc.nextInt();

			switch (choice) {

				// Add Employee
				case 1: {
					System.out.print("Enter Employee ID: ");
					int id = sc.nextInt();
					sc.nextLine();

					System.out.print("Enter Employee Name: ");
					String name = sc.nextLine();

					System.out.print("Enter Monthly Salary: ");
					double salary = sc.nextDouble();

					Employee emp = new Employee(
							id, name, salary
					);

					dept.addEmployee(emp);
					break;
				}

				// Add Manager
				case 2: {
					System.out.print("Enter Manager ID: ");
					int id = sc.nextInt();
					sc.nextLine();

					System.out.print("Enter Manager Name: ");
					String name = sc.nextLine();

					System.out.print("Enter Monthly Salary: ");
					double salary = sc.nextDouble();

					System.out.print("Enter Team Size: ");
					int teamSize = sc.nextInt();

					Manager manager = new Manager(
							id, name, salary, teamSize
					);

					dept.addEmployee(manager);
					break;
				}

				// Display All Employees
				case 3: {
					dept.displayAll();
					break;
				}

				// Search Employee
				case 4: {
					System.out.print("Enter Employee ID: ");
					int id = sc.nextInt();

					Employee emp = dept.searchEmployee(id);

					if (emp != null) {
						emp.displayDetails();
					} else {
						System.out.println("Employee not found");
					}

					break;
				}

				// Remove Employee
				case 5: {
					System.out.print("Enter Employee ID: ");
					int id = sc.nextInt();

					dept.removeEmployee(id);
					break;
				}

				// Update Employee Salary
				case 6: {
					System.out.print("Enter Employee ID: ");
					int id = sc.nextInt();

					if (dept.searchEmployee(id) == null) {
						System.out.println("Employee not found");
						break;
					}

					System.out.print("Enter New Salary: ");
					double salary = sc.nextDouble();

					dept.updateSalary(id, salary);
					break;
				}

				// Calculate Monthly Payroll
				case 7: {
					System.out.printf(
							"Total Monthly Payroll: Rs.%.2f%n",
							dept.totalMonthlyPayroll()
					);

					break;
				}

				// Calculate Annual Bonuses
				case 8: {
					System.out.printf(
							"Total Annual Bonuses: Rs.%.2f%n",
							dept.totalAnnualBonus()
					);

					break;
				}

				// Display Department Details
				case 9: {
					dept.displayDeptDetails();
					break;
				}

				// Exit Application
				case 0: {
					System.out.println("Exiting application...");
					sc.close();
					return;
				}

				// Invalid Choice
				default: {
					System.out.println("Invalid choice");
				}
			}
		}
	}
}
