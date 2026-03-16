class Yatra{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Yatra using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Yatra using phone number");
 }
}

class YatraRunner{
 public static void main(String[] args){
  Yatra.logIn("varsha.yatra@gmail.com","TripPlan33");
  Yatra.logIn(9012345639L,"HolidayBook11");
 }
}