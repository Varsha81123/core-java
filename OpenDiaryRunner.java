class OpenDiary {
    public static void logIn(String email, String password) {
        System.out.println("OpenDiary login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("OpenDiary login using phone number");
    }
}

class OpenDiaryRunner {
    public static void main(String[] args) {
        OpenDiary.logIn("varsha.diary@gmail.com","WriteLife22");
        OpenDiary.logIn(9065412600L,"StoryDay77");
    }
}