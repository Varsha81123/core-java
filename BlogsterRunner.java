class Blogster {
    public static void logIn(String email, String password) {
        System.out.println("Blogster login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Blogster login using phone number");
    }
}

class BlogsterRunner {
    public static void main(String[] args) {
        Blogster.logIn("varsha.blogster@gmail.com","BlogShare88");
        Blogster.logIn(9845124900L,"StoryWorld11");
    }
}