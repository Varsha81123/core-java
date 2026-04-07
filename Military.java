class Military{
	
	String weaponNames[] = new String[21];
	int index;
	
	public boolean addWeapon(String weapon){
		boolean isWeaponAdded = false;
		
		if(index < weaponNames.length){
		
		if(weapon != null && !weapon.isEmpty()){
			weaponNames[index++] = weapon;
			isWeaponAdded = true;
		}else System.out.println(weaponNames + "Invalid Weapon!");
		
		}else System.out.println("Weapon list is full!");
		
		return isWeaponAdded;
	}
	
	public void getWeapons(){
		System.out.println("Weapons are: ");
		
		for(String weapon : weaponNames)
			System.out.println(weapon);
	}
	//fetching single item
	public String getWeaponByName(String weaponName){
		String name = null;
		
		for(String weapon : weaponNames){
		   if(weapon == weaponName){
			name = weapon;
			break;
		   }
		}
		
		if(name == null)
		System.out.println(weaponName + " is not available");
		
		return name;
	}


	//update operation
	public boolean updateWeapon(String oldWeapon, String newWeapon){
		boolean isWeaponUpdated = false;
		
		for(int index = 0; index < weaponNames.length; index++){
			if(weaponNames[index] == oldWeapon){
			weaponNames[index] = newWeapon;
			isWeaponUpdated = true;
			}
		}
		
		if(isWeaponUpdated == false){
		System.out.println(oldWeapon + " not found");
		}
		
		return isWeaponUpdated;
	}
	
	public boolean deleteWeapon(String weaponName){
		System.out.println("---------------------");
		boolean isWeaponDeleted = false;
		
		for(int index = 0; index < weaponNames.length; index++){
			if(weaponNames[index] == weaponName){
				weaponNames[index] = null;
				isWeaponDeleted = true;
			}
		}
		
		if(isWeaponDeleted == false){
			System.out.println(weaponName + " is not deleted");
		}
		return isWeaponDeleted;

}
}