
package day01;

import java.util.Scanner;

public class Calculator {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\n===== JAVA CALCULATOR =====");
			System.out.println("1. Addition");
			System.out.println("2. Subtraction");
			System.out.println("3. Multiplication");
			System.out.println("4. Division");
			System.out.println("5. Modulus");
			System.out.println("6. Exit");

			System.out.print("Enter choice: ");
			int input = sc.nextInt();

			if (input == 6) {
				System.out.println("Exiting calculator...");
				break;
			}

			if (input < 1 || input > 6) {
				System.out.println("Choose a valid option");
				continue;
			}

			System.out.print("Enter first number: ");
			double a = sc.nextDouble();

			System.out.print("Enter second number: ");
			double b = sc.nextDouble();

			switch (input) {
				case 1:
					System.out.println("Result: " + (a + b));
					break;

				case 2:
					System.out.println("Result: " + (a - b));
					break;

				case 3:
					System.out.println("Result: " + (a * b));
					break;

				case 4:
					if (b == 0) {
						System.out.println("Cannot divide by zero");
					} else {
						System.out.println("Result: " + (a / b));
					}
					break;

				case 5:
					if (b == 0) {
						System.out.println("Cannot perform modulus by zero");
					} else {
						System.out.println("Result: " + (a % b));
					}
					break;

				default:
					System.out.println("Invalid option");
			}
		}

		sc.close();
	}
}
