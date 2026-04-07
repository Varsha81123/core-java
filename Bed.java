class Bed{

    String bedTypes[] = new String[10];
    int index;

    public boolean addBed(String bedType) {
        System.out.println("invoked addBed");
        boolean isAdded = false;

        if (index < bedTypes.length) {

            if (bedType != null && !bedType.isEmpty()) {
                bedTypes[index++] = bedType;
                isAdded = true;
                System.out.println("Bed added");
            } else {
                System.out.println("Invalid bed type");
            }

        } else {
            System.out.println("Storage full, try later...");
        }

        return isAdded;
    }

    public void getBeds() {
        System.out.println("invoked getBeds");
        for (String bed : bedTypes) {
            System.out.println(bed);
        }
    }

    public String getBedByName(String bedType) {
        String name = null;

        for (String bed : bedTypes) {
            if (bed != null && bed.equals(bedType)) {
                name = bed;
                break;
            }
        }

        if (name == null) {
            System.out.println(bedType + " not found");
        }

        return name;
    }

    public boolean updateBed(String oldName, String newName) {
        System.out.println("invoked updateBed");
        boolean isUpdated = false;

        for (int i = 0; i < bedTypes.length; i++) {
            if (bedTypes[i] != null && bedTypes[i].equals(oldName)) {
                bedTypes[i] = newName;
                isUpdated = true;
                break;
            }
        }

        if (!isUpdated) {
            System.out.println(oldName + " not found");
        }

        return isUpdated;
    }

    public boolean deleteBed(String bedType) {
        System.out.println("invoked deleteBed");
        boolean isDeleted = false;

        for (int i = 0; i < bedTypes.length; i++) {
            if (bedTypes[i] != null && bedTypes[i].equals(bedType)) {
                bedTypes[i] = null;
                isDeleted = true;
                break;
            }
        }

        if (!isDeleted) {
            System.out.println(bedType + " not deleted");
        }

        return isDeleted;
    }
}