package com.wipro.bank.main;

import java.util.Scanner;

import com.wipro.bank.service.BankService;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter Tenure(5 or 10)");
		int tenure = sc.nextInt();
		
		System.out.println("Enter Priniciple(>500)");
		float principal = sc.nextFloat();
		
		System.out.println("Enter Age");
		int age = sc.nextInt();
		
		System.out.println("Enter Gender");
		sc.nextLine();
		String gender = sc.nextLine();


		
		BankService b1=new BankService();
		
		b1.calculate(principal,tenure,age,gender) ;
		
		sc.close();
		
		
	}

}
