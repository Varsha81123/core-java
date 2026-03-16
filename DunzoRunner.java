class Dunzo{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Dunzo using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Dunzo using phone number");
 }
}

class DunzoRunner{
 public static void main(String[] args){
  Dunzo.logIn("varsha.dunzo@gmail.com","QuickDelivery33");
  Dunzo.logIn(9012345609L,"GroceryRun88");
 }
}