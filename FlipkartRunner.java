class Flipkart{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Flipkart using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Flipkart using phone number");
 }
}

class FlipkartRunner{
 public static void main(String[] args){
  Flipkart.logIn("varsha.flipkart@gmail.com","OnlineDeals88");
  Flipkart.logIn(9012345627L,"ShoppingCart33");
 }
}