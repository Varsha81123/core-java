class CodePen {
    public static void logIn(String email, String password) {
        System.out.println("CodePen login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("CodePen login using phone number");
    }
}

class CodePenRunner {
    public static void main(String[] args) {
        CodePen.logIn("varsha.codepen@gmail.com","DesignCode88");
        CodePen.logIn(9512877201L,"Frontend22");
    }
}