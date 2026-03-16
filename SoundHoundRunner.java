class SoundHound{
 public static void logIn(String email,String password){
  System.out.println("Logged in to SoundHound using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to SoundHound using phone number");
 }
}

class SoundHoundRunner{
 public static void main(String[] args){
  SoundHound.logIn("varsha.soundhound@gmail.com","SongSearch22");
  SoundHound.logIn(9012345635L,"MusicFind88");
 }
}