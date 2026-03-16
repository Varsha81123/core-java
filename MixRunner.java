class Mix {
    public static void logIn(String email, String password) {
        System.out.println("Mix login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Mix login using phone number");
    }
}

class MixRunner {
    public static void main(String[] args) {
        Mix.logIn("varsha.mix@gmail.com","DiscoverWeb44");
        Mix.logIn(8954321500L,"LinkShare77");
    }
}