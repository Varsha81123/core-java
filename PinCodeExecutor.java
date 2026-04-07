class PinCodeExecutor{

public static void main(String[] args){

Karnataka ref=new Karnataka();

	boolean add=ref.addPinCode(577204);
	System.out.println(add);
	
	add=ref.addPinCode(577201);
	System.out.println(add);
	
	 add=ref.addPinCode(577202);
	System.out.println(add);
	
	 add=ref.addPinCode(577200);
	System.out.println(add);
	
	 add=ref.addPinCode(577206);
	System.out.println(add);
	
	add=ref.addPinCode(577205);
	System.out.println(add);
	
	
	
	ref.getPinCodes();
	}
}