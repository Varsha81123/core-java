class Skyrock {
    public static void logIn(String email, String password) {
        System.out.println("Skyrock login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Skyrock login using phone number");
    }
}

class SkyrockRunner {
    public static void main(String[] args) {
        Skyrock.logIn("varsha.skyrock@gmail.com","MusicTalk77");
        Skyrock.logIn(9512876200L,"BeatShare33");
    }
}