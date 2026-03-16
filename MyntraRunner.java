class Myntra{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Myntra using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Myntra using phone number");
 }
}

class MyntraRunner{
 public static void main(String[] args){
  Myntra.logIn("varsha.myntra@gmail.com","FashionStyle66");
  Myntra.logIn(9012345629L,"ClothingShop77");
 }
}