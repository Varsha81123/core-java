class Gym{
int gymID;
String gymName;
String location;
double membershipFee;
String timings;
Trainer trainer;

public void getGymDetails(){
System.out.println("Gym ID:"+gymID);
System.out.println("Gym Name:"+gymName);
System.out.println("Location:"+location);
System.out.println("Membership Fee:"+membershipFee);
System.out.println("Timings:"+timings);
trainer.getTrainerDetails();
}
}
