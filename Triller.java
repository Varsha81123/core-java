class Triller {
    public static void logIn(String email, String password) {
        System.out.println("Triller login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Triller login using phone number");
    }
}

class TrillerRunner {
    public static void main(String[] args) {
        Triller.logIn("varsha.triller@gmail.com","MusicClip55");
        Triller.logIn(9287645128L,"BeatVideo22");
    }
}