class History{
int transactionID;
String transactionType;
double amount;
String date;
String status;

public void getHistoryDetails(){
System.out.println("Transaction ID:"+transactionID);
System.out.println("Type:"+transactionType);
System.out.println("Amount:"+amount);
System.out.println("Date:"+date);
System.out.println("Status:"+status);
}
}
