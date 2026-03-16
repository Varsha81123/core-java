class Gaana{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Gaana using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Gaana using phone number");
 }
}

class GaanaRunner{
 public static void main(String[] args){
  Gaana.logIn("varsha.gaana@gmail.com","HindiSongs88");
  Gaana.logIn(9012345632L,"MusicWorld22");
 }
}