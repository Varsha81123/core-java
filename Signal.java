class Signal {
    public static void logIn(String email, String password) {
        System.out.println("Signal login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Signal login using phone number");
    }
}

class SignalRunner {
    public static void main(String[] args) {
        Signal.logIn("varsha.secure@gmail.com","SignalSafe11");
        Signal.logIn(9398765123L,"PrivateTalk33");
    }
}