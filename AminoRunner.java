class Amino {
    public static void logIn(String email, String password) {
        System.out.println("Amino login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Amino login using phone number");
    }
}

class AminoRunner {
    public static void main(String[] args) {
        Amino.logIn("varsha.amino@gmail.com","FanClub88");
        Amino.logIn(9845123000L,"Community44");
    }
}