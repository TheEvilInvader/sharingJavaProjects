package Calculator;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		System.out.println("Welcome to my Calculator");
		System.out.println("Please select a number for the operation you want");
		System.out.println("1. Addition");
		System.out.println("2. Subtraction");
		System.out.println("3. Multiplication");
		System.out.println("4. Division");
		Scanner scanner = new Scanner(System.in);
		Calculator calculator = new Calculator();
		int choice = scanner.nextInt();
		System.out.println("Now enter two numbers");
		int num1 = scanner.nextInt();
		int num2 = scanner.nextInt();
		switch (choice) {
			case 1:
				System.out.println("Result: " + (calculator.add(num1, num2)));
				break;
			case 2:
				System.out.println("Result: " + (calculator.subtract(num1, num2)));
				break;
			case 3:
				System.out.println("Result: " + (calculator.multiply(num1, num2)));
				break;
			case 4:
				try {
					System.out.println("Result: " + (calculator.divide(num1, num2)));
				} catch (ArithmeticException e) {
					System.out.println(e.getMessage());
				}
				break;
			default:
				System.out.println("Invalid choice");
				break;
		}
		scanner.close();
	}
}