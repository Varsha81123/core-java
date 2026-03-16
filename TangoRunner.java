class Tango {
    public static void logIn(String email, String password) {
        System.out.println("Tango login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Tango login using phone number");
    }
}

class TangoRunner {
    public static void main(String[] args) {
        Tango.logIn("varsha.tango@gmail.com","VideoChat55");
        Tango.logIn(9623418750L,"CallTalk77");
    }
}