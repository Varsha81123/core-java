class Pinterest {
    public static void logIn(String email, String password) {
        System.out.println("Pinterest login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Pinterest login using phone number");
    }
}

class PinterestRunner {
    public static void main(String[] args) {
        Pinterest.logIn("varsha.design@gmail.com","PinBoard55");
        Pinterest.logIn(9012345678L,"IdeaPin2024");
    }
}