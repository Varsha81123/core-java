class KhanAcademy{
 public static void logIn(String email,String password){
  System.out.println("Logged in to KhanAcademy using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to KhanAcademy using phone number");
 }
}

class KhanAcademyRunner{
 public static void main(String[] args){
  KhanAcademy.logIn("varsha.khan@gmail.com","MathLearning77");
  KhanAcademy.logIn(9012345615L,"StudyWorld33");
 }
}