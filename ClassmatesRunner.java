class Classmates {
    public static void logIn(String email, String password) {
        System.out.println("Classmates login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Classmates login using phone number");
    }
}

class ClassmatesRunner {
    public static void main(String[] args) {
        Classmates.logIn("varsha.school@gmail.com","SchoolFriends77");
        Classmates.logIn(9738456102L,"BatchMeet55");
    }
}