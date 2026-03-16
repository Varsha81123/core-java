class Facebook {
    public static void logIn(String email, String password) {
        System.out.println("Facebook login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Facebook login using phone number");
    }
}

class FacebookRunner {
    public static void main(String[] args) {
        Facebook.logIn("varsha.bs@gmail.com","Varsha@123");
        Facebook.logIn(9845612398L,"FbSecure98");
    }
}