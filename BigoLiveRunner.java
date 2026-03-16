class BigoLive {
    public static void logIn(String email, String password) {
        System.out.println("BigoLive login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("BigoLive login using phone number");
    }
}

class BigoLiveRunner {
    public static void main(String[] args) {
        BigoLive.logIn("varsha.live@gmail.com","LiveStream88");
        BigoLive.logIn(9738456120L,"StreamFun33");
    }
}