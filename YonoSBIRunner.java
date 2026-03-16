class YonoSBI{
 public static void logIn(String email,String password){
  System.out.println("Logged in to YonoSBI using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to YonoSBI using phone number");
 }
}

class YonoSBIRunner{
 public static void main(String[] args){
  YonoSBI.logIn("varsha.sbi@gmail.com","BankService55");
  YonoSBI.logIn(9012345648L,"AccountManage22");
 }
}