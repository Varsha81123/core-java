class Dailymotion {
    public static void logIn(String email, String password) {
        System.out.println("Dailymotion login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Dailymotion login using phone number");
    }
}

class DailymotionRunner {
    public static void main(String[] args) {
        Dailymotion.logIn("varsha.motion@gmail.com","VideoWorld88");
        Dailymotion.logIn(9176534500L,"StreamTalk22");
    }
}