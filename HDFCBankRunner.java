class HDFCBank{
 public static void logIn(String email,String password){
  System.out.println("Logged in to HDFCBank using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to HDFCBank using phone number");
 }
}

class HDFCBankRunner{
 public static void main(String[] args){
  HDFCBank.logIn("varsha.hdfc@gmail.com","SecureBank88");
  HDFCBank.logIn(9012345646L,"AccountLogin44");
 }
}