class Substack {
    public static void logIn(String email, String password) {
        System.out.println("Substack login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Substack login using phone number");
    }
}

class SubstackRunner {
    public static void main(String[] args) {
        Substack.logIn("varsha.substack@gmail.com","Newsletter44");
        Substack.logIn(9512877000L,"WriteMail77");
    }
}