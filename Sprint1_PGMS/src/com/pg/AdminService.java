package com.pg;

import java.util.Scanner;

public class AdminService {
	public static void adminMenu(Scanner sc) {
		System.out.println("\n--------Admin Menu--------");
		System.out.println(" 1.Approve Registration \n 2.View Complaints \n 3.Archive Data \n Chose Choice: ");
		int option=sc.nextInt();
		switch(option) {
			case 1:
				System.out.println("Registration Approved");
				break;
			case 2:
				System.out.println("Displaying Complaints");
				break;
			case 3:
				System.out.println("Archived Data older than 6 months");
				break;
			default:
				System.out.println("Invalid Choice");
				
		}				
	}
}
