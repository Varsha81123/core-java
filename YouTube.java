class YouTube {
    public static void logIn(String email, String password) {
        System.out.println("YouTube login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("YouTube login using phone number");
    }
}

class YouTubeRunner {
    public static void main(String[] args) {
        YouTube.logIn("varsha.creates@gmail.com","YTStudio@88");
        YouTube.logIn(9845123678L,"StreamNow77");
    }
}