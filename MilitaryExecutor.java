class MilitaryExecutor{
	
	public static void main(String[] args){
		
		Military mil = new Military();
		
		boolean added = mil.addWeapon("Rifle");
		System.out.println(added);
		
		added = mil.addWeapon("Pistol");
		System.out.println(added);
		
		added = mil.addWeapon("Tank");
		System.out.println(added);
		
		added = mil.addWeapon("Missile");
		System.out.println(added);
		
		added = mil.addWeapon("Grenade");
		System.out.println(added);
		
		added = mil.addWeapon("Sniper");
		System.out.println(added);
		
		added = mil.addWeapon("Drone");
		System.out.println(added);
		
		added = mil.addWeapon("Submarine");
		System.out.println(added);
		
		added = mil.addWeapon("Fighter Jet");
		System.out.println(added);
		
		added = mil.addWeapon("Rocket Launcher");
		System.out.println(added);
		
		added = mil.addWeapon("Machine Gun");
		System.out.println(added);
		
		added = mil.addWeapon("Warship");
		System.out.println(added);
		
		added = mil.addWeapon("Helicopter");
		System.out.println(added);
		
		added = mil.addWeapon("Bomb");
		System.out.println(added);
		
		added = mil.addWeapon("Radar");
		System.out.println(added);
		
		added = mil.addWeapon("Armor");
		System.out.println(added);
		
		added = mil.addWeapon("Cannon");
		System.out.println(added);
		
		added = mil.addWeapon("Launcher");
		System.out.println(added);
		
		added = mil.addWeapon("Mine");
		System.out.println(added);
		
		added = mil.addWeapon("Shield");
		System.out.println(added);
		
		added = mil.addWeapon("Artillery");
		System.out.println(added);
		
		// extra
		added = mil.addWeapon("Laser Weapon");
		System.out.println(added);
		
		mil.getWeapons();
		
		String weapon = mil.getWeaponByName("Mine");
		System.out.println(weapon + "found");
		
		boolean update = mil.updateWeapon("Mine", "Coal");
		System.out.println(update);
		
		mil.getWeapons();
		
		boolean delete=mil.deleteWeapon("Armor");
		System.out.println(delete);
		
		mil.getWeapons();
	}
}