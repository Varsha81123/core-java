class Kettle {

    String kettleNames[] = new String[10];
    int index;

    public boolean addKettle(String kettleName) {
        System.out.println("invoked addKettle");
        boolean isAdded = false;

        if (index < kettleNames.length) {

            if (kettleName != null && !kettleName.isEmpty()) {
                kettleNames[index++] = kettleName;
                isAdded = true;
                System.out.println("Kettle added");
            } else {
                System.out.println("Invalid kettle name");
            }

        } else {
            System.out.println("Storage full, try later...");
        }

        return isAdded;
    }

    public void getKettles() {
        System.out.println("invoked getKettles");
        for (String kettle : kettleNames) {
            System.out.println(kettle);
        }
    }

    public String getKettleByName(String kettleName) {
        String name = null;

        for (String kettle : kettleNames) {
            if (kettle != null && kettle.equals(kettleName)) {
                name = kettle;
                break;
            }
        }

        if (name == null) {
            System.out.println(kettleName + " not found");
        }

        return name;
    }

    public boolean updateKettle(String oldName, String newName) {
        System.out.println("invoked updateKettle");
        boolean isUpdated = false;

        for (int i = 0; i < kettleNames.length; i++) {
            if (kettleNames[i] != null && kettleNames[i].equals(oldName)) {
                kettleNames[i] = newName;
                isUpdated = true;
                break;
            }
        }

        if (!isUpdated) {
            System.out.println(oldName + " not found");
        }

        return isUpdated;
    }

    public boolean deleteKettle(String kettleName) {
        System.out.println("invoked deleteKettle");
        boolean isDeleted = false;

        for (int i = 0; i < kettleNames.length; i++) {
            if (kettleNames[i] != null && kettleNames[i].equals(kettleName)) {
                kettleNames[i] = null;
                isDeleted = true;
                break;
            }
        }

        if (!isDeleted) {
            System.out.println(kettleName + " not deleted");
        }

        return isDeleted;
    }
}