class Pasta{

    String pastaNames[] = new String[10];
    int index;

    public boolean addPasta(String pastaName) {
        System.out.println("invoked addPasta");
        boolean isAdded = false;

        if (index < pastaNames.length) {

            if (pastaName != null && !pastaName.isEmpty()) {
                pastaNames[index++] = pastaName;
                isAdded = true;
                System.out.println("Pasta added");
            } else {
                System.out.println("Invalid pasta name");
            }

        } else {
            System.out.println("Storage full, try later...");
        }

        return isAdded;
    }

    public void getPastas() {
        System.out.println("invoked getPastas");
        for (String pasta : pastaNames) {
            System.out.println(pasta);
        }
    }

    public String getPastaByName(String pastaName) {
        String name = null;

        for (String pasta : pastaNames) {
            if (pasta != null && pasta.equals(pastaName)) {
                name = pasta;
                break;
            }
        }

        if (name == null) {
            System.out.println(pastaName + " not found");
        }

        return name;
    }

    public boolean updatePasta(String oldName, String newName) {
        System.out.println("invoked updatePasta");
        boolean isUpdated = false;

        for (int i = 0; i < pastaNames.length; i++) {
            if (pastaNames[i] != null && pastaNames[i].equals(oldName)) {
                pastaNames[i] = newName;
                isUpdated = true;
                break;
            }
        }

        if (!isUpdated) {
            System.out.println(oldName + " not found");
        }

        return isUpdated;
    }

    public boolean deletePasta(String pastaName) {
        System.out.println("invoked deletePasta");
        boolean isDeleted = false;

        for (int i = 0; i < pastaNames.length; i++) {
            if (pastaNames[i] != null && pastaNames[i].equals(pastaName)) {
                pastaNames[i] = null;
                isDeleted = true;
                break;
            }
        }

        if (!isDeleted) {
            System.out.println(pastaName + " not deleted");
        }

        return isDeleted;
    }
}
