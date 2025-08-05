package JavaPrograms;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the num1");
		double num1 = scan.nextDouble();
		System.out.println("Enter the num2");
		double num2 = scan.nextDouble();
		
		System.out.println("1.Addition");
		System.out.println("2.Subtraction");
		System.out.println("3.Multiplication");
		System.out.println("4.Division");
		System.out.println("Enter the choice");
		int choice = scan.nextInt();
	if(choice == 1)
	{ 
		System.out.println("Addition" +(num1+num2));
	}
	else if (choice==2) {
		System.out.println("Subtraction "+(num1-num2));
	}
	else if (choice ==3) {
		
		System.out.println("Multiplication "+(num1*num2));
	
	} else if(choice ==4) {
		if (num2==0) {
			System.out.println("division not possible");
		}
		else {
		System.out.println("Division  "+ (num1/num2));
	} }
	
		else {
			System.out.println("not a valid choice");
		}
	
	}

}
