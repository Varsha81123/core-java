class Clinic{

int clinicID;
String clinicName;
String clinicAddress;
Doctor doctor;

public void getClinicDetails(){
	
	System.out.println("Clinic ID:"+clinicID);
	System.out.println("Clinic Name:"+clinicName);
	System.out.println("Clinic Address:"+clinicAddress);
	doctor.getDoctorDetails();
	}

}