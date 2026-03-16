class Snapchat {
    public static void logIn(String email, String password) {
        System.out.println("Snapchat login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Snapchat login using phone number");
    }
}

class SnapchatRunner {
    public static void main(String[] args) {
        Snapchat.logIn("varsha.snap@gmail.com","Snap@321");
        Snapchat.logIn(9988776655L,"SnapFun77");
    }
}