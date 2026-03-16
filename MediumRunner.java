class Medium {
    public static void logIn(String email, String password) {
        System.out.println("Medium login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Medium login using phone number");
    }
}

class MediumRunner {
    public static void main(String[] args) {
        Medium.logIn("varsha.medium@gmail.com","WriteStory55");
        Medium.logIn(9623419000L,"ReadShare88");
    }
}