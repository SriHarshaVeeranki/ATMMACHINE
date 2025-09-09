package com.oops;

public class SBIATM implements ATM {
	private BankAccount account;

	public SBIATM(BankAccount myaccount) {
		this.account=myaccount;
	}

	@Override
	public void withdraw(double amount) {
		account.withdraw(amount);
		System.out.println("withdraw is successful");
	}

	@Override
	public void deposite(double amount) {
		account.deposite(amount);
		System.out.println("deposite is successful");
	}

	@Override
	public void checkBalance() {
		System.out.println(account.getBalance());
	}
		
	}
