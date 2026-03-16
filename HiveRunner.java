class Hive {
    public static void logIn(String email, String password) {
        System.out.println("Hive login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Hive login using phone number");
    }
}

class HiveRunner {
    public static void main(String[] args) {
        Hive.logIn("varsha.hive@gmail.com","SocialBuzz77");
        Hive.logIn(9398456100L,"BuzzChat44");
    }
}