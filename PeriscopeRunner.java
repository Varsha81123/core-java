class Periscope {
    public static void logIn(String email, String password) {
        System.out.println("Periscope login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Periscope login using phone number");
    }
}

class PeriscopeRunner {
    public static void main(String[] args) {
        Periscope.logIn("varsha.scope@gmail.com","LiveView77");
        Periscope.logIn(9845124700L,"Broadcast22");
    }
}