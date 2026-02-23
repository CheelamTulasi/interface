package com.inf;

import java.util.Scanner;

public class UserInterface1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the customer name");
		String name=sc.nextLine();
		
		System.out.println("Enter the street name");
		String street=sc.nextLine();
		
		System.out.println("Enter the phone number");
		String phoneNumber=sc.nextLine();
		
		System.out.println("Enter the bill amount");
		double amount=Double.parseDouble(sc.nextLine());
		
		
		System.out.println("Enter the distance");
		int dist=Integer.parseInt(sc.nextLine());
		
		CustomerDetails cd=new CustomerDetails(name,street,phoneNumber,amount,dist);
		
		System.out.println("Customer Name:"+cd.getCustomerName());
		System.out.println("Phone Number:"+cd.getPhoneNumber());
		System.out.println("Street Name:"+cd.getStreetName());
		System.out.println("Bonus points:"+cd.calculateBonusPoints());
		System.out.println("Delivery Charges:"+cd.calculateBonusPoints());
		
		sc.close();
	}

}
