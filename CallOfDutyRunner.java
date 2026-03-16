class CallOfDuty{
 public static void logIn(String email,String password){
  System.out.println("Logged in to CallOfDuty using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to CallOfDuty using phone number");
 }
}

class CallOfDutyRunner{
 public static void main(String[] args){
  CallOfDuty.logIn("varsha.cod@gmail.com","WarZone99");
  CallOfDuty.logIn(9012345603L,"Sniper22");
 }
}