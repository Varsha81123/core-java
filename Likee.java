class Likee {
    public static void logIn(String email, String password) {
        System.out.println("Likee login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Likee login using phone number");
    }
}

class LikeeRunner {
    public static void main(String[] args) {
        Likee.logIn("varsha.likee@gmail.com","VideoFun99");
        Likee.logIn(9623419875L,"CreatorView66");
    }
}