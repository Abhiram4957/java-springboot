package day02;

class Person{
	private String name;
	private int age;
	public Person(String name, int age){
		this.name=name;
		this.age=age;
	}
	public void displayPersonDetails(){
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
	}
}
class Employee extends Person{
	private int employeeId;
	private double salary;

	public Employee(String name,int age, int employeeId, double salary){
		super(name,age);
		this.employeeId=employeeId;
		this.salary=salary;
	}
	public void displayEmployeeDetails(){
		super.displayPersonDetails();
		System.out.println("Employee Id:"+employeeId);
		System.out.println("Salary:"+salary);

	}
}
class Developer extends Employee{
	private String programmingLanguage;
	private int experience;
	public Developer(String name,int age, int employeeId, double salary, String programmingLanguage,int experience){
		super(name, age, employeeId, salary);
		this.programmingLanguage=programmingLanguage;
		this.experience=experience;
	}
	public void displayDeveloperDetails(){
		super.displayEmployeeDetails();
		System.out.println("Programming language:"+programmingLanguage);
		System.out.println("Experience:"+experience);
	}
	public void writeCode(){
		System.out.println("Writing code in "+programmingLanguage);
	}
}

public class Multilevel {
	public static void main(String[] args) {
		Developer dev = new Developer("Abhiram", 22, 101, 40000, "Java", 1);
		dev.displayDeveloperDetails();
		dev.writeCode();
	}
}
