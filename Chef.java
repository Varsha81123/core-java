class Chef {
    int chefId;
    String chefName;
    String specialty;
    int yearsOfExperience;
    boolean hasMichelinStar;

    public void getChefDetails() {
        System.out.println("Chef ID: " + chefId);
        System.out.println("Chef Name: " + chefName);
        System.out.println("Specialty: " + specialty);
        System.out.println("Experience: " + yearsOfExperience + " years");
        System.out.println("Michelin Star: " + hasMichelinStar);
    }
}
