class VK {
    public static void logIn(String email, String password) {
        System.out.println("VK login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("VK login using phone number");
    }
}

class VKRunner {
    public static void main(String[] args) {
        VK.logIn("varsha.vk@gmail.com","ConnectWorld44");
        VK.logIn(9065412378L,"GlobalTalk66");
    }
}