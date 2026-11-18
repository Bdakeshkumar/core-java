//Copy constructor-----------				15-07-2026
package com.langfundamentals.constructors;

public class Movie {

    String director;
    String heroName;
    String heroine;
    String movieName;
    double budget;

    // No-argument constructor
    Movie() {
        System.out.println("No-arg Constructor called");
    }

    // Constructor to set director
    Movie(String director) {
        this.director = director;
    }

    // Copy constructor + Hero Name
    Movie(Movie m, String heroName) {
        this.director = m.director;
        this.heroName = heroName;
    }

    // Copy constructor + Heroine and Movie Name
    Movie(Movie m, String heroine, String movieName) {
        this.director = m.director;
        this.heroName = m.heroName;
        this.heroine = heroine;
        this.movieName = movieName;
    }

    // Copy constructor + Budget
    Movie(Movie m, double budget) {
        this.director = m.director;
        this.heroName = m.heroName;
        this.heroine = m.heroine;
        this.movieName = m.movieName;
        this.budget = budget;
    }

    void movieInfo() {
        System.out.println("\n******** Movie Info ********");
        System.out.println("Director : " + director);
        System.out.println("Hero     : " + heroName);
        System.out.println("Heroine  : " + heroine);
        System.out.println("Movie    : " + movieName);
        System.out.println("Budget   : " + budget);
    }

    public static void main(String[] args) {

        Movie m1 = new Movie("Vamshi");
        m1.movieInfo();

        Movie m2 = new Movie(m1, "Priyadarshi");
        m2.movieInfo();

        Movie m3 = new Movie(m2, "Naga Durga", "Idupu Kayitham");
        m3.movieInfo();

        Movie m4 = new Movie(m3, 50000000.00);
        m4.movieInfo();
    }
}