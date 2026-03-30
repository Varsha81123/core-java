class Subscription {
    int subId;
    String planName;
    double price;
    int validityDays;
    boolean allowsOfflineDownload;

    public void getSubDetails() {
        System.out.println("Sub ID: " + subId);
        System.out.println("Plan: " + planName);
        System.out.println("Price: " + price);
        System.out.println("Validity: " + validityDays + " days");
        System.out.println("Offline: " + allowsOfflineDownload);
    }
}