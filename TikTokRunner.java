class TikTok {
    public static void logIn(String email, String password) {
        System.out.println("TikTok login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("TikTok login using phone number");
    }
}

class TikTokRunner {
    public static void main(String[] args) {
        TikTok.logIn("varsha.tiktok@gmail.com","DanceClip77");
        TikTok.logIn(9845123401L,"TrendVideo55");
    }
}