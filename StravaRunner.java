class Strava {
    public static void logIn(String email, String password) {
        System.out.println("Strava login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Strava login using phone number");
    }
}

class StravaRunner {
    public static void main(String[] args) {
        Strava.logIn("varsha.strava@gmail.com","RunTrack55");
        Strava.logIn(9401765000L,"FitnessRide88");
    }
}