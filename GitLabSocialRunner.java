class GitLabSocial {
    public static void logIn(String email, String password) {
        System.out.println("GitLabSocial login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("GitLabSocial login using phone number");
    }
}

class GitLabSocialRunner {
    public static void main(String[] args) {
        GitLabSocial.logIn("varsha.gitlab@gmail.com","DevOpsTalk77");
        GitLabSocial.logIn(9398456901L,"CodeBuild11");
    }
}