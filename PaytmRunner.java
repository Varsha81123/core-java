class Paytm{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Paytm using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Paytm using phone number");
 }
}

class PaytmRunner{
 public static void main(String[] args){
  Paytm.logIn("varsha.paytm@gmail.com","Recharge66");
  Paytm.logIn(9012345623L,"BillPayment44");
 }
}