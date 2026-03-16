class Twitter {
    public static void logIn(String email, String password) {
        System.out.println("Twitter login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Twitter login using phone number");
    }
}

class TwitterRunner {
    public static void main(String[] args) {
        Twitter.logIn("varsha_tweets@gmail.com","Tweet@890");
        Twitter.logIn(9123456789L,"BlueBird55");
    }
}