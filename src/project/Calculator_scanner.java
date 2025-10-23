package project;

import java.util.Scanner;

public class Calculator_scanner {
	public static void main(String[] args) {
		
		int a,b;
		
		System.out.println("Gib hier deine Rechnung ein!");
		
		Scanner input_a = new Scanner(System.in);
		a = input_a.nextInt();
		
		String operator;
		Scanner input_operator = new Scanner(System.in);
		operator = input_operator.nextLine();
		
		Scanner input_b = new Scanner(System.in);
		b = input_b.nextInt();
		
		int sum;
		int difference;
		int product;
		int quotient;
		
		System.out.println(operator);
		
		if(operator.equals("+")) {
			sum = a+b;
			System.out.println("Summe: " + sum);
		} else { 
			if(operator.equals("-")) {
				difference = a-b;
				System.out.println("Differenz: " + difference);
			} else {
				if(operator.equals("*")) {
					product = a*b;
					System.out.println("Produkt: " + product);
				} else {
					if(operator.equals("/")) {
						quotient = a/b;
						System.out.println("Quotient: " + quotient);
					}
				}
			}
			
		}
	}
}