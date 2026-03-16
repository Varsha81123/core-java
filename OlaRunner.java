class Ola{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Ola using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Ola using phone number");
 }
}

class OlaRunner{
 public static void main(String[] args){
  Ola.logIn("varsha.ola@gmail.com","CabTravel55");
  Ola.logIn(9012345617L,"CityRide22");
 }
}