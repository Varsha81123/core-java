class Peanut {
    public static void logIn(String email, String password) {
        System.out.println("Peanut login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Peanut login using phone number");
    }
}

class PeanutRunner {
    public static void main(String[] args) {
        Peanut.logIn("varsha.peanut@gmail.com","MomTalk44");
        Peanut.logIn(9176534201L,"GroupChat88");
    }
}