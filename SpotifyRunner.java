class Spotify{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Spotify using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Spotify using phone number");
 }
}

class SpotifyRunner{
 public static void main(String[] args){
  Spotify.logIn("varsha.spotify@gmail.com","MusicStream77");
  Spotify.logIn(9012345631L,"PlaySongs55");
 }
}