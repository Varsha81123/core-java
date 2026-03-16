class Instagram{
 public static void logIn(String email,String password)
 {
	 System.out.println("Logged in using email");
 }
 
 public static void logIn(long phoneNumber,String password){
	 
	  System.out.println("Logged in using Phone number");
 }
}

public class InstagramRunner{
	
	public static void main(String[] args){
		
		Instagram.logIn("vbs@gmail.com","12345");
		Instagram.logIn(9087677645L,"098765");
	}
}