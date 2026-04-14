class Movie{

int movieId;
String movieName;

Soundtrack soundtrack;

  public void getMovieDetails(){

        System.out.println("Start of getMovieDetails");
        System.out.println("Movie ID: " + movieId);
        System.out.println("Movie Name: " + movieName);
		soundtrack.getSoundtrackDetails();
		System.out.println("End of getMovieDetails");
  }
}