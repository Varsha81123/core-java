class DTube {
    public static void logIn(String email, String password) {
        System.out.println("DTube login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("DTube login using phone number");
    }
}

class DTubeRunner {
    public static void main(String[] args) {
        DTube.logIn("varsha.dtube@gmail.com","DecentralVid55");
        DTube.logIn(9623418900L,"BlockStream44");
    }
}