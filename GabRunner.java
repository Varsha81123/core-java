class Gab {
    public static void logIn(String email, String password) {
        System.out.println("Gab login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Gab login using phone number");
    }
}

class GabRunner {
    public static void main(String[] args) {
        Gab.logIn("varsha.gab@gmail.com","VoiceTalk88");
        Gab.logIn(9845011122L,"FreeSpeak44");
    }
}