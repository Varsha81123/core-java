class ShareChat {
    public static void logIn(String email, String password) {
        System.out.println("ShareChat login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("ShareChat login using phone number");
    }
}

class ShareChatRunner {
    public static void main(String[] args) {
        ShareChat.logIn("varsha.share@gmail.com","ShareTalk55");
        ShareChat.logIn(9401765239L,"IndiaChat77");
    }
}