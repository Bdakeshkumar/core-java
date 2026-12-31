//Date:02-07-2026
package com.langfundamentals;

import java.math.BigInteger;

class Study{
	public static final String Address = null;
	int sage;
	String sname;
}
class Address{
	static String city;
}
public class TestDataTypesDemo3 {

	public static void main(String[] args) {

		String sname="dakesh";
		BigInteger b= new BigInteger("987654567876598765");
		 
		Study s= new Study();
		Address.city="hyd";
		s.sage=23;
		s.sname="suresh";
		System.out.println(s.sage);
		System.out.println(s.sname);
		
		Study s1= new Study();
		s1.sage=21;
		s1.sname="ramesh";
		System.out.println(s1.sage);
		System.out.println(s1.sname);
		
		
	}

}
