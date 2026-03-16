class Couchsurfing {
    public static void logIn(String email, String password) {
        System.out.println("Couchsurfing login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Couchsurfing login using phone number");
    }
}

class CouchsurfingRunner {
    public static void main(String[] args) {
        Couchsurfing.logIn("varsha.travel@gmail.com","TravelBuddy88");
        Couchsurfing.logIn(9287645000L,"HostGuest66");
    }
}