class Series {
    String seriesName;
    String genre;
    double imdbRating;
    int totalSeasons;
    Episode episode;

    public void getSeriesDetails() {
        System.out.println("Series: " + seriesName);
        System.out.println("Genre: " + genre);
        System.out.println("IMDb: " + imdbRating);
        System.out.println("Seasons: " + totalSeasons);
        episode.getEpisodeDetails();
    }
}
