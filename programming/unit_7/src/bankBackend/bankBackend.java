package bankBackend;

import java.security.SecureRandom;

public class bankBackend {
	private String name;
	private String accountNumber;
	private double savings;
	static public int account = 0;

	public bankBackend(String name) {
		this.name = name;
		this.accountNumber = generateAccountNumber();
		this.savings = 0;
		account++;
	}

	private String generateAccountNumber() {

		SecureRandom random = new SecureRandom();

		String account = "ES";

		for (int i = 0; i < 22; i++) {
			account += random.nextInt(10);
		}
		return account;
	}

	public void depositMoney(double amount) {
		if (amount > 0) {
			savings += amount;
			System.out.println("Money deposited");
		} else {
			System.out.println("A deposit must be greater than 0");
		}
	}
	
	public void withdrawMoney(double amount) {
		if (amount <= savings && amount > 0) {
			savings = savings - amount;
			System.out.println("Money withdrawn");
		} else {
			System.out.println("You cannot withdraw more money than what you actually have saved, today's not your lucky day");
		}
	}
	
	public void showAccount() {
		System.out.println(name);
		System.out.println(accountNumber);
		System.out.println(savings);
	}

}
