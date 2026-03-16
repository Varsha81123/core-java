class Untappd {
    public static void logIn(String email, String password) {
        System.out.println("Untappd login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Untappd login using phone number");
    }
}

class UntappdRunner {
    public static void main(String[] args) {
        Untappd.logIn("varsha.untappd@gmail.com","CheckIn88");
        Untappd.logIn(9623418500L,"BeerTalk33");
    }
}