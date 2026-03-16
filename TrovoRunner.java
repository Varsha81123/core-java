class Trovo {
    public static void logIn(String email, String password) {
        System.out.println("Trovo login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Trovo login using phone number");
    }
}

class TrovoRunner {
    public static void main(String[] args) {
        Trovo.logIn("varsha.trovo@gmail.com","GameStream66");
        Trovo.logIn(9738456700L,"LivePlay11");
    }
}