class TreeExecutor{

    public static void main(String[] args) {

        Tree tree = new Tree();

        tree.addTree("Neem");
        tree.addTree("Banyan");
        tree.addTree("Peepal");
        tree.addTree("Mango");
        tree.addTree("Coconut");
        tree.addTree("Teak");
        tree.addTree("Sandalwood");
        tree.addTree("Pine");
        tree.addTree("Oak");
        tree.addTree("Eucalyptus");

        System.out.println("----------------");
        tree.getTrees();

        System.out.println("----------------");
        String name = tree.getTreeByName("Mango");
        System.out.println(name + " is available");

        System.out.println("----------------");
        boolean updated = tree.updateTree("Mango", "Alphonso Mango Tree");
        System.out.println(updated);
        tree.getTrees();

        System.out.println("----------------");
        boolean deleted = tree.deleteTree("Alphonso Mango Tree");
        System.out.println(deleted);

        System.out.println("----------------");
        tree.getTrees();
    }
}