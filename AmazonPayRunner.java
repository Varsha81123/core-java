class AmazonPay{
 public static void logIn(String email,String password){
  System.out.println("Logged in to AmazonPay using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to AmazonPay using phone number");
 }
}

class AmazonPayRunner{
 public static void main(String[] args){
  AmazonPay.logIn("varsha.amazonpay@gmail.com","ShoppingPay88");
  AmazonPay.logIn(9012345624L,"UPITransfer33");
 }
}