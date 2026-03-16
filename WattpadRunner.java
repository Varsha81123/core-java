class Wattpad {
    public static void logIn(String email, String password) {
        System.out.println("Wattpad login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Wattpad login using phone number");
    }
}

class WattpadRunner {
    public static void main(String[] args) {
        Wattpad.logIn("varsha.wattpad@gmail.com","StoryWrite77");
        Wattpad.logIn(9738456200L,"NovelShare55");
    }
}