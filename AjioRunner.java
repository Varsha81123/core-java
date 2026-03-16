class Ajio{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Ajio using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Ajio using phone number");
 }
}

class AjioRunner{
 public static void main(String[] args){
  Ajio.logIn("varsha.ajio@gmail.com","StyleFashion44");
  Ajio.logIn(9012345630L,"DressBuy88");
 }
}