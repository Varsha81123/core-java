class PhonePe{
int phonePeID;
String userName;
String mobileNumber;
double walletBalance;
String upiID;
History history;

public void getPhonePeDetails(){
System.out.println("PhonePe ID:"+phonePeID);
System.out.println("User Name:"+userName);
System.out.println("Mobile Number:"+mobileNumber);
System.out.println("Wallet Balance:"+walletBalance);
System.out.println("UPI ID:"+upiID);
history.getHistoryDetails();
}
}