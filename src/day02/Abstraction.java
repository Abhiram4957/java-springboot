package day02;


abstract class Shape{
	abstract double area();
	abstract double perimeter();
	public void displayDetails(){
		System.out.printf("Area:%.2f%n",area());
		System.out.printf("Perimeter:%.2f%n",perimeter());
		System.out.println();
	};
}
class Circle extends Shape{
	private double radius;
	public Circle(double radius){
		this.radius=radius;
	}
	@Override
	public double area(){
		return (Math.PI*(radius*radius));
	};
	@Override
	public double perimeter(){
		return (2*Math.PI*radius);
	}
}

class Rectangle extends Shape{
	double length;
	double breadth;
	public Rectangle(double length, double breadth){
		this.length=length;
		this.breadth=breadth;
	}
	public double area(){
		return (length*breadth);
	};
	public double perimeter(){
		return (2*(length+breadth));
	}
}

class Triangle extends Shape{
	double a;
	double b;
	double c;
	public Triangle(double a,double b, double c){
		this.a=a;
		this.b=b;
		this.c=c;
	}
	public double area(){
		double s= (a+b+c)/2;
		double ar=Math.sqrt(s*(s-a)*(s-b)*(s-c));
		return ar;
	};
	public double perimeter(){
		return (a+b+c);
	}
}

public class Abstraction {
	public static void main(String[] args) {
		Shape s1 = new Circle(5);
		Shape s2 = new Rectangle(10, 5);
		Shape s3 = new Triangle(3, 4, 5);

		s1.displayDetails();
		s2.displayDetails();
		s3.displayDetails();
	}
}

