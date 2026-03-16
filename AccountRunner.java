public class AccountRunner{
	public static void main(String[] args){
	
	CanaraBankAccount.credit(1000);
	CanaraBankAccount.debit(500);
	
	availableBalance=CanaraBankAccount.getBalance();
	System.out.println("The available balance in the account:"+availableBalance);
		}
}