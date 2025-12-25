package com.pg;

import java.util.Scanner;

public class OwnerService {
	public static void ownerMenu(Scanner sc) {
		System.out.println("\n--------Owner Menu--------");
		System.out.println(" 1.Add PG Property \n 2.Assign Room \n 3.View Payment Reports\n 4.PG Deletion Request \n Chose Choice: ");
		int option=sc.nextInt();
		switch(option) {
			case 1:
				System.out.println("PG Property Added");
				break;
			case 2:
				System.out.println("Room assigned to tenent");
				break;
			case 3:
				System.out.println("Showing payment reports....");
				break;
			case 4:
				System.out.println("PG delete Request Raised");
			default:
				System.out.println("Invalid Owner Choice");
				
		}	
	}
	
}
