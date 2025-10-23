package project;

import java.util.Scanner;

public class Calculator_scanner_boolean {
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
		
		boolean check_plus = operator.equals("+");
		boolean check_minus = operator.equals("-");
		boolean check_mal = operator.equals("*");
		boolean check_geteilt = operator.equals("/");
		
		if(check_plus) {
			sum = a+b;
			System.out.println("Summe: " + sum);
		} else { 
			if(check_minus) {
				difference = a-b;
				System.out.println("Differenz: " + difference);
			} else {
				if(check_mal) {
					product = a*b;
					System.out.println("Produkt: " + product);
				} else {
					if(check_geteilt) {
						quotient = a/b;
						System.out.println("Quotient: " + quotient);
					}
				}
			}
			
		}
	}
}