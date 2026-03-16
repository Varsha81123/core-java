class LinkedIn {
    public static void logIn(String email, String password) {
        System.out.println("LinkedIn login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("LinkedIn login using phone number");
    }
}

class LinkedInRunner {
    public static void main(String[] args) {
        LinkedIn.logIn("varsha.dev@gmail.com","Career@2025");
        LinkedIn.logIn(9876501234L,"LinkedPro88");
    }
}