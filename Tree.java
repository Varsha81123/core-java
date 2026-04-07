class Tree{

    String treeNames[] = new String[10];
    int index;

    public boolean addTree(String treeName) {
        System.out.println("invoked addTree");
        boolean isAdded = false;

        if (index < treeNames.length) {

            if (treeName != null && !treeName.isEmpty()) {
                treeNames[index++] = treeName;
                isAdded = true;
                System.out.println("Tree added");
            } else {
                System.out.println("Invalid tree name");
            }

        } else {
            System.out.println("Storage full, try later...");
        }

        return isAdded;
    }

    public void getTrees() {
        System.out.println("invoked getTrees");
        for (String tree : treeNames) {
            System.out.println(tree);
        }
    }

    public String getTreeByName(String treeName) {
        String name = null;

        for (String tree : treeNames) {
            if (tree != null && tree.equals(treeName)) {
                name = tree;
                break;
            }
        }

        if (name == null) {
            System.out.println(treeName + " not found");
        }

        return name;
    }

    public boolean updateTree(String oldName, String newName) {
        System.out.println("invoked updateTree");
        boolean isUpdated = false;

        for (int i = 0; i < treeNames.length; i++) {
            if (treeNames[i] != null && treeNames[i].equals(oldName)) {
                treeNames[i] = newName;
                isUpdated = true;
                break;
            }
        }

        if (!isUpdated) {
            System.out.println(oldName + " not found");
        }

        return isUpdated;
    }

    public boolean deleteTree(String treeName) {
        System.out.println("invoked deleteTree");
        boolean isDeleted = false;

        for (int i = 0; i < treeNames.length; i++) {
            if (treeNames[i] != null && treeNames[i].equals(treeName)) {
                treeNames[i] = null;
                isDeleted = true;
                break;
            }
        }

        if (!isDeleted) {
            System.out.println(treeName + " not deleted");
        }

        return isDeleted;
    }
}