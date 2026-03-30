class Podcast {
    String podcastTitle;
    int episodeNum;
    String category;
    double durationMins;
    Guest guest;

    public void getPodcastDetails() {
        System.out.println("Title: " + podcastTitle);
        System.out.println("Episode: #" + episodeNum);
        System.out.println("Category: " + category);
        System.out.println("Duration: " + durationMins);
        guest.getGuestDetails();
    }
}