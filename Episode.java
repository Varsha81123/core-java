class Episode {
    int episodeId;
    String episodeTitle;
    double airTimeHrs;
    int views;
    boolean isFiller;

    public void getEpisodeDetails() {
        System.out.println("Episode ID: " + episodeId);
        System.out.println("Title: " + episodeTitle);
        System.out.println("Air Time: " + airTimeHrs + " hrs");
        System.out.println("Views: " + views);
        System.out.println("Filler: " + isFiller);
    }
}