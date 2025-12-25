package com.controllers;

import java.util.Scanner;
import com.controllers.*;
import com.pg.User;
public class registrationService {
	public static void registerUser(Scanner sc) {
		System.out.println("--------New User Registration--------");
		System.out.println("Enter User Name:");
		String name=sc.next();
		System.out.println("Enter Email: ");
		String email=sc.next();
		System.out.println("Enter Password: ");
		String password=sc.next();
		System.out.println("Enter Mobile Number: ");
		long mobile=sc.nextLong();
		System.out.println(" 1.Admin \n 2.Owner \n 3.Tenant \n 4.Staff \n Choice");
		int Choice=sc.nextInt();
		String type = null;
		switch(Choice) {
		case 1: type="Admin";
				break;
		case 2:
			type="Owner";
			break;
		case 3:type="Tenant";
				break;
		case 4:
			type="Staff";
			break;
		default:
			System.out.println("Invalid User Type");
		};
		
		int UserID=UserData.generateUserID(); 
		
		User user=new User(
				UserID,
				name,
				email,
				password,
				mobile,
				type,
				"Pending"
				);
	UserData.addUser(user);
	System.out.println("--------Registration Successful--------");
	System.out.println("Your UserID: "+UserID);
	System.out.println("Status: Pending ( Waiting for Admin Approval)");
	}
}
