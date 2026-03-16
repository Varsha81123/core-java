class Douyin {
    public static void logIn(String email, String password) {
        System.out.println("Douyin login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Douyin login using phone number");
    }
}

class DouyinRunner {
    public static void main(String[] args) {
        Douyin.logIn("varsha.douyin@gmail.com","ShortVideo66");
        Douyin.logIn(9512876300L,"ClipTrend11");
    }
}