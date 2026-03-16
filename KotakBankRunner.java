class KotakBank{
 public static void logIn(String email,String password){
  System.out.println("Logged in to KotakBank using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to KotakBank using phone number");
 }
}

class KotakBankRunner{
 public static void main(String[] args){
  KotakBank.logIn("varsha.kotak@gmail.com","BankingSecure77");
  KotakBank.logIn(9012345650L,"PayTransfer33");
 }
}