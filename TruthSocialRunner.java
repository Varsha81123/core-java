class TruthSocial {
    public static void logIn(String email, String password) {
        System.out.println("TruthSocial login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("TruthSocial login using phone number");
    }
}

class TruthSocialRunner {
    public static void main(String[] args) {
        TruthSocial.logIn("varsha.truth@gmail.com","TruthShare99");
        TruthSocial.logIn(9623418700L,"SpeakTruth22");
    }
}