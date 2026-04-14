class Smartphone{

int phoneId;
String phoneName;

Camera camera;

  public void getSmartphoneDetails(){

      System.out.println("Start of getSmartphoneDetails");
      System.out.println("Phone ID: " + phoneId);
      System.out.println("Phone Name: " + phoneName);
	  camera.getCameraDetails();
	  System.out.println("End of getSmartphoneDetails");
  }
}