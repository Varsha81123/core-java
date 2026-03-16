class LiveJournal {
    public static void logIn(String email, String password) {
        System.out.println("LiveJournal login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("LiveJournal login using phone number");
    }
}

class LiveJournalRunner {
    public static void main(String[] args) {
        LiveJournal.logIn("varsha.journal@gmail.com","LifeNote66");
        LiveJournal.logIn(8954321900L,"DailyWrite33");
    }
}