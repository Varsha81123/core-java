class Yubo {
    public static void logIn(String email, String password) {
        System.out.println("Yubo login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Yubo login using phone number");
    }
}

class YuboRunner {
    public static void main(String[] args) {
        Yubo.logIn("varsha.yubo@gmail.com","MeetFriends77");
        Yubo.logIn(9398456101L,"SocialMeet33");
    }
}