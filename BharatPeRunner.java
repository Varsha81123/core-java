class BharatPe{
 public static void logIn(String email,String password){
  System.out.println("Logged in to BharatPe using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to BharatPe using phone number");
 }
}

class BharatPeRunner{
 public static void main(String[] args){
  BharatPe.logIn("varsha.bharatpe@gmail.com","MerchantPay77");
  BharatPe.logIn(9012345625L,"ScanPay11");
 }
}