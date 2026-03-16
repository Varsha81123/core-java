class Blogger {
    public static void logIn(String email, String password) {
        System.out.println("Blogger login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Blogger login using phone number");
    }
}

class BloggerRunner {
    public static void main(String[] args) {
        Blogger.logIn("varsha.blogger@gmail.com","BlogPage99");
        Blogger.logIn(9401765800L,"PostWrite33");
    }
}