class Movie{
int movieID;
String title;
String genre;
double budget;
String language;
Actor actor;

public void getMovieDetails(){
System.out.println("Movie ID:"+movieID);
System.out.println("Title:"+title);
System.out.println("Genre:"+genre);
System.out.println("Budget:"+budget);
System.out.println("Language:"+language);
actor.getActorDetails();
}
}