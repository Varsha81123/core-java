class AirportExecutor{

public static void main(String[] args){

System.out.println("Start of main");

Airport airport=new Airport();
airport.airportId=1;
airport.airportName="Kempegowda";

Terminal terminal=new Terminal();
terminal.terminalId=101;
terminal.terminalName="A";

airport.terminal=terminal;
airport.getAirportDetails();

System.out.println("End of main");
}
}