class Steel{

    String steelTypes[] = new String[10];
    int index;

    public boolean addSteel(String steelType) {
        System.out.println("invoked addSteel");
        boolean isAdded = false;

        if (index < steelTypes.length) {

            if (steelType != null && !steelType.isEmpty()) {
                steelTypes[index++] = steelType;
                isAdded = true;
                System.out.println("Steel added");
            } else {
                System.out.println("Invalid steel type");
            }

        } else {
            System.out.println("Storage full, try later...");
        }

        return isAdded;
    }

    public void getSteels() {
        System.out.println("invoked getSteels");
        for (String steel : steelTypes) {
            System.out.println(steel);
        }
    }

    public String getSteelByName(String steelType) {
        String name = null;

        for (String steel : steelTypes) {
            if (steel != null && steel.equals(steelType)) {
                name = steel;
                break;
            }
        }

        if (name == null) {
            System.out.println(steelType + " not found");
        }

        return name;
    }

    public boolean updateSteel(String oldName, String newName) {
        System.out.println("invoked updateSteel");
        boolean isUpdated = false;

        for (int i = 0; i < steelTypes.length; i++) {
            if (steelTypes[i] != null && steelTypes[i].equals(oldName)) {
                steelTypes[i] = newName;
                isUpdated = true;
                break;
            }
        }

        if (!isUpdated) {
            System.out.println(oldName + " not found");
        }

        return isUpdated;
    }

    public boolean deleteSteel(String steelType) {
        System.out.println("invoked deleteSteel");
        boolean isDeleted = false;

        for (int i = 0; i < steelTypes.length; i++) {
            if (steelTypes[i] != null && steelTypes[i].equals(steelType)) {
                steelTypes[i] = null;
                isDeleted = true;
                break;
            }
        }

        if (!isDeleted) {
            System.out.println(steelType + " not deleted");
        }

        return isDeleted;
    }
}