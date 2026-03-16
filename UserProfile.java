class UserProfile{

	//variable and Datatypes
	static String userName;
	static long aadharNo;
	static String gender;
	static int age;
	static String dateOfBirth;
	static String permanentAddress;
	static String currentAddress;
	static long phoneNumber;
	static String emailId;
	static String country;
	static long panNo;
	static long passportNumber;
	static String qualification;
	static String fatherName;
	static String motherName;
	static String occupationOfFather;
	static boolean isAlive;
	
	public static void main(String[] args){
		
    String userName="Varsha B S";
    long aadharNo=123434565678L;
    String gender="Female";
    int age=22;
	String dateOfBirth="21-08-2003";
	String permanentAddress="Rithwik Nilaya,opp to vikasa school,alkola,Shivamogga 577204";
	String currentAddress="Rithwik Nilaya,opp to vikasa school,alkola,Shivamogga 577204";
	long phoneNumber=9535385775L;
	String emailId="varshabsundaresh@gmail.com";
	String country="India";
	long panNo=1234567890L;
	long passportNumber=1987654321L;
	String qualification="MCA";
	String fatherName="Sundaresh B J";
	String motherName="Champa K H";
	String occupationOfFather="Public Relation Inspector in Postal Department";
	boolean isAlive=true;
	
	System.out.println("Username is" +userName);
	System.out.println("User's Aadhar Number is "+aadharNo);
	System.out.println("Gender of the user is "+gender);
	System.out.println("User's age is "+age);
	System.out.println("Date of Birth of user is "+dateOfBirth);
	System.out.println("The user's permamnent address is "+permanentAddress);
	System.out.println("The user's current address is "+currentAddress);
	System.out.println("Phone Number:"+phoneNumber);
	System.out.println("EmailID:"+emailId);
	System.out.println("Residing country of the user "+country);
	System.out.println("PAN number:"+panNo);
	System.out.println("Passport Number:"+passportNumber);
	System.out.println("The Highest qualification of the user is "+qualification);
	System.out.println("User's Father name is "+fatherName);
	System.out.println("User's Mother name is "+motherName);
    System.out.println("User's Father's occupation is "+occupationOfFather);
	System.out.println("Is user still alive?"+isAlive);
	
	}	
}
