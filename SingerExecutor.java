class SingerExecutor {

    public static void main(String[] args) {

        Singer singer = new Singer();

        singer.addSinger("Arijit Singh");
        singer.addSinger("Shreya Ghoshal");
        singer.addSinger("Sonu Nigam");
        singer.addSinger("Neha Kakkar");
        singer.addSinger("Armaan Malik");
        singer.addSinger("KK");
        singer.addSinger("Sunidhi Chauhan");
        singer.addSinger("Lata Mangeshkar");
        singer.addSinger("Asha Bhosle");
        singer.addSinger("Atif Aslam");

        System.out.println("----------------");
        singer.getSingers();

        System.out.println("----------------");
        String name = singer.getSingerByName("KK");
        System.out.println(name + " is available");

        System.out.println("----------------");
        boolean updated = singer.updateSinger("KK", "Krishnakumar Kunnath");
        System.out.println(updated);
        singer.getSingers();

        System.out.println("----------------");
        boolean deleted = singer.deleteSinger("Krishnakumar Kunnath");
        System.out.println(deleted);

        System.out.println("----------------");
        singer.getSingers();
    }
}