package com.pg;

import java.util.Scanner;

public class TenentService {
	public static void tenantMenu(Scanner sc) {
		System.out.println("\n--------Tenent Menu--------");
		System.out.println(" 1.View Available Rooms \n 2.pay Rent \n 3.Raise Complaint \n Chose Choice: ");
		int option=sc.nextInt();
		switch(option) {
			case 1:
				System.out.println("Available Rooms");
				break;
			case 2:
				System.out.println("Rent Paid Successfully");
				break;
			case 3:
				System.out.println("Complaint Raised");
				break;
			default:
				System.out.println("Invalid Tenent Choice");
		}				
	}
}
