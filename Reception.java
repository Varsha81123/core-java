public class Reception{
public static void book(String patientName,String symptom,String email,long phoneNumber){
  System.out.println("Booking appointment");
  Hospital.bookAppointment(patientName,symptom);
}
}