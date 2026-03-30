class Watch {

    String operatingSystem;
    String specialFeature;
    String connectivityTechnology;
    String wirelessCommunicationStandard;
    String gps; 
    String brand;
    String bandMaterialType;
    String sportType;
    String humanInterfaceInput;
    double waterResistanceDepth;

    
    Watch(String operatingSystem, String specialFeature, String connectivityTechnology, String wirelessCommunicationStandard,
          String gps, String brand, String bandMaterialType, String sportType, String humanInterfaceInput, double waterResistanceDepth) {
        this.operatingSystem = operatingSystem;
        this.specialFeature = specialFeature;
        this.connectivityTechnology = connectivityTechnology;
        this.wirelessCommunicationStandard = wirelessCommunicationStandard;
        this.gps = gps;
        this.brand = brand;
        this.bandMaterialType = bandMaterialType;
        this.sportType = sportType;
        this.humanInterfaceInput = humanInterfaceInput;
        this.waterResistanceDepth = waterResistanceDepth;
    }

    
    public void displayDetails() {
        System.out.println("Operating System: " + operatingSystem);
        System.out.println("Special Feature: " + specialFeature);
        System.out.println("Connectivity Technology: " + connectivityTechnology);
        System.out.println("Wireless Communication Standard: " + wirelessCommunicationStandard);
        System.out.println("GPS: " + gps);
        System.out.println("Brand: " + brand);
        System.out.println("Band Material Type: " + bandMaterialType);
        System.out.println("Sport Type: " + sportType);
        System.out.println("Human Interface Input: " + humanInterfaceInput);
        System.out.println("Water Resistance Depth: " + waterResistanceDepth);
    }
}