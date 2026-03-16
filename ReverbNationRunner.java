class ReverbNation {
    public static void logIn(String email, String password) {
        System.out.println("ReverbNation login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("ReverbNation login using phone number");
    }
}

class ReverbNationRunner {
    public static void main(String[] args) {
        ReverbNation.logIn("varsha.reverb@gmail.com","MusicStage44");
        ReverbNation.logIn(9398456500L,"BandPromo77");
    }
}