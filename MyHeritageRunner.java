class MyHeritage {
    public static void logIn(String email, String password) {
        System.out.println("MyHeritage login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("MyHeritage login using phone number");
    }
}

class MyHeritageRunner {
    public static void main(String[] args) {
        MyHeritage.logIn("varsha.heritage@gmail.com","FamilyTree88");
        MyHeritage.logIn(9845123100L,"HistorySearch22");
    }
}