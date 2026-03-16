class Roposo {
    public static void logIn(String email, String password) {
        System.out.println("Roposo login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Roposo login using phone number");
    }
}

class RoposoRunner {
    public static void main(String[] args) {
        Roposo.logIn("varsha.roposo@gmail.com","TrendClip44");
        Roposo.logIn(9512843765L,"VideoBuzz88");
    }
}