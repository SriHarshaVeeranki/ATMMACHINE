package com.oops;

public class TestATM {

	public static void main(String[] args) {
		BankAccount myaccount=new BankAccount(5000);
		SBIATM acc=new SBIATM(myaccount);
		acc.checkBalance();
		acc.withdraw(2000);
		acc.checkBalance();
		acc.deposite(3000);
		acc.checkBalance();

	}

	
	}


