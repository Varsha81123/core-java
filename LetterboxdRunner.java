class Letterboxd {
    public static void logIn(String email, String password) {
        System.out.println("Letterboxd login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Letterboxd login using phone number");
    }
}

class LetterboxdRunner {
    public static void main(String[] args) {
        Letterboxd.logIn("varsha.movies@gmail.com","FilmReview99");
        Letterboxd.logIn(9512876100L,"CinemaTalk44");
    }
}