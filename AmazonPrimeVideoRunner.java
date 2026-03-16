class AmazonPrimeVideo{
 public static void logIn(String email,String password){
  System.out.println("Logged in to AmazonPrimeVideo using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to AmazonPrimeVideo using phone number");
 }
}

class AmazonPrimeVideoRunner{
 public static void main(String[] args){
  AmazonPrimeVideo.logIn("varsha.prime@gmail.com","PrimeMovies77");
  AmazonPrimeVideo.logIn(9012345642L,"StreamVideo44");
 }
}