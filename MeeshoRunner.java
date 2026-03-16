class Meesho{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Meesho using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Meesho using phone number");
 }
}

class MeeshoRunner{
 public static void main(String[] args){
  Meesho.logIn("varsha.meesho@gmail.com","ResellerShop55");
  Meesho.logIn(9012345628L,"SellOnline22");
 }
}