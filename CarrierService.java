public class CarrierService {

    public static void pickUpPackage() {
        System.out.println("Carrier service picks up the package");
        HubRouter.sortToZipCode();
    }
}