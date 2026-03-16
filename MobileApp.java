public class MobileApp{
 public static void register(String patientName,String symptom,String email,long phoneNumber){
	 System.out.println("Register and give all the necessary details");
  Reception.book(patientName,symptom,email,phoneNumber);
 }
}

