class Tumblr {
    public static void logIn(String email, String password) {
        System.out.println("Tumblr login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Tumblr login using phone number");
    }
}

class TumblrRunner {
    public static void main(String[] args) {
        Tumblr.logIn("varsha.blog@gmail.com","BlogLife88");
        Tumblr.logIn(9632587410L,"StoryPost55");
    }
}