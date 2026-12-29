//No Return Type - With Arguments
package com.langfundamentals.methods;

public class Task2 {


		String planName="unlimited 299";
		String valididty="28 days";
		String data="1.5GB/day";
		String calls="unlimited";

		void rechargePlans() {
			System.out.println("current recharge plans are");
			System.out.println("planName:"+planName);
			System.out.println("valididty:"+valididty);
			System.out.println("data:"+data);
			System.out.println("calls:"+calls);
	}
		void recharge(double amount) {
			System.out.println("recharge amount is:"+ amount);

			System.out.println("recharge successful");
		}
	public static void main(String[] args) {
		Task2 t = new Task2();
		t.rechargePlans();
		t.recharge(299);
		
	}

}
