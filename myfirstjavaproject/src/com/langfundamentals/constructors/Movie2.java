package com.langfundamentals.constructors;

public class Movie2 {
	String movie;
	String hero;
	String heroine;
	String director;
	int days;
	double budget;
	double collection;
	int noOfShows;
	String status;
	//m
	Movie2(){
		System.out.println("No arg constructor is called");
	//m1
	}
	Movie2(String movie){
		System.out.println("one arg constructor is called");
		this.movie=movie;
	//m2
	}
	Movie2(Movie2 m,String hero,String heroine,String director){
		System.out.println("three arg constructor is called");
		this.movie=m.movie;
		this.hero=hero;
		this.heroine= heroine;
		this.director=director;
	}
	//m3
	Movie2(Movie2 m,int days,int noOfShows){
		System.out.println("two arg constructor is called");
		this.movie=m.movie;
		this.hero=m.hero;
		this.heroine= m.heroine;
		this.director=m.director;
		this.days=days;
		this.noOfShows=noOfShows;
	}
	//m4
	Movie2(Movie2 m,double collection,double budget){
		System.out.println("two arg constructor is called");
		this.movie=m.movie;
		this.hero=m.hero;
		this.heroine= m.heroine;
		this.director=m.director;
		this.days=m.days;
		this.noOfShows=m.noOfShows;
		this.collection=collection;
		this.budget=budget;
	}
	//m5
	Movie2(Movie2 m,String status){
		System.out.println("two arg constructor is called");
		this.movie=m.movie;
		this.hero=m.hero;
		this.heroine= m.heroine;
		this.director=m.director;
		this.days=m.days;
		this.budget=m.budget;
		this.collection=m.collection;
		this.noOfShows=m.noOfShows;
		this.status=status;
	}

	public static void main(String[] args) {

		Movie2 m = new Movie2();
		m.movieDetails();
		
		Movie2 m1 = new Movie2("Magadheera");
		m1.movieDetails();
		
		Movie2 m2 = new Movie2(m1, "Ram Charan Tej", "kajal Agarwal","Rajamouli");		
		m2.movieDetails();
		
		Movie2 m3 = new Movie2(m2,100,5);		
		m3.movieDetails();
		
		Movie2 m4 = new Movie2(m3, 1000000000.00,400000000.00);		
		m4.movieDetails();
		
		Movie2 m5 = new Movie2(m4, "First industry Hit film with 100cr");		
		m5.movieDetails();
	}
	
		

	void movieDetails() {
		System.out.println("************MOVIE DETAILS****************");
		System.out.println("Movie Name: " + movie);
		System.out.println("Hero Name: " + hero);
		System.out.println("Heroine Name: " + heroine);
		System.out.println("Director Name: " + director);
		System.out.println("No.of days: " + days);
		System.out.println("Movie Budget: " + budget);
		System.out.println("Movie Collection: " + collection);
		System.out.println("No.of Shows per day: " + noOfShows);
		System.out.println("Movie Status: " + status);
	}
}
