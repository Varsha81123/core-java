class Netflix{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Netflix using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Netflix using phone number");
 }
}

class NetflixRunner{
 public static void main(String[] args){
  Netflix.logIn("varsha.netflix@gmail.com","WatchSeries88");
  Netflix.logIn(9012345641L,"MovieNight55");
 }
}