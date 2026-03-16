class Tagged {
    public static void logIn(String email, String password) {
        System.out.println("Tagged login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Tagged login using phone number");
    }
}

class TaggedRunner {
    public static void main(String[] args) {
        Tagged.logIn("varsha.tagged@gmail.com","MeetFriends55");
        Tagged.logIn(9738456000L,"ChatCircle99");
    }
}