class Ello {
    public static void logIn(String email, String password) {
        System.out.println("Ello login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Ello login using phone number");
    }
}

class ElloRunner {
    public static void main(String[] args) {
        Ello.logIn("varsha.ello@gmail.com","CreativeShare99");
        Ello.logIn(9176534200L,"ArtTalk22");
    }
}