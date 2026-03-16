class MeetMe {
    public static void logIn(String email, String password) {
        System.out.println("MeetMe login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("MeetMe login using phone number");
    }
}

class MeetMeRunner {
    public static void main(String[] args) {
        MeetMe.logIn("varsha.meet@gmail.com","FriendCircle55");
        MeetMe.logIn(9287645101L,"HelloMeet22");
    }
}