class Care2 {
    public static void logIn(String email, String password) {
        System.out.println("Care2 login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Care2 login using phone number");
    }
}

class Care2Runner {
    public static void main(String[] args) {
        Care2.logIn("varsha.care@gmail.com","GreenWorld44");
        Care2.logIn(9398456000L,"NatureTalk22");
    }
}