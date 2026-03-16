class GooglePay{
 public static void logIn(String email,String password){
  System.out.println("Logged in to GooglePay using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to GooglePay using phone number");
 }
}

class GooglePayRunner{
 public static void main(String[] args){
  GooglePay.logIn("varsha.gpay@gmail.com","SendMoney88");
  GooglePay.logIn(9012345621L,"PayBills55");
 }
}