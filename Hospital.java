public class Hospital{
public static void bookAppointment(String patientName,String symptom){
	System.out.println("Basic checkup by nurse");
  Nurse.basicCheck(patientName,symptom,true,false);
}
}