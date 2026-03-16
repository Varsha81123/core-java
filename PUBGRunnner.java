class PUBG{
 public static void logIn(String email,String password){
  System.out.println("Logged in to PUBG using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to PUBG using phone number");
 }
}

class PUBGRunnner{
 public static void main(String[] args){
  PUBG.logIn("varsha.pubg@gmail.com","BattleRoyale88");
  PUBG.logIn(9012345601L,"ChickenDinner55");
 }
}