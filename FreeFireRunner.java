class FreeFire{
 public static void logIn(String email,String password){
  System.out.println("Logged in to FreeFire using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to FreeFire using phone number");
 }
}

class FreeFireRunner{
 public static void main(String[] args){
  FreeFire.logIn("varsha.freefire@gmail.com","FireGame77");
  FreeFire.logIn(9012345602L,"Survival44");
 }
}