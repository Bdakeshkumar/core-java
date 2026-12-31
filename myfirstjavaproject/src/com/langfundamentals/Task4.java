// date:02-07-2026
package com.langfundamentals;

public class Task4 {
	static String a = "1000";
	static Character c=10;
	static float f=10.50f;
	//static String s1 = "30.0";

	public static void main(String[] args) {
		Task4 t = new Task4();
		System.out.println(" main method started");
		System.out.println(Integer.parseInt(a));
		System.out.println(Double.parseDouble(a));
		System.out.println(Boolean.parseBoolean(a));
		System.out.println(Character.toString(c));
		String sum;
		sum=a+c;
		System.out.println(sum);


		
	}
}
