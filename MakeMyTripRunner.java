class MakeMyTrip{
 public static void logIn(String email,String password){
  System.out.println("Logged in to MakeMyTrip using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to MakeMyTrip using phone number");
 }
}

class MakeMyTripRunner{
 public static void main(String[] args){
  MakeMyTrip.logIn("varsha.makemytrip@gmail.com","TravelIndia44");
  MakeMyTrip.logIn(9012345637L,"FlightBook66");
 }
}