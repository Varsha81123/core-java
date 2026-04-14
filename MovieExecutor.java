class MovieExecutor{

    public static void main(String[] args){

        System.out.println("Start of main");

        Movie movie = new Movie();
        movie.movieId = 101;
        movie.movieName = "KGF";

        Soundtrack soundtrack = new Soundtrack();
        soundtrack.totalSongs = 5;
        soundtrack.composerName = "Ravi Basrur";

        movie.soundtrack = soundtrack;

        movie.getMovieDetails();

        System.out.println("End of main");
    }
}