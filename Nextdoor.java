class Nextdoor {
    public static void logIn(String email, String password) {
        System.out.println("Nextdoor login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Nextdoor login using phone number");
    }
}

class NextdoorRunner {
    public static void main(String[] args) {
        Nextdoor.logIn("varsha.neighbors@gmail.com","LocalTalk22");
        Nextdoor.logIn(8954321670L,"Community88");
    }
}