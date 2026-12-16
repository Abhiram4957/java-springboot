package day02;
import java.util.Scanner;

class Rectangle1{
	private int length;
	private int breadth;

	public Rectangle1(int length, int breadth){
		this.length=length;
		this.breadth=breadth;
	}
	public int area(){
		return length*breadth;
	}
	public int perimeter(){
		return 2*(length+breadth);
	}
}

public class Methods {
	public static void main(String[] args) {
		//Scanner sc= new Scanner(System.in);
		Rectangle1 rectangle1= new Rectangle1(10,5);
		/*System.out.println("enter length:");
		rectangle1.length = sc.nextInt();
		System.out.println("enter breadth:");
		rectangle1.breadth = sc.nextInt();*/
		System.out.println("AREA:"+ rectangle1.area());
		System.out.println("Perimeter:"+ rectangle1.perimeter());
	}
}
