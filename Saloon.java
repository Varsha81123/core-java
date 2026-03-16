class Saloon {
    static String services[] = {
        "Hair Cut", "Hair Spa", "Facial", "Beard Trim",
        "Hair Coloring", "Threading", "Manicure",
        "Pedicure", "Head Massage", "Keratin Treatment"
    };

    public static void getServices() {
        System.out.println("Invoking method getServices");
        for(String service : services) {
            System.out.println(service);
        }
        System.out.println("End of getServices");
    }
}