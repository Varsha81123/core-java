class DiscordCommunity {
    public static void logIn(String email, String password) {
        System.out.println("DiscordCommunity login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("DiscordCommunity login using phone number");
    }
}

class DiscordCommunityRunner {
    public static void main(String[] args) {
        DiscordCommunity.logIn("varsha.community@gmail.com","ServerTalk88");
        DiscordCommunity.logIn(9845125001L,"GroupVoice44");
    }
}