class AxisBank{
 public static void logIn(String email,String password){
  System.out.println("Logged in to AxisBank using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to AxisBank using phone number");
 }
}

class AxisBankRunner{
 public static void main(String[] args){
  AxisBank.logIn("varsha.axis@gmail.com","NetBanking88");
  AxisBank.logIn(9012345649L,"MoneyTransfer44");
 }
}