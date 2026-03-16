class Rapido{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Rapido using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Rapido using phone number");
 }
}

class RapidoRunner{
 public static void main(String[] args){
  Rapido.logIn("varsha.rapido@gmail.com","BikeRide77");
  Rapido.logIn(9012345618L,"QuickTrip33");
 }
}