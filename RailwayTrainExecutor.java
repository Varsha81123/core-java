class RailwayTrainExecutor{

  public static void main(String[] args){

        System.out.println("Start of main");

        RailwayTrain train = new RailwayTrain();
        train.trainId = 101;
        train.trainName = "Shatabdi Express";

        Coach coach = new Coach();
        coach.coachNumber = 1;
        coach.coachType = "AC Chair Car";

        train.coach = coach;

        train.getTrainDetails();

        System.out.println("End of main");
  }
}