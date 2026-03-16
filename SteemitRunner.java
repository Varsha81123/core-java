class Steemit {
    public static void logIn(String email, String password) {
        System.out.println("Steemit login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Steemit login using phone number");
    }
}

class SteemitRunner {
    public static void main(String[] args) {
        Steemit.logIn("varsha.steem@gmail.com","CryptoBlog88");
        Steemit.logIn(9401765600L,"BlockWrite22");
    }
}