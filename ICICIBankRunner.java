class ICICIBank{
 public static void logIn(String email,String password){
  System.out.println("Logged in to ICICIBank using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to ICICIBank using phone number");
 }
}

class ICICIBankRunner{
 public static void main(String[] args){
  ICICIBank.logIn("varsha.icici@gmail.com","OnlineBank77");
  ICICIBank.logIn(9012345647L,"SecurePay33");
 }
}