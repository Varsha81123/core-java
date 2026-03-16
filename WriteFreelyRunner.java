class WriteFreely {
    public static void logIn(String email, String password) {
        System.out.println("WriteFreely login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("WriteFreely login using phone number");
    }
}

class WriteFreelyRunner {
    public static void main(String[] args) {
        WriteFreely.logIn("varsha.write@gmail.com","FreeWrite77");
        WriteFreely.logIn(9738456900L,"BlogTalk44");
    }
}