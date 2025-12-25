package com.Main;

import com.controllers.*;
import java.util.Scanner;
import com.pg.AdminService;
import com.pg.OwnerService;
import com.pg.TenentService;
import com.pg.StaffService;
public class Main {
	public static void main(String[] args) {
		
		UserData.loadDemoUsersData();
		Scanner sc=new Scanner(System.in);
		int UChoice;
		while(true){
			System.out.println("--------Welcome To PG Management System--------");
			System.out.println(" 1.Register \n 2.Login \n 3.Exit");
			UChoice=sc.nextInt();
			switch(UChoice) {
			case 1:
				registrationService.registerUser(sc);
				break;
			case 2:
				Login.loginUser(sc);
				break;
			case 3:
				System.out.println("Exiting...");break;
			default:
				System.out.println("Invalid Choice");
			}
		}

	}

}
