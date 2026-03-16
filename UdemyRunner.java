class Udemy{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Udemy using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Udemy using phone number");
 }
}

class UdemyRunner{
 public static void main(String[] args){
  Udemy.logIn("varsha.udemy@gmail.com","JavaCourse55");
  Udemy.logIn(9012345614L,"SkillLearn22");
 }
}