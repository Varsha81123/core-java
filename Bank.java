class Bank{
int bankID;
String bankName;
String bankLocation;
String ifscCode;
AccountHolder accountHolder;

public void getBankDetails(){
System.out.println("Bank ID:"+bankID);
System.out.println("Bank Name:"+bankName);
System.out.println("Location:"+bankLocation);
System.out.println("IFSC Code:"+ifscCode);
accountHolder.getAccountHolderDetails();
}
}