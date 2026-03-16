class Caffeine {
    public static void logIn(String email, String password) {
        System.out.println("Caffeine login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Caffeine login using phone number");
    }
}

class CaffeineRunner {
    public static void main(String[] args) {
        Caffeine.logIn("varsha.streamer@gmail.com","LiveEnergy88");
        Caffeine.logIn(9401765201L,"GameLive55");
    }
}