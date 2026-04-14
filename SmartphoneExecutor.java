class SmartphoneExecutor{

    public static void main(String[] args){

        System.out.println("Start of main");

        Smartphone smartphone = new Smartphone();
        smartphone.phoneId = 1;
        smartphone.phoneName = "Samsung Galaxy";

        Camera camera = new Camera();
        camera.megapixel = 108;
        camera.cameraType = "Wide Angle";

        smartphone.camera = camera;

        smartphone.getSmartphoneDetails();

        System.out.println("End of main");
  }
}