package com.langfundamentals.methods;

public class Bank {

	double balance=5000;
	
	void checkBalance() {
		System.out.println("the available balance is:"+ balance);
	}
	void deposit(double amount) {
		System.out.println(" amount deposited:"+amount);
		balance=balance + amount;//double balance=this.balance+amount;
		checkBalance();
	}
	void withdraw(double amount) {
		balance=balance-amount;
		System.out.println("the amount withdraw is:" + amount);
		checkBalance();
	}
	public static void main(String[] args) {
		System.out.println("***********main method started*********");
		Bank b= new Bank();
		b.checkBalance();
		b.deposit(2000);
	
		b.withdraw(1000);
	

	}

}
