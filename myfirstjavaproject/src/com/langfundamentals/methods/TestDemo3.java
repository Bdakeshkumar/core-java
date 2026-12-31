package com.langfundamentals.methods;

import java.util.Scanner;

public class TestDemo3 {

	public static void main(String[] args) {
// in java if we want to create an object, we need a constructor.
		// the below class object created with the help of default constructor.
		TestDemo3 t = new TestDemo3();

// the below class object created with the help of default constructor.
		String s = new String();

//here, java compiler will not create default constructor, if the class contains any other constructors
// so, here we must need to pass expected values for constructor
		Scanner sc = new Scanner(System.in);

		System.out.println("enter first name");
		String fname = sc.nextLine();

		System.out.println("enter last name");
		String lname = sc.nextLine();

		System.out.println("enter age");
		int age = sc.nextInt();

		System.out.println("enter height");
		float height = sc.nextFloat();

		System.out.println("enter your weight");
		double weight = sc.nextDouble();

		System.out.println("enter your city name");
		String city = sc.next();

		System.out.println("Enter your school name");
		String sclName = sc.next();

		System.out.println("Enter your college name");
		String clgName = sc.next();

		System.out.println("Enter your favourite cricketer name");
		String cricName = sc.next();

		System.out.println("Enter your Branch name");
		String branch = sc.next();

		System.out.println("Enter your country name");
		String countryName = sc.next();

		System.out.println("Enter your mobile network");
		String network = sc.next();

		System.out.println("Enter your marks percentage");
		double marksPer = sc.nextDouble();

		System.out.println("Enter no .of subjects");
		int pin = sc.nextInt();

		System.out.println("Enter pincode");
		int sub = sc.nextInt();

		System.out.println("Enter no. of Students");
		int std = sc.nextInt();

		System.out.println("Enter apartment number");
		int aprt = sc.nextInt();

		System.out.println("Enter year of passed ");
		int yop = sc.nextInt();

		System.out.println("Enter product quantity");
		int qua = sc.nextInt();

		System.out.println("Enter cricket score");
		int cri = sc.nextInt();

		System.out.println("Enter body temparature");
		float temp = sc.nextFloat();

		System.out.println("Enter height");
		float hei = sc.nextFloat();

		System.out.println("Enter Attendance");
		float att = sc.nextFloat();

		System.out.println("Enter Rainfall");
		float rain = sc.nextFloat();

		System.out.println("Enter Discount");
		float dis = sc.nextFloat();

		System.out.println("Enter Bank Balance");
		double bal = sc.nextDouble();

		System.out.println("Enter expenditure");
		double exp = sc.nextDouble();

		System.out.println("Enter salary");
		double sal = sc.nextDouble();

		System.out.println("Enter rent");
		double ren = sc.nextDouble();

		System.out.println("Enter savings");
		double sav = sc.nextDouble();

		System.out.println("Enter electricity bill");
		double ele = sc.nextDouble();

		System.out.println("Enter distance between hostel and clg");
		double hos = sc.nextDouble();

		System.out.println("Enter Grade");
		char ch = sc.next().charAt(0);

		System.out.println("Enter Section");
		char sec = sc.next().charAt(0);

		System.out.println("Enter Category");
		char cate = sc.next().charAt(0);

		System.out.println("Enter Gender");
		char gender = sc.next().charAt(0);

		System.out.println("Enter blood group");
		char grp = sc.next().charAt(0);

		System.out.println("is student passed");
		boolean study = sc.nextBoolean();

		System.out.println("is employee active? ");
		boolean empAct = sc.nextBoolean();

		System.out.println("is account verified");
		boolean accVerify = sc.nextBoolean();

		System.out.println("has driving licence");
		boolean drivLic = sc.nextBoolean();

		System.out.println("is vaccinated");
		boolean vacc = sc.nextBoolean();

		System.out.println("is product available?");
		boolean prod = sc.nextBoolean();

		// call by value
		t.apartment(aprt);
		t.attendance(att);
		t.bank(bal);
		t.branch(branch);
		t.blood(grp);
		t.category(cate);
		t.cityInfo(city);
		t.college(clgName);
		t.country(countryName);
		t.cricketer(cricName);
		t.cricScore(cri);
		t.discount(dis);
		t.distance(dis);
		t.electricity(ele);
		t.expenditure(exp);
		t.grade(ch);
		t.gender(gender);

		t.getName(fname, lname);
		t.getAge(age);
		t.getHeight(height);
		t.getWeight(weight);
		t.cityInfo(city);
		t.school(sclName);
		t.subjects(sub);
		t.savings(sav);
		t.section(sec);

	}

