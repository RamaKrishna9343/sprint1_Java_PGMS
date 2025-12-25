package com.pg;

import java.util.Scanner;

public class StaffService {
	public static void staffMenu(Scanner sc) {
		System.out.println("\n--------Staff Menu--------");
		System.out.println("1.View Assigned Tasks \n 2.Update Task \n Chose Choice: ");
		int option=sc.nextInt();
		switch(option) {
			case 1:
				System.out.println("Displaying Tasks....");
				break;
			case 2:
				System.out.println("Task Status Updated");
				break;
			default:
				System.out.println("Invalid Staff Choice");
				
		}				
	}
}
