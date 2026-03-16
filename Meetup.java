class Meetup {
    public static void logIn(String email, String password) {
        System.out.println("Meetup login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Meetup login using phone number");
    }
}

class MeetupRunner {
    public static void main(String[] args) {
        Meetup.logIn("varsha.events@gmail.com","MeetPlan44");
        Meetup.logIn(9176543281L,"GroupEvent22");
    }
}