class Blinkit{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Blinkit using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Blinkit using phone number");
 }
}

class BlinkitRunner{
 public static void main(String[] args){
  Blinkit.logIn("varsha.blinkit@gmail.com","InstantDelivery77");
  Blinkit.logIn(9012345610L,"MilkOrder22");
 }
}