class Hashnode {
    public static void logIn(String email, String password) {
        System.out.println("Hashnode login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Hashnode login using phone number");
    }
}

class HashnodeRunner {
    public static void main(String[] args) {
        Hashnode.logIn("varsha.hashnode@gmail.com","DevStory99");
        Hashnode.logIn(9623419101L,"CodeTalk33");
    }
}