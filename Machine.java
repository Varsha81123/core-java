class Machine {
    int machineId;
    String machineType;
    String modelName;
    double powerRating; 
    boolean isAutomatic;

    public void getMachineDetails() {
        System.out.println("Machine ID: " + machineId);
        System.out.println("Type: " + machineType);
        System.out.println("Model: " + modelName);
        System.out.println("Power: " + powerRating + "kW");
        System.out.println("Automatic: " + isAutomatic);
    }
}