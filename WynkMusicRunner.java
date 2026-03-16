class WynkMusic{
 public static void logIn(String email,String password){
  System.out.println("Logged in to WynkMusic using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to WynkMusic using phone number");
 }
}

class WynkMusicRunner{
 public static void main(String[] args){
  WynkMusic.logIn("varsha.wynk@gmail.com","PlayMusic33");
  WynkMusic.logIn(9012345634L,"MusicFun99");
 }
}