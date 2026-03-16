class HackerRankCommunity {
    public static void logIn(String email, String password) {
        System.out.println("HackerRankCommunity login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("HackerRankCommunity login using phone number");
    }
}

class HackerRankCommunityRunner {
    public static void main(String[] args) {
        HackerRankCommunity.logIn("varsha.hackerrank@gmail.com","CodePractice99");
        HackerRankCommunity.logIn(9176534901L,"AlgoSolve22");
    }
}