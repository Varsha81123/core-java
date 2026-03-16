class Bandcamp {
    public static void logIn(String email, String password) {
        System.out.println("Bandcamp login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Bandcamp login using phone number");
    }
}

class BandcampRunner {
    public static void main(String[] args) {
        Bandcamp.logIn("varsha.band@gmail.com","IndieMusic55");
        Bandcamp.logIn(9512876400L,"ArtistHub44");
    }
}