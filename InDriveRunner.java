class InDrive{
 public static void logIn(String email,String password){
  System.out.println("Logged in to InDrive using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to InDrive using phone number");
 }
}

class InDriveRunner{
 public static void main(String[] args){
  InDrive.logIn("varsha.indrive@gmail.com","TravelCity55");
  InDrive.logIn(9012345620L,"RideShare44");
 }
}