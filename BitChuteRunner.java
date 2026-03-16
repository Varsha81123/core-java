class BitChute {
    public static void logIn(String email, String password) {
        System.out.println("BitChute login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("BitChute login using phone number");
    }
}

class BitChuteRunner {
    public static void main(String[] args) {
        BitChute.logIn("varsha.bitchute@gmail.com","OpenVideo44");
        BitChute.logIn(9065412400L,"StreamNow11");
    }
}