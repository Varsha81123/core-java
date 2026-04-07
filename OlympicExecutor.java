class OlympicExecutor{
	
	public static void main(String[] args){
		Olympic oly = new Olympic();
		
		boolean added = oly.addSportName("Swimming");
		System.out.println(added);
		
		added = oly.addSportName("Gymnastics");
		System.out.println(added);
		
		added = oly.addSportName("BasketBall");
		System.out.println(added);
		
		added = oly.addSportName("FootBall");
		System.out.println(added);
		
		added = oly.addSportName("VolleyBall");
		System.out.println(added);
		
		added = oly.addSportName("Cycling");
		System.out.println(added);
		
		added = oly.addSportName("Tennis");
		System.out.println(added);
		
		added = oly.addSportName("Ice Hockey");
		System.out.println(added);
		
		added = oly.addSportName("Athletics");
		System.out.println(added);
		
		added = oly.addSportName("Rowing");
		System.out.println(added);
		
		added = oly.addSportName("Skiing");
		System.out.println(added);
		
		//extra
		
		added = oly.addSportName("Chess");
		System.out.println(added);
		
		added = oly.addSportName("PowerLifting");
		System.out.println(added);
		
		added = oly.addSportName("Cricket");
		System.out.println(added);
		
		
		oly.getSportNames();
		
		String sportName = oly.getSportByName("Tennis");
		System.out.println(sportName + "found");
		
		boolean update = oly.getupdateSport("Tennis", "Cricket");
		System.out.println(update);
		
		oly.getSportNames();
		
		boolean delete=oly.deleteSport("Tennis");
		System.out.println(delete);
		
	}
}