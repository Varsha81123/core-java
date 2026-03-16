class DevTo {
    public static void logIn(String email, String password) {
        System.out.println("DevTo login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("DevTo login using phone number");
    }
}

class DevToRunner {
    public static void main(String[] args) {
        DevTo.logIn("varsha.dev@gmail.com","CodeWrite77");
        DevTo.logIn(9738456001L,"TechBlog55");
    }
}