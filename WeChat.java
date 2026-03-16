class WeChat {
    public static void logIn(String email, String password) {
        System.out.println("WeChat login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("WeChat login using phone number");
    }
}

class WeChatRunner {
    public static void main(String[] args) {
        WeChat.logIn("varsha.connect@gmail.com","WeChatLink77");
        WeChat.logIn(9512876345L,"GlobalChat55");
    }
}