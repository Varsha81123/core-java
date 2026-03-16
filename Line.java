class Line {
    public static void logIn(String email, String password) {
        System.out.println("Line login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Line login using phone number");
    }
}

class LineRunner {
    public static void main(String[] args) {
        Line.logIn("varsha.linechat@gmail.com","LineConnect55");
        Line.logIn(8954321678L,"QuickChat11");
    }
}