	void getName(String fname, String lname) {
		System.out.println("full name is:" + fname + " " + lname);
	}

	void getAge(int age) {
		System.out.println("Age is: " + age);
	}

	void getHeight(float height) {
		System.out.println("height is:" + height);
	}

	void getWeight(double weight) {
		System.out.println("weight is: " + weight);
	}

	void cityInfo(String city) {
		System.out.println("city info is:" + city);
	}

	void school(String scl) {
		System.out.println("school:" + scl);

	}

	void college(String clg) {
		System.out.println("college" + clg);

	}

	void branch(String branch) {
		System.out.println("Branch:" + branch);

	}

	void cricketer(String cri) {
		System.out.println("cricketer :" + cri);

	}

	void country(String country) {
		System.out.println("country name" + country);
	}

	void netWork(String net) {
		System.out.println("network is:" + net);
	}

	void subjects(int sub) {
		System.out.println("no.of subjects:" + sub);

	}

	void pincode(int pin) {
		System.out.println("pincode:" + pin);

	}

	void students(int std) {
		System.out.println("no.of students:" + std);

	}

	void apartment(int apt) {
		System.out.println("appartment:" + apt);

	}

	void yearOfPass(int yop) {
		System.out.println("year of passout:" + yop);

	}

	void product(int quantity) {
		System.out.println("product quantity:" + quantity);

	}

	void cricScore(int score) {
		System.out.println("Cricket Score:" + score);

	}

	void temparature(float temp) {
		System.out.println("body temparature:" + temp);

	}

	void attendance(float att) {
		System.out.println("attendance:" + att);

	}

	void discount(float dis) {
		System.out.println("discount:" + dis);

	}

	void rainfall(float rain) {
		System.out.println("rainfall is:" + rain);

	}

	void bank(double bal) {
		System.out.println("bank balance is:" + bal);

	}

	void expenditure(double exp) {
		System.out.println("expenditure is:" + exp);

	}

	void salary(double sal) {
		System.out.println("salary:" + sal);
	}

	void rent(double rent) {
		System.out.println("rent:" + rent);

	}

	void savings(double save) {
		System.out.println("savings:" + save);

	}

	void electricity(double ele) {
		System.out.println("electricity bill:" + ele);

	}

	void distance(double dist) {
		System.out.println("distance between hostel and college:" + dist);

	}

	void student(boolean pass) {
		System.out.println("is student passed: " + pass);
	}

	void employee(boolean active) {
		System.out.println("is employee active: " + active);
	}

	void account(boolean verified) {
		System.out.println("is account verified: " + verified);
	}

	void licence(boolean issued) {
		System.out.println("is licence: " + issued);
	}

	void product(boolean product) {
		System.out.println("is product availale: " + product);
	}

	void vaccination(boolean vaccination) {
		System.out.println("is vaccinated: " + vaccination);
	}

	void grade(char grade) {
		System.out.println("enter your Grade: " + grade);
	}

	void section(char section) {
		System.out.println("enter your section: " + section);
	}

	void category(char category) {
		System.out.println("enter your category: " + category);
	}

	void blood(char blood) {
		System.out.println("enter your Blood group: " + blood);
	}

	void gender(char gender) {
		System.out.println("enter your Gender: " + gender);
	}
}
