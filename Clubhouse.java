class Clubhouse {
    public static void logIn(String email, String password) {
        System.out.println("Clubhouse login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Clubhouse login using phone number");
    }
}

class ClubhouseRunner {
    public static void main(String[] args) {
        Clubhouse.logIn("varsha.voice@gmail.com","RoomTalk88");
        Clubhouse.logIn(9287645123L,"AudioMeet66");
    }
}