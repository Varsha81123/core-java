class Factory {
    String factoryName;
    String location;
    int totalEmployees;
    double areaSqFt;
    Machine machine;

    public void getFactoryDetails() {
        System.out.println("Factory Name: " + factoryName);
        System.out.println("Location: " + location);
        System.out.println("Employees: " + totalEmployees);
        System.out.println("Area: " + areaSqFt);
        machine.getMachineDetails();
    }
}