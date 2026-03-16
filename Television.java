public class Television{
	
static int maxVolume=9;
static int Volume=2;

static void onOrOff(boolean isOn){
	if (isOn) {
 System.out.println("Switch is ON");
 }
 else
 {
 System.out.println("Switch is OFF.Cannot increase or decrease volume.");
 }
}

public static void increaseVolume() {
Volume=Volume++;
System.out.println("Volume increased to:"+Volume);
}

public static void decreaseVolume(){
Volume=Volume--;
System.out.println("Volume decreased to:"+Volume);
}
}
