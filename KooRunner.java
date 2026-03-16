class Koo {
    public static void logIn(String email, String password) {
        System.out.println("Koo login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Koo login using phone number");
    }
}

class KooRunner {
    public static void main(String[] args) {
        Koo.logIn("varsha.koo@gmail.com","IndiaVoice88");
        Koo.logIn(9401765200L,"SpeakIndia33");
    }
}