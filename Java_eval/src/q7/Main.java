package q7;

import java.util.Scanner;

public class Main {
	private static final String DB_USERNAME = "pqr";
	private static final String DB_PASSWORD = "admin123";
	private static final String DB_ROLE = "ADMIN";

	public static boolean authenticate(String username, String password) {
		return DB_USERNAME.equals(username) && DB_PASSWORD.equals(password);
	}

	public static void authorize(String role) {
		if ("ADMIN".equalsIgnoreCase(role)) {
			System.out.println("Authorization successful: Full access granted (Read, Write, Delete).");
		} else if ("USER".equalsIgnoreCase(role)) {
			System.out.println("Authorization successful: Limited access granted (Read only).");
		} else {
			System.out.println("Authorization failed: No valid role assigned.");
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter username: ");
		String inputUser = sc.nextLine();

		System.out.print("Enter password: ");
		String inputPass = sc.nextLine();

		if (authenticate(inputUser, inputPass)) {
			System.out.println("Authentication successful! Welcome, " + inputUser + ".");
			authorize(DB_ROLE);
		} else {
			System.out.println("Authentication failed: Invalid username or password.");
		}

		sc.close();
	}
}