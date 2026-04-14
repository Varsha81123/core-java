class Stadium{

int stadiumId;
String stadiumName;

SeatingSection seatingSection;

  public void getStadiumDetails() {

        System.out.println("Start of getStadiumDetails");
        System.out.println("Stadium ID: " + stadiumId);
        System.out.println("Stadium Name: " + stadiumName);
		seatingSection.getSeatingSectionDetails();
		System.out.println("End of getStadiumDetails");
  }
}