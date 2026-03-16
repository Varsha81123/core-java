class Discord {
    public static void logIn(String email, String password) {
        System.out.println("Discord login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Discord login using phone number");
    }
}

class DiscordRunner {
    public static void main(String[] args) {
        Discord.logIn("varsha.gamer@gmail.com","GameChat99");
        Discord.logIn(9567812345L,"ServerKing88");
    }
}