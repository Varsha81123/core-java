public class OrderSystem{
  public static void sendToKitchen(){
  System.out.println("The order is now sent to Kitchen");
  Kitchen.receiveOrder();
  }
}