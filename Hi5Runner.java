class Hi5 {
    public static void logIn(String email, String password) {
        System.out.println("Hi5 login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Hi5 login using phone number");
    }
}

class Hi5Runner {
    public static void main(String[] args) {
        Hi5.logIn("varsha.hi5@gmail.com","FunChat22");
        Hi5.logIn(9623418600L,"FriendBuzz88");
    }
}