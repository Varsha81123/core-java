class AdityaBirlaGroup {
    String industry;
    String headquarters;
    long totalEmployees;
    double sponsorshipAmount;
    Rcb rcb;

    public void getABGDetails() {
        System.out.println("Industry: " + industry);
        System.out.println("HQ: " + headquarters);
        System.out.println("Employees: " + totalEmployees);
        System.out.println("Sponsorship: $" + sponsorshipAmount + "M");
        rcb.getRcbDetails();
    }
}