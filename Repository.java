class Repository {

    int repoId;
    String repoName;
    String language;

    public void getRepositoryDetails() {
        System.out.println("getRepositoryDetails invoked");
        System.out.println("the repository id is: " + repoId);
        System.out.println("the repository name is: " + repoName);
        System.out.println("the programming language is: " + language);
        System.out.println("getRepositoryDetails ended");
    }
}