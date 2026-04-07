class Ibacco{

String iceCreams[]=new String[10];
int index;

//create operation
public boolean addIceCream(String iceCream){
	
	boolean isIceCreamAdded=false;
	if(index<iceCreams.length){
		if(iceCream!=null&&!iceCream.isEmpty()){
			iceCreams[index++]=iceCream;
			isIceCreamAdded=true;
		
		}else System.out.println(iceCream+"not added");
	}else System.out.println("Cannot add more");
	

	return isIceCreamAdded;
	
}
// Display or read operation
public void getIceCreams(){
	System.out.println("The list of iceCream available are:");
	for(String iceCream:iceCreams)
		System.out.println(iceCream);
	}
	
// Search function

public String getIceCreamByName(String iceCreamName){
	
	String name=null;
	for(String iceCream:iceCreams){
		if(iceCream==iceCreamName){
		name=iceCream;
		break;
	}
}
	if(name==null)
		System.out.println(iceCreamName+" is not found");
	return name;
}

// Update function

public boolean updateIceCream(String oldName, String newName){
	boolean isIceCreamUpdated=false;
	
	for(int index=0;index<iceCreams.length;index++){
		if(iceCreams[index]==oldName){
			iceCreams[index]=newName;
			isIceCreamUpdated=true;
			}
		
	}
if(isIceCreamUpdated==false)
System.out.println(oldName+ "Not updated");	
return isIceCreamUpdated;
}

//delete function

	public boolean deleteIceCream(String iceCreamName){
		System.out.println("---------------------");
		boolean isIceCreamDeleted = false;
		
		for(int index = 0; index < iceCreams.length; index++){
			if(iceCreams[index] == iceCreamName){
				iceCreams[index] = null;
				isIceCreamDeleted = true;
			}
		}
		
		if(isIceCreamDeleted == false){
			System.out.println(iceCreamName + " is not deleted");
		}
		return isIceCreamDeleted;
	}
	
}

