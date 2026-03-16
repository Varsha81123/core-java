class Unacademy{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Unacademy using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Unacademy using phone number");
 }
}

class UnacademyRunner{
 public static void main(String[] args){
  Unacademy.logIn("varsha.unacademy@gmail.com","ExamPrep77");
  Unacademy.logIn(9012345612L,"StudyLive33");
 }
}