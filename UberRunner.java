class Uber{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Uber using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Uber using phone number");
 }
}

class UberRunner{
 public static void main(String[] args){
  Uber.logIn("varsha.uber@gmail.com","RideFast88");
  Uber.logIn(9012345616L,"BookRide44");
 }
}