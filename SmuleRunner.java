class Smule {
    public static void logIn(String email, String password) {
        System.out.println("Smule login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Smule login using phone number");
    }
}

class SmuleRunner {
    public static void main(String[] args) {
        Smule.logIn("varsha.smule@gmail.com","SingSong88");
        Smule.logIn(9401765400L,"KaraokeFun33");
    }
}