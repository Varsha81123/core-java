class TV{
 
 static boolean isConnected;
 static int currentVolume;
 static int maxVolume=7;
 static int minVolume;
 
 public static void  onOrOff(){
 System.out.println("onOrOff started");
 
 if(isConnected==false)
	 isConnected=true;
 else
	 isConnected=false;
 
 System.out.println("onOrOff ended");

 }

public static void increaseVolume(){
	if(isConnected){
		if(currentVolume<maxVolume){
			currentVolume=currentVolume+1;
			System.out.println("The current volume is"+currentVolume);
		}else{
			System.out.println("Max Volume reached");
		}
		
	}else{
		System.out.println("Switch is off. First turn on the switch");
	}
	
}

public static void decreaseVolume(){
	if(isConnected){
		if(currentVolume>minVolume){
			currentVolume=currentVolume-1;
			System.out.println("The current volume is"+currentVolume);
		}else{
			System.out.println("Min Volume reached");
		}
	}else{
		System.out.println("Switch is off. First turn on the switch");
	}
}
}

class TVExecutor{
	public static void main(String[] args){
		System.out.println("Main started");
		TV.onOrOff();
		TV.increaseVolume();
		TV.decreaseVolume();
		TV.decreaseVolume();
		
	}
}