class KaggleCommunity {
    public static void logIn(String email, String password) {
        System.out.println("KaggleCommunity login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("KaggleCommunity login using phone number");
    }
}

class KaggleCommunityRunner {
    public static void main(String[] args) {
        KaggleCommunity.logIn("varsha.kaggle@gmail.com","DataScience77");
        KaggleCommunity.logIn(8954322001L,"MLProject55");
    }
}