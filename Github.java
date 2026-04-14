class Github {

    int githubId;
    String username;
    String email;
    Repository repository;

    public void getGithubDetails() {
        System.out.println("getGithubDetails invoked");
        System.out.println("the github id is: " + githubId);
        System.out.println("the username is: " + username);
        System.out.println("the email is: " + email);
        repository.getRepositoryDetails();
        System.out.println("getGithubDetails ended");
    }

    Github(int githubId, String username, String email, Repository repository) {
        this.githubId = githubId;
        this.username = username;
        this.email = email;
        this.repository = repository;
    }

    Github() {

    }

    public boolean createRepository(Repository repository) {
        this.repository = repository;
        return true;
    }
}