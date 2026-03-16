class VeroSocial {
    public static void logIn(String email, String password) {
        System.out.println("VeroSocial login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("VeroSocial login using phone number");
    }
}

class VeroSocialRunner {
    public static void main(String[] args) {
        VeroSocial.logIn("varsha.verosocial@gmail.com","TrueShare55");
        VeroSocial.logIn(9176534800L,"ConnectLife44");
    }
}