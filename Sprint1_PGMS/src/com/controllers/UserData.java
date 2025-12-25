package com.controllers;

import java.util.HashMap;

import com.pg.User;

public class UserData {
	private static HashMap<Integer,User> users=new HashMap<Integer,User>();
	private static int idCounter=1000;
	static int generateUserID() {
		return ++idCounter;
	}
	public static HashMap<Integer, User> getUsers() {
		return users;
	}

	public static void addUser(User user) {
		users.put(user.getUserID(),user);
	}
	public static User getUser(int UserID) {
		return users.get(UserID);
	}
	
	
	public static boolean userExists(int UserID) {
		return users.containsKey(UserID);
	}
	
	
	public static void loadDemoUsersData() {
		addUser(new User(1,"Sai Ram","sairam@mail.com","123456789sairam",99999999999L, "Admin","Approved"));
		addUser(new User(2,"RamaKrishna","ramakrishna@mail.com","123456789rk",99999999998L, "PGOwner","Approved"));
		addUser(new User(3,"Surya","surya@mail.com","123456789surya",99999999997L, "Tenent","Approved"));
		addUser(new User(4,"Mohan","mohan@mail.com","123456789mohan",99999999996L, "Staff","Approved"));
	}
}
