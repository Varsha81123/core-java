class Plurk {
    public static void logIn(String email, String password) {
        System.out.println("Plurk login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Plurk login using phone number");
    }
}

class PlurkRunner {
    public static void main(String[] args) {
        Plurk.logIn("varsha.plurk@gmail.com","QuickPost55");
        Plurk.logIn(9401765100L,"MiniBlog88");
    }
}