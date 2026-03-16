class Reddit {
    public static void logIn(String email, String password) {
        System.out.println("Reddit login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Reddit login using phone number");
    }
}

class RedditRunner {
    public static void main(String[] args) {
        Reddit.logIn("varsha.reddit@gmail.com","RedTalk77");
        Reddit.logIn(9345612870L,"ThreadMaster55");
    }
}