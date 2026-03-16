class Kik {
    public static void logIn(String email, String password) {
        System.out.println("Kik login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Kik login using phone number");
    }
}

class KikRunner {
    public static void main(String[] args) {
        Kik.logIn("varsha.kik@gmail.com","KikChat99");
        Kik.logIn(9401765234L,"MsgBuddy22");
    }
}