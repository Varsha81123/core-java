class Coursera{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Coursera using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Coursera using phone number");
 }
}

class CourseraRunner{
 public static void main(String[] args){
  Coursera.logIn("varsha.coursera@gmail.com","OnlineCourse66");
  Coursera.logIn(9012345613L,"LearnTech99");
 }
}