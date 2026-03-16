class Flickr {
    public static void logIn(String email, String password) {
        System.out.println("Flickr login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("Flickr login using phone number");
    }
}

class FlickrRunner {
    public static void main(String[] args) {
        Flickr.logIn("varsha.photos@gmail.com","PhotoShare99");
        Flickr.logIn(9065432178L,"GalleryView77");
    }
}