class Friendica {
    public static void logIn(String email, String password) {
        System.out.println("Friendica login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Friendica login using phone number");
    }
}

class FriendicaRunner {
    public static void main(String[] args) {
        Friendica.logIn("varsha.friendica@gmail.com","ConnectHub55");
        Friendica.logIn(8954321601L,"NetworkTalk33");
    }
}