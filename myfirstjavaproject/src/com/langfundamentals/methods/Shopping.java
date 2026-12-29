package com.langfundamentals.methods;

public class Shopping {
	
	void addItems(String itemName, int quantity) {
		System.out.println(" name of purchased item is:" + itemName);
		System.out.println(" no of  items purchased:" + quantity);

	}

	public static void main(String[] args) {
		Shopping s= new Shopping();
		s.addItems("laptop", 10);
	}

}
