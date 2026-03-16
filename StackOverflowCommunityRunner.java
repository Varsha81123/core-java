class StackOverflowCommunity {
    public static void logIn(String email, String password) {
        System.out.println("StackOverflowCommunity login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("StackOverflowCommunity login using phone number");
    }
}

class StackOverflowCommunityRunner {
    public static void main(String[] args) {
        StackOverflowCommunity.logIn("varsha.stack@gmail.com","AnswerCode88");
        StackOverflowCommunity.logIn(9287646001L,"DevHelp55");
    }
}