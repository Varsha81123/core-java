class NammaYatri{
 public static void logIn(String email,String password){
  System.out.println("Logged in to NammaYatri using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to NammaYatri using phone number");
 }
}

class NammaYatriRunner{
 public static void main(String[] args){
  NammaYatri.logIn("varsha.yatri@gmail.com","AutoRide66");
  NammaYatri.logIn(9012345619L,"LocalTrip11");
 }
}