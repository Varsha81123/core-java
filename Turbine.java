class Turbine {

    String turbineNames[] = new String[10];
    int index;

    public boolean addTurbine(String turbineName) {
        System.out.println("invoked addTurbine");
        boolean isAdded = false;

        if (index < turbineNames.length) {

            if (turbineName != null && !turbineName.isEmpty()) {
                turbineNames[index++] = turbineName;
                isAdded = true;
                System.out.println("Turbine added");
            } else {
                System.out.println("Invalid turbine name");
            }

        } else {
            System.out.println("Storage full, try later...");
        }

        return isAdded;
    }

    public void getTurbines() {
        System.out.println("invoked getTurbines");
        for (String turbine : turbineNames) {
            System.out.println(turbine);
        }
    }

    public String getTurbineByName(String turbineName) {
        String name = null;

        for (String turbine : turbineNames) {
            if (turbine != null && turbine.equals(turbineName)) {
                name = turbine;
                break;
            }
        }

        if (name == null) {
            System.out.println(turbineName + " not found");
        }

        return name;
    }

    public boolean updateTurbine(String oldName, String newName) {
        System.out.println("invoked updateTurbine");
        boolean isUpdated = false;

        for (int i = 0; i < turbineNames.length; i++) {
            if (turbineNames[i] != null && turbineNames[i].equals(oldName)) {
                turbineNames[i] = newName;
                isUpdated = true;
                break;
            }
        }

        if (!isUpdated) {
            System.out.println(oldName + " not found");
        }

        return isUpdated;
    }

    public boolean deleteTurbine(String turbineName) {
        System.out.println("invoked deleteTurbine");
        boolean isDeleted = false;

        for (int i = 0; i < turbineNames.length; i++) {
            if (turbineNames[i] != null && turbineNames[i].equals(turbineName)) {
                turbineNames[i] = null;
                isDeleted = true;
                break;
            }
        }

        if (!isDeleted) {
            System.out.println(turbineName + " not deleted");
        }

        return isDeleted;
    }
}