class BeReal {
    public static void logIn(String email, String password) {
        System.out.println("BeReal login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("BeReal login using phone number");
    }
}

class BeRealRunner {
    public static void main(String[] args) {
        BeReal.logIn("varsha.real@gmail.com","BeRealLife55");
        BeReal.logIn(9734512689L,"RealMoment22");
    }
}