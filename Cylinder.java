class Cylinder {

    String cylinderNames[] = new String[10];
    int index;

    public boolean addCylinder(String cylinderName) {
        System.out.println("invoked addCylinder");
        boolean isAdded = false;

        if (index < cylinderNames.length) {

            if (cylinderName != null && !cylinderName.isEmpty()) {
                cylinderNames[index++] = cylinderName;
                isAdded = true;
                System.out.println("Cylinder added");
            } else {
                System.out.println("Invalid cylinder name");
            }

        } else {
            System.out.println("Storage full, try later...");
        }

        return isAdded;
    }

    public void getCylinders() {
        System.out.println("invoked getCylinders");
        for (String cylinder : cylinderNames) {
            System.out.println(cylinder);
        }
    }

    public String getCylinderByName(String cylinderName) {
        String name = null;

        for (String cylinder : cylinderNames) {
            if (cylinder != null && cylinder.equals(cylinderName)) {
                name = cylinder;
                break;
            }
        }

        if (name == null) {
            System.out.println(cylinderName + " not found");
        }

        return name;
    }

    public boolean updateCylinder(String oldName, String newName) {
        System.out.println("invoked updateCylinder");
        boolean isUpdated = false;

        for (int i = 0; i < cylinderNames.length; i++) {
            if (cylinderNames[i] != null && cylinderNames[i].equals(oldName)) {
                cylinderNames[i] = newName;
                isUpdated = true;
                break;
            }
        }

        if (!isUpdated) {
            System.out.println(oldName + " not found");
        }

        return isUpdated;
    }

    public boolean deleteCylinder(String cylinderName) {
        System.out.println("invoked deleteCylinder");
        boolean isDeleted = false;

        for (int i = 0; i < cylinderNames.length; i++) {
            if (cylinderNames[i] != null && cylinderNames[i].equals(cylinderName)) {
                cylinderNames[i] = null;
                isDeleted = true;
                break;
            }
        }

        if (!isDeleted) {
            System.out.println(cylinderName + " not deleted");
        }

        return isDeleted;
    }
}