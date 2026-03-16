class WTSocial {
    public static void logIn(String email, String password) {
        System.out.println("WT Social login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("WT Social login using phone number");
    }
}

class WTSocialRunner {
    public static void main(String[] args) {
        WTSocial.logIn("varsha.wtsocial@gmail.com","WikiNet88");
        WTSocial.logIn(9065412300L,"ShareNews66");
    }
}