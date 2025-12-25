package com.controllers;

import java.util.Scanner;

import com.pg.AdminService;
import com.pg.OwnerService;
import com.pg.StaffService;
import com.pg.TenentService;
import com.Main.*;

public class Login {
	public static void loginUser(Scanner sc){
		int UChoice;
		while(true){
			System.out.println("--------Welcome To PG Management System--------");
			System.out.println("Enter User Type: ");
			System.out.println(" 1.Admin \n 2.Owner \n 3.Tenant \n 4.Staff \n 5.Exit");
			UChoice=sc.nextInt();
			switch(UChoice) {
			case 1:AdminService.adminMenu(sc);
				break;
			case 2:OwnerService.ownerMenu(sc);
				   break;
			case 3:TenentService.tenantMenu(sc);
				   break;
			case 4:StaffService.staffMenu(sc);
				   break;
			case 5:System.out.println("Thank You");
				   Main.main(null);
			   	   break;
			default:System.out.println("Invalid Choice");
			};
		}

	}
	
}
