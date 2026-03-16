class Vimeo {
    public static void logIn(String email, String password) {
        System.out.println("Vimeo login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Vimeo login using phone number");
    }
}

class VimeoRunner {
    public static void main(String[] args) {
        Vimeo.logIn("varsha.vimeo@gmail.com","VideoStudio55");
        Vimeo.logIn(9287645300L,"FilmShare66");
    }
}