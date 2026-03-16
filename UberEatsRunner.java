class UberEats{
 public static void logIn(String email,String password){
  System.out.println("Logged in to UberEats using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to UberEats using phone number");
 }
}

class UberEatsRunner{
 public static void main(String[] args){
  UberEats.logIn("varsha.ubereats@gmail.com","FoodDelivery99");
  UberEats.logIn(9012345608L,"DinnerOrder66");
 }
}