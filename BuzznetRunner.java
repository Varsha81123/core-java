class Buzznet {
    public static void logIn(String email, String password) {
        System.out.println("Buzznet login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Buzznet login using phone number");
    }
}

class BuzznetRunner {
    public static void main(String[] args) {
        Buzznet.logIn("varsha.buzz@gmail.com","TrendBuzz55");
        Buzznet.logIn(9065412200L,"MusicBuzz88");
    }
}