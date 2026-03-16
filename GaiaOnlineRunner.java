class GaiaOnline {
    public static void logIn(String email, String password) {
        System.out.println("GaiaOnline login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("GaiaOnline login using phone number");
    }
}

class GaiaOnlineRunner {
    public static void main(String[] args) {
        GaiaOnline.logIn("varsha.gaia@gmail.com","AnimeWorld99");
        GaiaOnline.logIn(9176534100L,"GameForum44");
    }
}