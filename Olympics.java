class Olympics{
static String sportNames[]={"Swimming","Relay","Cycling","Gymnastics"};
public static void getSportNames(){
System.out.println("Invoking getSportNames");

for(String sportName:sportNames){
System.out.println(sportName);
}
System.out.println("End");
}

}