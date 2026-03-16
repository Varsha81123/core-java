class Zee5{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Zee5 using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Zee5 using phone number");
 }
}

class Zee5Runner{
 public static void main(String[] args){
  Zee5.logIn("varsha.zee5@gmail.com","WatchDrama55");
  Zee5.logIn(9012345645L,"CinemaWorld77");
 }
}