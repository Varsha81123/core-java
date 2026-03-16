class Moj {
    public static void logIn(String email, String password) {
        System.out.println("Moj login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Moj login using phone number");
    }
}

class MojRunner {
    public static void main(String[] args) {
        Moj.logIn("varsha.moj@gmail.com","ShortClip88");
        Moj.logIn(9398456123L,"VideoTrend11");
    }
}