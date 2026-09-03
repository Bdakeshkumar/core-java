package com.javaintroduction;

public class Bank {
	
	    static int AccountNumber = 1001;

	    int accountNumber;
	    String customerName;
	    double balance;

	    void Account(String name, double bal) {
	        accountNumber = AccountNumber++;
	        customerName = name;
	        balance = bal;
	    }

	  
	    void displayAccountDetails() {
	        System.out.println("Account Number : " + accountNumber);
	        System.out.println("Customer Name  : " + customerName);
	        System.out.println("Account Balance: " + balance);
	        System.out.println("---------------------------");
	    }
	


	    public static void main(String[] args) {
	        Bank acc1 = new Bank();
	        Bank acc2 = new Bank();
	        Bank acc3 = new Bank();

	        acc1.Account("Ravi ", 5000);
	        acc2.Account("Sneha ", 12000);
	        acc3.Account("Arjun ", 8500);

	        acc1.displayAccountDetails();
	        acc2.displayAccountDetails();
	        acc3.displayAccountDetails();
	    }
	}