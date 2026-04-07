class PastaExecutor{

    public static void main(String[] args) {

        Pasta pasta = new Pasta();

        pasta.addPasta("Penne");
        pasta.addPasta("Spaghetti");
        pasta.addPasta("Fusilli");
        pasta.addPasta("Macaroni");
        pasta.addPasta("Lasagna");
        pasta.addPasta("Ravioli");
        pasta.addPasta("Fettuccine");
        pasta.addPasta("Linguine");
        pasta.addPasta("Rigatoni");
        pasta.addPasta("Tortellini");

        System.out.println("----------------");
        pasta.getPastas();

        System.out.println("----------------");
        String name = pasta.getPastaByName("Macaroni");
        System.out.println(name + " is available");

        System.out.println("----------------");
        boolean updated = pasta.updatePasta("Macaroni", "Cheese Macaroni");
        System.out.println(updated);
        pasta.getPastas();

        System.out.println("----------------");
        boolean deleted = pasta.deletePasta("Cheese Macaroni");
        System.out.println(deleted);

        System.out.println("----------------");
        pasta.getPastas();
    }
}

