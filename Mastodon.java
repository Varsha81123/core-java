class Mastodon {
    public static void logIn(String email, String password) {
        System.out.println("Mastodon login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Mastodon login using phone number");
    }
}

class MastodonRunner {
    public static void main(String[] args) {
        Mastodon.logIn("varsha.network@gmail.com","MastoTalk88");
        Mastodon.logIn(9845012367L,"Fediverse77");
    }
}