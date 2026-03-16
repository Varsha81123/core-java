class MindsChat {
    public static void logIn(String email, String password) {
        System.out.println("MindsChat login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("MindsChat login using phone number");
    }
}

class MindsChatRunner {
    public static void main(String[] args) {
        MindsChat.logIn("varsha.chatmind@gmail.com","MindTalk77");
        MindsChat.logIn(9287645800L,"IdeaShare11");
    }
}