class Airport{

int airportId;
String airportName;

Terminal terminal;

public void getAirportDetails(){

System.out.println("Start of getAirportDetails");
System.out.println("Airport ID:"+airportId);
System.out.println("Airport Name:"+airportName);
terminal.getTerminalDetails();
System.out.println("End of getAirportDetails");
}
}