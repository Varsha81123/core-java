class Zomato{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Zomato using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Zomato using phone number");
 }
}

class ZomatoRunner{
 public static void main(String[] args){
  Zomato.logIn("varsha.zomato@gmail.com","FoodOrder77");
  Zomato.logIn(9012345606L,"PizzaNight44");
 }
}