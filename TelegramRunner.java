class Telegram {
    public static void logIn(String email, String password) {
        System.out.println("Telegram login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Telegram login using phone number");
    }
}

class TelegramRunner {
    public static void main(String[] args) {
        Telegram.logIn("varsha.chat@gmail.com","TeleSecure55");
        Telegram.logIn(9786543210L,"MsgFast77");
    }
}