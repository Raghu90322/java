package com.kstudy;

import java.util.Scanner;

public class UserLogin {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter Correct Password in three Attempts");
		String userName = "vcube";
		String enterUserName;
		String validPassword = "vcube123";
		String enteredPassword;
		boolean login = false;
		int attempt = 0;

		do {
			System.out.println("Enter UserName");
			enterUserName = sc.next();
			System.out.println("Enter password");
			enteredPassword = sc.next();

			if (enteredPassword.equals(validPassword)&& 
				enterUserName.equals(userName)) {
					
				System.out.println("login Successful");
				login = true;
			} else {
				attempt++;

				System.out.println(" Entered UserName Or Password is Incorrect ");
				System.out.println("Try Again");

				if (attempt == 3) {
					System.out.println("Account Locked");
				}
			

			}
		} while (attempt < 3 && login == false);
		sc.close();

	}

}
