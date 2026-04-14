class GithubThreeExecutor {
    public static void main(String[] args) {

        Repository repo = new Repository();
        repo.repoId = 103;
        repo.repoName = "Data-Structures";
        repo.language = "Java";

        Github github = new Github(3, "dev_user", "dev@email.com", repo);

        github.getGithubDetails();
    }
}