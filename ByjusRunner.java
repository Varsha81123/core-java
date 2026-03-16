class Byjus{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Byjus using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Byjus using phone number");
 }
}

class ByjusRunner{
 public static void main(String[] args){
  Byjus.logIn("varsha.byjus@gmail.com","LearnMath88");
  Byjus.logIn(9012345611L,"StudyApp55");
 }
}