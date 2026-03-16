class LeetCodeDiscuss {
    public static void logIn(String email, String password) {
        System.out.println("LeetCodeDiscuss login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("LeetCodeDiscuss login using phone number");
    }
}

class LeetCodeDiscussRunner {
    public static void main(String[] args) {
        LeetCodeDiscuss.logIn("varsha.leetcode@gmail.com","DSAPractice44");
        LeetCodeDiscuss.logIn(9065412701L,"ProblemSolve88");
    }
}