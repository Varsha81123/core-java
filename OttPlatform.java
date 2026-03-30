class OttPlatform {
    String platformName;
    String topMovie;
    int totalUsersInMillions;
    String region;
    Subscription subscription;

    public void getOttDetails() {
        System.out.println("OTT Name: " + platformName);
        System.out.println("Top Movie: " + topMovie);
        System.out.println("Users: " + totalUsersInMillions + "M");
        System.out.println("Region: " + region);
        subscription.getSubDetails();
    }
}