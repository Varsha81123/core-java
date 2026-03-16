class SpaceHey {
    public static void logIn(String email, String password) {
        System.out.println("SpaceHey login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("SpaceHey login using phone number");
    }
}

class SpaceHeyRunner {
    public static void main(String[] args) {
        SpaceHey.logIn("varsha.spacehey@gmail.com","RetroNet55");
        SpaceHey.logIn(9287645100L,"FriendZone88");
    }
}