class Amazon{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Amazon using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Amazon using phone number");
 }
}

class AmazonRunner{
 public static void main(String[] args){
  Amazon.logIn("varsha.amazon@gmail.com","ShopOnline99");
  Amazon.logIn(9012345626L,"CartOrder44");
 }
}