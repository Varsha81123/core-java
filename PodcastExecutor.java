class PodcastExecutor {
    public static void main(String[] args) {
        Guest g1 = new Guest();
        g1.guestId = 801; g1.guestName = "Elon"; g1.occupation = "CEO"; g1.age = 52; g1.isReturning = true;
        Podcast p1 = new Podcast();
        p1.podcastTitle = "Future Tech"; p1.episodeNum = 1; p1.category = "Tech"; p1.durationMins = 120.5; p1.guest = g1;
        p1.getPodcastDetails(); System.out.println("----------------");

        Guest g2 = new Guest();
        g2.guestId = 802; g2.guestName = "Joe"; g2.occupation = "Comedian"; g2.age = 55; g2.isReturning = false;
        Podcast p2 = new Podcast();
        p2.podcastTitle = "Life Talks"; p2.episodeNum = 2; p2.category = "Comedy"; p2.durationMins = 180.0; p2.guest = g2;
        p2.getPodcastDetails(); System.out.println("----------------");

        Guest g3 = new Guest();
        g3.guestId = 803; g3.guestName = "Lex"; g3.occupation = "Researcher"; g3.age = 38; g3.isReturning = true;
        Podcast p3 = new Podcast();
        p3.podcastTitle = "AI Deep Dive"; p3.episodeNum = 3; p3.category = "Education"; p3.durationMins = 95.2; p3.guest = g3;
        p3.getPodcastDetails(); System.out.println("----------------");

        Guest g4 = new Guest();
        g4.guestId = 804; g4.guestName = "Sara"; g4.occupation = "Chef"; g4.age = 30; g4.isReturning = false;
        Podcast p4 = new Podcast();
        p4.podcastTitle = "Foodie Hub"; p4.episodeNum = 4; p4.category = "Cooking"; p4.durationMins = 45.0; p4.guest = g4;
        p4.getPodcastDetails(); System.out.println("----------------");

        Guest g5 = new Guest();
        g5.guestId = 805; g5.guestName = "Mark"; g5.occupation = "Athlete"; g5.age = 28; g5.isReturning = true;
        Podcast p5 = new Podcast();
        p5.podcastTitle = "Sports Zone"; p5.episodeNum = 5; p5.category = "Sports"; p5.durationMins = 60.0; p5.guest = g5;
        p5.getPodcastDetails(); System.out.println("----------------");

        Guest g6 = new Guest();
        g6.guestId = 806; g6.guestName = "Nina"; g6.occupation = "Author"; g6.age = 42; g6.isReturning = false;
        Podcast p6 = new Podcast();
        p6.podcastTitle = "Book Worm"; p6.episodeNum = 6; p6.category = "Literature"; p6.durationMins = 75.5; p6.guest = g6;
        p6.getPodcastDetails(); System.out.println("----------------");

        Guest g7 = new Guest();
        g7.guestId = 807; g7.guestName = "David"; g7.occupation = "Doctor"; g7.age = 48; g7.isReturning = true;
        Podcast p7 = new Podcast();
        p7.podcastTitle = "Health First"; p7.episodeNum = 7; p7.category = "Medical"; p7.durationMins = 50.2; p7.guest = g7;
        p7.getPodcastDetails(); System.out.println("----------------");

        Guest g8 = new Guest();
        g8.guestId = 808; g8.guestName = "Emma"; g8.occupation = "Singer"; g8.age = 25; g8.isReturning = false;
        Podcast p8 = new Podcast();
        p8.podcastTitle = "Music Beats"; p8.episodeNum = 8; p8.category = "Music"; p8.durationMins = 40.0; p8.guest = g8;
        p8.getPodcastDetails(); System.out.println("----------------");

        Guest g9 = new Guest();
        g9.guestId = 809; g9.guestName = "Paul"; g9.occupation = "Lawyer"; g9.age = 50; g9.isReturning = true;
        Podcast p9 = new Podcast();
        p9.podcastTitle = "Legal Mind"; p9.episodeNum = 9; p9.category = "Law"; p9.durationMins = 85.0; p9.guest = g9;
        p9.getPodcastDetails(); System.out.println("----------------");

        Guest g10 = new Guest();
        g10.guestId = 810; g10.guestName = "Zoe"; g10.occupation = "Artist"; g10.age = 33; g10.isReturning = false;
        Podcast p10 = new Podcast();
        p10.podcastTitle = "Artistic Flow"; p10.episodeNum = 10; p10.category = "Art"; p10.durationMins = 55.5; p10.guest = g10;
        p10.getPodcastDetails(); System.out.println("----------------");

        Guest g11 = new Guest();
        g11.guestId = 811; g11.guestName = "Rick"; g11.occupation = "Scientist"; g11.age = 60; g11.isReturning = true;
        Podcast p11 = new Podcast();
        p11.podcastTitle = "Lab Notes"; p11.episodeNum = 11; p11.category = "Science"; p11.durationMins = 110.0; p11.guest = g11;
        p11.getPodcastDetails(); System.out.println("----------------");

        Guest g12 = new Guest();
        g12.guestId = 812; g12.guestName = "Amy"; g12.occupation = "Developer"; g12.age = 27; g12.isReturning = false;
        Podcast p12 = new Podcast();
        p12.podcastTitle = "Code Break"; p12.episodeNum = 12; p12.category = "Coding"; p12.durationMins = 30.8; p12.guest = g12;
        p12.getPodcastDetails(); System.out.println("----------------");

        Guest g13 = new Guest();
        g13.guestId = 813; g13.guestName = "Tom"; g13.occupation = "Vlogger"; g13.age = 22; g13.isReturning = true;
        Podcast p13 = new Podcast();
        p13.podcastTitle = "Daily Vlog"; p13.episodeNum = 13; p13.category = "Entertainment"; p13.durationMins = 20.5; p13.guest = g13;
        p13.getPodcastDetails(); System.out.println("----------------");

        Guest g14 = new Guest();
        g14.guestId = 814; g14.guestName = "Ben"; g14.occupation = "Pilot"; g14.age = 45; g14.isReturning = false;
        Podcast p14 = new Podcast();
        p14.podcastTitle = "Sky High"; p14.episodeNum = 14; p14.category = "Aviation"; p14.durationMins = 65.0; p14.guest = g14;
        p14.getPodcastDetails(); System.out.println("----------------");

        Guest g15 = new Guest();
        g15.guestId = 815; g15.guestName = "Lily"; g15.occupation = "Teacher"; g15.age = 39; g15.isReturning = true;
        Podcast p15 = new Podcast();
        p15.podcastTitle = "Classroom"; p15.episodeNum = 15; p15.category = "Education"; p15.durationMins = 40.4; p15.guest = g15;
        p15.getPodcastDetails(); System.out.println("----------------");

        Guest g16 = new Guest();
        g16.guestId = 816; g16.guestName = "Sam"; g16.occupation = "Gamer"; g16.age = 19; g16.isReturning = false;
        Podcast p16 = new Podcast();
        p16.podcastTitle = "Level Up"; p16.episodeNum = 16; p16.category = "Gaming"; p16.durationMins = 150.0; p16.guest = g16;
        p16.getPodcastDetails(); System.out.println("----------------");

        Guest g17 = new Guest();
        g17.guestId = 817; g17.guestName = "Oscar"; g17.occupation = "Actor"; g17.age = 51; g17.isReturning = true;
        Podcast p17 = new Podcast();
        p17.podcastTitle = "Cinema Scope"; p17.episodeNum = 17; p17.category = "Movies"; p17.durationMins = 80.0; p17.guest = g17;
        p17.getPodcastDetails(); System.out.println("----------------");

        Guest g18 = new Guest();
        g18.guestId = 818; g18.guestName = "Kim"; g18.occupation = "Stylist"; g18.age = 34; g18.isReturning = false;
        Podcast p18 = new Podcast();
        p18.podcastTitle = "Fashion Fix"; p18.episodeNum = 18; p18.category = "Fashion"; p18.durationMins = 35.0; p18.guest = g18;
        p18.getPodcastDetails(); System.out.println("----------------");

        Guest g19 = new Guest();
        g19.guestId = 819; g19.guestName = "Hans"; g19.occupation = "Architect"; g19.age = 44; g19.isReturning = true;
        Podcast p19 = new Podcast();
        p19.podcastTitle = "Blueprint"; p19.episodeNum = 19; p19.category = "Design"; p19.durationMins = 70.0; p19.guest = g19;
        p19.getPodcastDetails(); System.out.println("----------------");

        Guest g20 = new Guest();
        g20.guestId = 820; g20.guestName = "Tina"; g20.occupation = "Nurse"; g20.age = 29; g20.isReturning = false;
        Podcast p20 = new Podcast();
        p20.podcastTitle = "Caring Hands"; p20.episodeNum = 20; p20.category = "Medical"; p20.durationMins = 42.5; p20.guest = g20;
        p20.getPodcastDetails(); System.out.println("----------------");

        Guest g21 = new Guest();
        g21.guestId = 821; g21.guestName = "Leo"; g21.occupation = "Farmer"; g21.age = 58; g21.isReturning = true;
        Podcast p21 = new Podcast();
        p21.podcastTitle = "Green Earth"; p21.episodeNum = 21; p21.category = "Nature"; p21.durationMins = 90.0; p21.guest = g21;
        p21.getPodcastDetails(); System.out.println("----------------");

        Guest g22 = new Guest();
        g22.guestId = 822; g22.guestName = "Mia"; g22.occupation = "Dancer"; g22.age = 24; g22.isReturning = false;
        Podcast p22 = new Podcast();
        p22.podcastTitle = "Rhythm"; p22.episodeNum = 22; p22.category = "Art"; p22.durationMins = 38.0; p22.guest = g22;
        p22.getPodcastDetails(); System.out.println("----------------");

        Guest g23 = new Guest();
        g23.guestId = 823; g23.guestName = "Ryan"; g23.occupation = "Soldier"; g23.age = 35; g23.isReturning = true;
        Podcast p23 = new Podcast();
        p23.podcastTitle = "Frontline"; p23.episodeNum = 23; p23.category = "History"; p23.durationMins = 100.0; p23.guest = g23;
        p23.getPodcastDetails(); System.out.println("----------------");

        Guest g24 = new Guest();
        g24.guestId = 824; g24.guestName = "Eve"; g24.occupation = "Hacker"; g24.age = 26; g24.isReturning = false;
        Podcast p24 = new Podcast();
        p24.podcastTitle = "Cyber Security"; p24.episodeNum = 24; p24.category = "Tech"; p24.durationMins = 130.0; p24.guest = g24;
        p24.getPodcastDetails(); System.out.println("----------------");

        Guest g25 = new Guest();
        g25.guestId = 825; g25.guestName = "Gary"; g25.occupation = "Investor"; g25.age = 47; g25.isReturning = true;
        Podcast p25 = new Podcast();
        p25.podcastTitle = "Wealth Hub"; p25.episodeNum = 25; p25.category = "Finance"; p25.durationMins = 68.5; p25.guest = g25;
        p25.getPodcastDetails(); System.out.println("----------------");

        Guest g26 = new Guest();
        g26.guestId = 826; g26.guestName = "Rose"; g26.occupation = "Florist"; g26.age = 31; g26.isReturning = false;
        Podcast p26 = new Podcast();
        p26.podcastTitle = "Bloom"; p26.episodeNum = 26; p26.category = "Lifestyle"; p26.durationMins = 33.0; p26.guest = g26;
        p26.getPodcastDetails(); System.out.println("----------------");

        Guest g27 = new Guest();
        g27.guestId = 827; g27.guestName = "Kyle"; g27.occupation = "Mechanic"; g27.age = 40; g27.isReturning = true;
        Podcast p27 = new Podcast();
        p27.podcastTitle = "Auto Talk"; p27.episodeNum = 27; p27.category = "Cars"; p27.durationMins = 52.0; p27.guest = g27;
        p27.getPodcastDetails(); System.out.println("----------------");

        Guest g28 = new Guest();
        g28.guestId = 828; g28.guestName = "Jade"; g28.occupation = "Yoga Guru"; g28.age = 36; g28.isReturning = false;
        Podcast p28 = new Podcast();
        p28.podcastTitle = "Zen State"; p28.episodeNum = 28; p28.category = "Wellness"; p28.durationMins = 44.0; p28.guest = g28;
        p28.getPodcastDetails(); System.out.println("----------------");

        Guest g29 = new Guest();
        g29.guestId = 829; g29.guestName = "Will"; g29.occupation = "Pilot"; g29.age = 43; g29.isReturning = true;
        Podcast p29 = new Podcast();
        p29.podcastTitle = "Airwaves"; p29.episodeNum = 29; p29.category = "Travel"; p29.durationMins = 62.0; p29.guest = g29;
        p29.getPodcastDetails(); System.out.println("----------------");
    }
}