class GitHubCommunity {
    public static void logIn(String email, String password) {
        System.out.println("GitHubCommunity login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("GitHubCommunity login using phone number");
    }
}

class GitHubCommunityRunner {
    public static void main(String[] args) {
        GitHubCommunity.logIn("varsha.github@gmail.com","RepoShare66");
        GitHubCommunity.logIn(9401765901L,"CodePush44");
    }
}