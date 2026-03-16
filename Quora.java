class Quora {
    public static void logIn(String email, String password) {
        System.out.println("Quora login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Quora login using phone number");
    }
}

class QuoraRunner {
    public static void main(String[] args) {
        Quora.logIn("varsha.answers@gmail.com","QuoraMind55");
        Quora.logIn(9738214567L,"AnswerKing44");
    }
}