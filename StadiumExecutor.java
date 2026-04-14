class StadiumExecutor{

public static void main(String[] args){

        System.out.println("Start of main");

        Stadium stadium = new Stadium();
        stadium.stadiumId = 1;
        stadium.stadiumName = "Chinnaswamy Stadium";

        SeatingSection seatingSection = new SeatingSection();
        seatingSection.sectionNumber = 101;
        seatingSection.sectionType = "VIP";

        stadium.seatingSection = seatingSection;

        stadium.getStadiumDetails();

        System.out.println("End of main");
  }
}