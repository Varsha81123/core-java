class IbaccoExecutor{

public static void main(String[] args){

Ibacco ref=new Ibacco();

    System.out.println("Adding IceCreams");
	boolean add=ref.addIceCream("ButterScotch");
	System.out.println(add);
	
	add=ref.addIceCream("Vanilla");
	System.out.println(add);
	
	 add=ref.addIceCream("Pista");
	System.out.println(add);
	
	 add=ref.addIceCream("Badam");
	System.out.println(add);
	
	 add=ref.addIceCream("StrawBerry");
	System.out.println(add);
	
	 add=ref.addIceCream("Chocolate");
	System.out.println(add);
	
	 add=ref.addIceCream("Mango");
	System.out.println(add);
	
	 add=ref.addIceCream("BlackCurrent");
	System.out.println(add);
	
	 add=ref.addIceCream("Kesar Pista");
	System.out.println(add);
	
	 add=ref.addIceCream("Rabdi");
	System.out.println(add);
	
	add=ref.addIceCream("Falooda");
	System.out.println(add);
	
	System.out.println("Fetching iceCream names");
	ref.getIceCreams();
	
	System.out.println("Fetching IceCream by name");
	String iceCream=ref.getIceCreamByName("Rabdi");
	System.out.println(iceCream + " is available");
	
	System.out.println("Updating IceCream Name");
	boolean update=ref.updateIceCream("Vanilla","Novelty Vanilla");
	System.out.println(update);
	
	ref.getIceCreams();
	
	update=ref.updateIceCream("ButterScotch","Caramel ButterScotch");
	System.out.println(update);
	
	ref.getIceCreams();
	
	boolean delete=ref.deleteIceCream("Falooda");
	System.out.println(delete);
	
	ref.getIceCreams();
	
	}
}