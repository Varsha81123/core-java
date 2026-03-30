class Guest {
    int guestId;
    String guestName;
    String occupation;
    int age;
    boolean isReturning;

    public void getGuestDetails() {
        System.out.println("Guest ID: " + guestId);
        System.out.println("Name: " + guestName);
        System.out.println("Role: " + occupation);
        System.out.println("Age: " + age);
        System.out.println("Returning: " + isReturning);
    }
}