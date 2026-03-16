class MeWe {
    public static void logIn(String email, String password) {
        System.out.println("MeWe login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("MeWe login using phone number");
    }
}

class MeWeRunner {
    public static void main(String[] args) {
        MeWe.logIn("varsha.mewe@gmail.com","PrivateChat55");
        MeWe.logIn(8954321600L,"GroupTalk11");
    }
}