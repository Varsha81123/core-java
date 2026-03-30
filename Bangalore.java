class Bangalore{
int cityID;
String cityName;
String state;
int population;
String famousFor;
Mall mall;

public void getCityDetails(){
System.out.println("City ID:"+cityID);
System.out.println("City Name:"+cityName);
System.out.println("State:"+state);
System.out.println("Population:"+population);
System.out.println("Famous For:"+famousFor);
mall.getMallDetails();
}
}