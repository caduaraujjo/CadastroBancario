package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Account;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		Account account;
		
		System.out.print("Enter account number: ");
		int number = sc.nextInt();
		
		System.out.print("Enter account holder: ");
		String holder = sc.next();
		
		System.out.print("Is there na initial deposit (y/n)?");
		char response = sc.next().charAt(0);
		
		if(response ==  'y') {
			System.out.print("Enter initial deposit value: ");
			double balance = sc.nextDouble();
			account = new Account(number, holder, balance);
			;
			
		}
		else {
			account = new Account(number, holder);
		}
		
		System.out.println();
		System.out.print("Account data: ");
		System.out.print(account);
		
		System.out.println();
		System.out.print("Enter a deposit velue: ");
		double amount = sc.nextDouble();
		account.deposit(amount);
		System.out.print("Updated account data: ");
		System.out.print(account);
		
		System.out.println();
		System.out.print("Enter a withdraw value: ");
		amount = sc.nextDouble();
		account.withdraw(amount);
		System.out.print("Updated account data: ");
		System.out.print(account);
		
		sc.close();	
	}
}
