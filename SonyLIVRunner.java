class SonyLIV{
 public static void logIn(String email,String password){
  System.out.println("Logged in to SonyLIV using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to SonyLIV using phone number");
 }
}

class SonyLIVRunner{
 public static void main(String[] args){
  SonyLIV.logIn("varsha.sonyliv@gmail.com","TVShows66");
  SonyLIV.logIn(9012345644L,"LiveSports33");
 }
}