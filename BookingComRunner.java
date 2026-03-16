class BookingCom{
 public static void logIn(String email,String password){
  System.out.println("Logged in to BookingCom using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to BookingCom using phone number");
 }
}

class BookingComRunner{
 public static void main(String[] args){
  BookingCom.logIn("varsha.booking@gmail.com","HotelStay55");
  BookingCom.logIn(9012345636L,"TravelPlan77");
 }
}