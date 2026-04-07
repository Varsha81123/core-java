class Petroleum{

    String petroleumNames[] = new String[10];
    int index;

    public boolean addPetroleum(String petroleumName) {
        System.out.println("invoked addPetroleum");
        boolean isAdded = false;

        if (index < petroleumNames.length) {

            if (petroleumName != null && !petroleumName.isEmpty()) {
                petroleumNames[index++] = petroleumName;
                isAdded = true;
                System.out.println("Petroleum added");
            } else {
                System.out.println("Invalid petroleum name");
            }

        } else {
            System.out.println("Storage full, try later...");
        }

        return isAdded;
    }

    public void getPetroleums() {
        System.out.println("invoked getPetroleums");
        for (String petroleum : petroleumNames) {
            System.out.println(petroleum);
        }
    }

    public String getPetroleumByName(String petroleumName) {
        String name = null;

        for (String petroleum : petroleumNames) {
            if (petroleum != null && petroleum.equals(petroleumName)) {
                name = petroleum;
                break;
            }
        }

        if (name == null) {
            System.out.println(petroleumName + " not found");
        }

        return name;
    }

    public boolean updatePetroleum(String oldName, String newName) {
        System.out.println("invoked updatePetroleum");
        boolean isUpdated = false;

        for (int i = 0; i < petroleumNames.length; i++) {
            if (petroleumNames[i] != null && petroleumNames[i].equals(oldName)) {
                petroleumNames[i] = newName;
                isUpdated = true;
                break;
            }
        }

        if (!isUpdated) {
            System.out.println(oldName + " not found");
        }

        return isUpdated;
    }

    public boolean deletePetroleum(String petroleumName) {
        System.out.println("invoked deletePetroleum");
        boolean isDeleted = false;

        for (int i = 0; i < petroleumNames.length; i++) {
            if (petroleumNames[i] != null && petroleumNames[i].equals(petroleumName)) {
                petroleumNames[i] = null;
                isDeleted = true;
                break;
            }
        }

        if (!isDeleted) {
            System.out.println(petroleumName + " not deleted");
        }

        return isDeleted;
    }
}