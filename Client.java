class Client {
    int clientId;
    String companyName;
    String country;
    double projectBudget;
    boolean isLongTerm;

    public void getClientDetails() {
        System.out.println("Client ID: " + clientId);
        System.out.println("Company: " + companyName);
        System.out.println("Country: " + country);
        System.out.println("Budget: " + projectBudget);
        System.out.println("Long Term: " + isLongTerm);
    }
}