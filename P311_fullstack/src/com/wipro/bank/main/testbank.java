package com.wipro.bank.main;

import java.util.Scanner;

import com.wipro.bank.service.bankservice;

public class testbank {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int tenure=sc.nextInt();
		int principle=sc.nextInt();
		int age=sc.nextInt();
		String gender=sc.next();
		bankservice b1=new bankservice();
		b1.calculate(principle, tenure, age, gender);
	}

}
