package com.javaintroduction;

public class Movie {

	static String industryName;

	int movieId;
	String movieName;

	public static void main(String[] args) {
		Movie m = new Movie();
		m.movieId = 101;
		m.movieName = "pushpa";
		System.out.println(m.movieId);
		System.out.println(m.movieName);
		System.out.println(industryName);
		System.out.println("---------------------------");
		
		Movie m1 = new Movie();
		m1.movieId = 102;
		m1.movieName = "RRR";
		industryName="bollywood";
		System.out.println(m1.movieId);
		System.out.println(m1.movieName);
		System.out.println(industryName);
	}
	static {
		System.out.println("how was the movie?");
	}
}
