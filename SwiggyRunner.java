class Swiggy{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Swiggy using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Swiggy using phone number");
 }
}

class SwiggyRunner{
 public static void main(String[] args){
  Swiggy.logIn("varsha.swiggy@gmail.com","FastDelivery55");
  Swiggy.logIn(9012345607L,"BurgerOrder22");
 }
}