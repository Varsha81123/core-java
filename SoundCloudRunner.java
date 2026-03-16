class SoundCloud {
    public static void logIn(String email, String password) {
        System.out.println("SoundCloud login using email");
    }

    public static void logIn(long phoneNumber, String password) {
        System.out.println("SoundCloud login using phone number");
    }
}

class SoundCloudRunner {
    public static void main(String[] args) {
        SoundCloud.logIn("varsha.music@gmail.com","MusicBeat99");
        SoundCloud.logIn(9623418800L,"TrackShare22");
    }
}