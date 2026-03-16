public class Nurse{
public static void basicCheck(String patientName,String symptom,boolean BP,boolean sugar){
	System.out.println("Getting treated by doctor");
  Doctor.treat(patientName,symptom);
}
}