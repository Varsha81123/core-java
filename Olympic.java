class Olympic{
	
	String sportNames[] = new String[11];
	int index;
	
	public boolean addSportName(String sportName){
		boolean isSportNameAdded = false;
		
		if(index < sportNames.length){
		
		if(sportName != null && !sportName.isEmpty()){
			sportNames[index++] = sportName;
			isSportNameAdded = true;
		}else System.out.println("No Sports!");
		
		}else System.out.println("Nope :( not a sport!");
		
		
		return isSportNameAdded;
		
	}
	
	public void getSportNames(){
		System.out.println("Sports are: ");
		for(String sportName : sportNames)
			System.out.println(sportName);
	}
	//fetching single item
	public String getSportByName(String sportName){
		String name = null;
		
		for(String sport : sportNames){
		   if(sport == sportName){
			name = sport;
			break;
		   }
		}
		if(name == null)
		System.out.println(sportName + " is not available");
		
		return name;
	}
	//update operation
	public boolean getupdateSport(String oldSport, String newSport){
		boolean isSportUpdated = false;
		for(int index = 0; index < sportNames.length; index++){
			if(sportNames[index] == oldSport){
			sportNames[index] = newSport;
			isSportUpdated = true;
			}
		}
		
		if(isSportUpdated == false){
		System.out.println(oldSport + " not found");
		}
		return isSportUpdated;
	}
	
	public boolean deleteSport(String sportName){
		System.out.println("---------------------");
		boolean isSportNameDeleted = false;
		
		for(int index = 0; index < sportNames.length; index++){
			if(sportNames[index] == sportName){
				sportNames[index] = null;
				isSportNameDeleted = true;
			}
		}
		
		if(isSportNameDeleted == false){
			System.out.println(weaponName + " is not deleted");
		}
		return isSportNameDeleted;

}
}