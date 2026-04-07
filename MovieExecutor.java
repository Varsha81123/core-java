class MovieExecutor{
	
	public static void main(String[] args){
		
		Movie movie = new Movie();
		
		boolean added = movie.addCast("Ranbir Kapoor");
		System.out.println(added);
		
		added = movie.addCast("Alia Bhatt");
		System.out.println(added);
		
		added = movie.addCast("Shah Rukh Khan");
		System.out.println(added);
		
		added = movie.addCast("Deepika Padukone");
		System.out.println(added);
		
		added = movie.addCast("Salman Khan");
		System.out.println(added);
		
		added = movie.addCast("Katrina Kaif");
		System.out.println(added);
		
		added = movie.addCast("Hrithik Roshan");
		System.out.println(added);
		
		added = movie.addCast("Kiara Advani");
		System.out.println(added);
		
		added = movie.addCast("Varun Dhawan");
		System.out.println(added);
		
		// extra
		added = movie.addCast("Anushka Sharma");
		System.out.println(added);
		
		movie.getCasts();
		
		String cast = movie.getCastByName("Salman Khan");
		System.out.println(cast + "found");
		
		boolean update = movie.updateCast("Salman Khan", "Malaika Arora");
		System.out.println(update);
		
		movie.getCasts();
		
		
        boolean delete=movie.deleteCast("Salman Khan");
		System.out.println(delete);
		
		movie.getCasts();
		
	}
}