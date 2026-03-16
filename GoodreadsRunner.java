class Goodreads {
    public static void logIn(String email, String password) {
        System.out.println("Goodreads login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Goodreads login using phone number");
    }
}

class GoodreadsRunner {
    public static void main(String[] args) {
        Goodreads.logIn("varsha.books@gmail.com","ReadBooks88");
        Goodreads.logIn(9845124500L,"StoryTalk33");
    }
}