class Parler {
    public static void logIn(String email, String password) {
        System.out.println("Parler login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Parler login using phone number");
    }
}

class ParlerRunner {
    public static void main(String[] args) {
        Parler.logIn("varsha.parler@gmail.com","OpenVoice77");
        Parler.logIn(9738456111L,"TalkNation55");
    }
}