/**this is package of oops
 * 
 */
package com.oops;

/**
 * we are creating a application of ATM we are using AtM interface
 */
public interface ATM {
	void withdraw(double amount);

	void deposite(double amount);

	void checkBalance();

}

class BankAccount {
	private double balance;
    BankAccount(double balance){
	this.balance=balance;
}
	public void withdraw(double amount) {
		if (amount <= balance) {
			balance -= amount;
			System.out.println("amount:"+amount +"withdraw");
		} else {
			System.out.println("insuffient balance");
		}

	}

	public void deposite(double amount) {
		if(amount>0) {
			balance+=amount;
			System.out.println("amount:"+amount+"deposite");
		}
	}
		public double getBalance() {
			return balance;
		}
	}

