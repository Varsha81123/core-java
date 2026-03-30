class Freelancer {
    String name;
    String skill;
    int experienceYears;
    double hourlyRate;
    Client client;

    public void getFreelancerDetails() {
        System.out.println("Freelancer: " + name);
        System.out.println("Skill: " + skill);
        System.out.println("Experience: " + experienceYears + " yrs");
        System.out.println("Rate: " + hourlyRate + "/hr");
        client.getClientDetails();
    }
}
