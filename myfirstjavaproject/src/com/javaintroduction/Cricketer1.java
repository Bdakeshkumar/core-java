package com.javaintroduction;

public class Cricketer1 {

	static String cname;
	static int cid;
	String playerName;
	int jerseyNo;
	public static void main(String[] args) {
		
		cname="INDIA";
		cid=91;
		Cricketer1 Cri = new Cricketer1();
		Cri.jerseyNo=18;
		Cri.playerName= "Virat Kohli";
		
		System.out.println("country ID is:"+cid);
		System.out.println("country Name is:" +cname);
		System.out.println("jersey number is:" + Cri.jerseyNo);
		System.out.println("player Name is" + Cri.playerName);
		 
		String cname="Bharath";
		int cid= 92;
		Cri.jerseyNo=1;
		Cri.playerName="KL Rahul";
		System.out.println("country ID is:"+cid);
		System.out.println("country Name is:" +cname);
		System.out.println("jersey number is:" + Cri.jerseyNo);
		System.out.println("player Name is" + Cri.playerName);
		
		Cri.jerseyNo=21;
		Cri.playerName="Rajat Patidhar";
		System.out.println("country ID is:"+cid);
		System.out.println("country Name is:" +cname);
		System.out.println("jersey number is:" + Cri.jerseyNo);
		System.out.println("player Name is:" + Cri.playerName);
		
	}

}
