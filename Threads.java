class Threads {
    public static void logIn(String email, String password) {
        System.out.println("Threads login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Threads login using phone number");
    }
}

class ThreadsRunner {
    public static void main(String[] args) {
        Threads.logIn("varsha.threads@gmail.com","ThreadTalk88");
        Threads.logIn(9623418756L,"ChatLoop66");
    }
}