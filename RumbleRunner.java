class Rumble {
    public static void logIn(String email, String password) {
        System.out.println("Rumble login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Rumble login using phone number");
    }
}

class RumbleRunner {
    public static void main(String[] args) {
        Rumble.logIn("varsha.rumble@gmail.com","VideoBuzz55");
        Rumble.logIn(8954321700L,"ChannelTalk33");
    }
}