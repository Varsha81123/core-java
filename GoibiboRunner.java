class Goibibo{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Goibibo using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Goibibo using phone number");
 }
}

class GoibiboRunner{
 public static void main(String[] args){
  Goibibo.logIn("varsha.goibibo@gmail.com","HotelTrip88");
  Goibibo.logIn(9012345638L,"TravelBook55");
 }
}