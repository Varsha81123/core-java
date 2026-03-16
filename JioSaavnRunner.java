class JioSaavn{
 public static void logIn(String email,String password){
  System.out.println("Logged in to JioSaavn using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to JioSaavn using phone number");
 }
}

class JioSaavnRunner{
 public static void main(String[] args){
  JioSaavn.logIn("varsha.saavn@gmail.com","MusicIndia55");
  JioSaavn.logIn(9012345633L,"SongPlay66");
 }
}