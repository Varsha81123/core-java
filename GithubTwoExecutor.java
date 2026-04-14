class GithubTwoExecutor {
    public static void main(String[] args) {

        Github github = new Github();
        github.githubId = 2;
        github.username = "coder123";
        github.email = "coder@email.com";

        Repository repo = new Repository();
        repo.repoId = 102;
        repo.repoName = "WebApp";
        repo.language = "JavaScript";

        boolean created = github.createRepository(repo);
        System.out.println(created);

        github.getGithubDetails();
    }
}