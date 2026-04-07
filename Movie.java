class Movie{
	
	String casts[] = new String[9];
	int index;
	
	public boolean addCast(String cast){
		boolean isCastAdded = false;
		
		if(index < casts.length){
		
		if(cast != null && !cast.isEmpty()){
			casts[index++] = cast;
			isCastAdded = true;
		}else System.out.println(casts + "Invalid Cast!");
		
		}else System.out.println("Cast list is full!");
		
		return isCastAdded;
	}
	
	public void getCasts(){
		System.out.println("Casts are: ");
		
		for(String cast : casts)
			System.out.println(cast);
	}
	//fetching single item
	public String getCastByName(String castName){
		String name = null;
		
		  for(String cast : casts){
		  if(cast == castName){
			  name = cast;
			break;
		  }
		}
		
		if(name == null)
		System.out.println(castName + " is not available");
		return name;
	}


	//update operation
	public boolean updateCast(String oldCast, String newCast){
		boolean isCastUpdated = false;
		for(int index = 0; index < casts.length; index++){
			if(casts[index] == oldCast){
			casts[index] = newCast;
			isCastUpdated = true;
			}
		}
		if(isCastUpdated == false){
		System.out.println(oldCast + " not found");
		}
		
		return isCastUpdated;
	}
	
	
	public boolean deleteCast(String castName){
		System.out.println("---------------------");
		boolean isCastDeleted = false;
		
		for(int index = 0; index < casts.length; index++){
			if(casts[index] == castName){
				casts[index] = null;
				isCastDeleted = true;
			}
		}
		
		if(isCastDeleted == false){
			System.out.println(castName + " is not deleted");
		}
		return isCastDeleted;

}
}