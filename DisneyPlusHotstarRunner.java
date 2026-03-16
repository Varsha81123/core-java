class DisneyPlusHotstar{
 public static void logIn(String email,String password){
  System.out.println("Logged in to DisneyPlusHotstar using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to DisneyPlusHotstar using phone number");
 }
}

class DisneyPlusHotstarRunner{
 public static void main(String[] args){
  DisneyPlusHotstar.logIn("varsha.hotstar@gmail.com","WatchCricket88");
  DisneyPlusHotstar.logIn(9012345643L,"HotstarShows22");
 }
}