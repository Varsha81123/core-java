class RailwayTrain{

int trainId;
String trainName;

Coach coach;

  public void getTrainDetails(){
	System.out.println("Start of getTrainDetails");
    System.out.println("Train ID: " + trainId);
    System.out.println("Train Name: " + trainName);
	coach.getCoachDetails();
	System.out.println("End of getTrainDetails");
  }
}