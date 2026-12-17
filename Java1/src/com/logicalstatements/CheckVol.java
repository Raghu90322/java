package com.logicalstatements;

import java.util.Scanner;

public class CheckVol {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String s = "";
		do {
			System.out.println("Enter character");
			char ch = sc.next().charAt(0);
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'e' || ch == 'A' || ch == 'E' || ch == 'I'
					|| ch == 'O' || ch == 'U') {
				System.out.println(ch + " Is a Vowel");
			} else {
				System.out.println(ch + " Is a Consonant");
			}
			System.out.println("Do you want to conntinue ..? Ckick Y for Yes N for No");
			s = sc.next();
		} while (s.equalsIgnoreCase("y"));
		sc.close();

	}

}
