class HiveBlog {
    public static void logIn(String email, String password) {
        System.out.println("HiveBlog login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("HiveBlog login using phone number");
    }
}

class HiveBlogRunner {
    public static void main(String[] args) {
        HiveBlog.logIn("varsha.hiveblog@gmail.com","CryptoWrite55");
        HiveBlog.logIn(9398456800L,"BlogChain99");
    }
}