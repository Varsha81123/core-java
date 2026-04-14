class GithubOneExecutor {
    public static void main(String[] args) {

        Github github = new Github();
        github.githubId = 1;
        github.username = "varsha_bs";
        github.email = "varsha@email.com";

        Repository repo = new Repository();
        repo.repoId = 101;
        repo.repoName = "Java-Programs";
        repo.language = "Java";

        github.repository = repo;

        github.getGithubDetails();
    }
}