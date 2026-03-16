class Minds {
    public static void logIn(String email, String password) {
        System.out.println("Minds login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Minds login using phone number");
    }
}

class MindsRunner {
    public static void main(String[] args) {
        Minds.logIn("varsha.minds@gmail.com","OpenThink77");
        Minds.logIn(9512876600L,"FreeMind33");
    }
}