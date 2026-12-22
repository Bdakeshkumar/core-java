package com.logicalstatements.loops;

import java.util.Scanner; 

public class LoopHappyNumber {


		    static boolean isHappyNumber(int num) {

		        while (num != 1 && num != 4) {

		            int sum = 0;

		            while (num > 0) {

		                int digit = num % 10;
		                sum = sum + (digit * digit);
		                num = num / 10;
		            }

		            num = sum;
		        }

		        return num == 1;
		    }

		    public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);

		        System.out.println("Enter a number:");
		        int num = sc.nextInt();

		        if (isHappyNumber(num)) {
		            System.out.println(num + " is a Happy Number");
		        } else {
		            System.out.println(num + " is Not a Happy Number");
		        }

		        sc.close();
		    }
}
