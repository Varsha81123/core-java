class Diaspora {
    public static void logIn(String email, String password) {
        System.out.println("Diaspora login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Diaspora login using phone number");
    }
}

class DiasporaRunner {
    public static void main(String[] args) {
        Diaspora.logIn("varsha.diaspora@gmail.com","OpenNet77");
        Diaspora.logIn(9065412301L,"GlobalShare66");
    }
}