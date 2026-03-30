class OttExecutor {
    public static void main(String[] args) {
        Subscription s1 = new Subscription();
        s1.subId = 401; s1.planName = "Premium"; s1.price = 149.0; s1.validityDays = 30; s1.allowsOfflineDownload = true;
        OttPlatform o1 = new OttPlatform();
        o1.platformName = "Netflix"; o1.topMovie = "Stranger Things"; o1.totalUsersInMillions = 230; o1.region = "Global"; o1.subscription = s1;
        o1.getOttDetails(); System.out.println("----------------");

        Subscription s2 = new Subscription();
        s2.subId = 402; s2.planName = "Mobile Only"; s2.price = 499.0; s2.validityDays = 365; s2.allowsOfflineDownload = false;
        OttPlatform o2 = new OttPlatform();
        o2.platformName = "Amazon Prime"; o2.topMovie = "The Boys"; o2.totalUsersInMillions = 200; o2.region = "India"; o2.subscription = s2;
        o2.getOttDetails(); System.out.println("----------------");

        Subscription s3 = new Subscription();
        s3.subId = 403; s3.planName = "Super"; s3.price = 899.0; s3.validityDays = 365; s3.allowsOfflineDownload = true;
        OttPlatform o3 = new OttPlatform();
        o3.platformName = "Hotstar"; o3.topMovie = "Avengers"; o3.totalUsersInMillions = 50; o3.region = "Asia"; o3.subscription = s3;
        o3.getOttDetails(); System.out.println("----------------");

        Subscription s4 = new Subscription();
        s4.subId = 404; s4.planName = "Basic"; s4.price = 199.0; s4.validityDays = 28; s4.allowsOfflineDownload = false;
        OttPlatform o4 = new OttPlatform();
        o4.platformName = "Zee5"; o4.topMovie = "RRR"; o4.totalUsersInMillions = 30; o4.region = "India"; o4.subscription = s4;
        o4.getOttDetails(); System.out.println("----------------");

        Subscription s5 = new Subscription();
        s5.subId = 405; s5.planName = "Gold"; s5.price = 999.0; s5.validityDays = 180; s5.allowsOfflineDownload = true;
        OttPlatform o5 = new OttPlatform();
        o5.platformName = "SonyLiv"; o5.topMovie = "Scam 1992"; o5.totalUsersInMillions = 25; o5.region = "India"; o5.subscription = s5;
        o5.getOttDetails(); System.out.println("----------------");

        Subscription s6 = new Subscription();
        s6.subId = 406; s6.planName = "Duo"; s6.price = 299.0; s6.validityDays = 30; s6.allowsOfflineDownload = true;
        OttPlatform o6 = new OttPlatform();
        o6.platformName = "Hulu"; o6.topMovie = "The Bear"; o6.totalUsersInMillions = 48; o6.region = "USA"; o6.subscription = s6;
        o6.getOttDetails(); System.out.println("----------------");

        Subscription s7 = new Subscription();
        s7.subId = 407; s7.planName = "Family"; s7.price = 1199.0; s7.validityDays = 365; s7.allowsOfflineDownload = true;
        OttPlatform o7 = new OttPlatform();
        o7.platformName = "Disney Plus"; o7.topMovie = "Mandalorian"; o7.totalUsersInMillions = 160; o7.region = "Global"; o7.subscription = s7;
        o7.getOttDetails(); System.out.println("----------------");

        Subscription s8 = new Subscription();
        s8.subId = 408; s8.planName = "Lite"; s8.price = 99.0; s8.validityDays = 15; s8.allowsOfflineDownload = false;
        OttPlatform o8 = new OttPlatform();
        o8.platformName = "JioCinema"; o8.topMovie = "IPL"; o8.totalUsersInMillions = 100; o8.region = "India"; o8.subscription = s8;
        o8.getOttDetails(); System.out.println("----------------");

        Subscription s9 = new Subscription();
        s9.subId = 409; s9.planName = "Standard"; s9.price = 649.0; s9.validityDays = 90; s9.allowsOfflineDownload = true;
        OttPlatform o9 = new OttPlatform();
        o9.platformName = "Apple TV"; o9.topMovie = "Ted Lasso"; o9.totalUsersInMillions = 25; o9.region = "Global"; o9.subscription = s9;
        o9.getOttDetails(); System.out.println("----------------");

        Subscription s10 = new Subscription();
        s10.subId = 410; s10.planName = "Trial"; s10.price = 0.0; s10.validityDays = 7; s10.allowsOfflineDownload = false;
        OttPlatform o10 = new OttPlatform();
        o10.platformName = "Paramount"; o10.topMovie = "Halo"; o10.totalUsersInMillions = 40; o10.region = "UK"; o10.subscription = s10;
        o10.getOttDetails(); System.out.println("----------------");

        Subscription s11 = new Subscription();
        s11.subId = 411; s11.planName = "Ultra"; s11.price = 1599.0; s11.validityDays = 365; s11.allowsOfflineDownload = true;
        OttPlatform o11 = new OttPlatform();
        o11.platformName = "HBO Max"; o11.topMovie = "Game of Thrones"; o11.totalUsersInMillions = 75; o11.region = "USA"; o11.subscription = s11;
        o11.getOttDetails(); System.out.println("----------------");

        Subscription s12 = new Subscription();
        s12.subId = 412; s12.planName = "Student"; s12.price = 59.0; s12.validityDays = 30; s12.allowsOfflineDownload = true;
        OttPlatform o12 = new OttPlatform();
        o12.platformName = "Discovery"; o12.topMovie = "Planet Earth"; o12.totalUsersInMillions = 22; o12.region = "Europe"; o12.subscription = s12;
        o12.getOttDetails(); System.out.println("----------------");

        Subscription s13 = new Subscription();
        s13.subId = 413; s13.planName = "VIP"; s13.price = 399.0; s13.validityDays = 365; s13.allowsOfflineDownload = false;
        OttPlatform o13 = new OttPlatform();
        o13.platformName = "Aha"; o13.topMovie = "Pushpa"; o13.totalUsersInMillions = 15; o13.region = "South India"; o13.subscription = s13;
        o13.getOttDetails(); System.out.println("----------------");

        Subscription s14 = new Subscription();
        s14.subId = 414; s14.planName = "Mega"; s14.price = 799.0; s14.validityDays = 120; s14.allowsOfflineDownload = true;
        OttPlatform o14 = new OttPlatform();
        o14.platformName = "Crunchyroll"; o14.topMovie = "Naruto"; o14.totalUsersInMillions = 10; o14.region = "Global"; o14.subscription = s14;
        o14.getOttDetails(); System.out.println("----------------");

        Subscription s15 = new Subscription();
        s15.subId = 415; s15.planName = "Pro"; s15.price = 550.0; s15.validityDays = 60; s15.allowsOfflineDownload = true;
        OttPlatform o15 = new OttPlatform();
        o15.platformName = "Voot"; o15.topMovie = "Bigg Boss"; o15.totalUsersInMillions = 12; o15.region = "India"; o15.subscription = s15;
        o15.getOttDetails(); System.out.println("----------------");

        Subscription s16 = new Subscription();
        s16.subId = 416; s16.planName = "Essential"; s16.price = 250.0; s16.validityDays = 30; s16.allowsOfflineDownload = false;
        OttPlatform o16 = new OttPlatform();
        o16.platformName = "Peacock"; o16.topMovie = "The Office"; o16.totalUsersInMillions = 20; o16.region = "USA"; o16.subscription = s16;
        o16.getOttDetails(); System.out.println("----------------");

        Subscription s17 = new Subscription();
        s17.subId = 417; s17.planName = "Bronze"; s17.price = 120.0; s17.validityDays = 28; s17.allowsOfflineDownload = false;
        OttPlatform o17 = new OttPlatform();
        o17.platformName = "SunNxt"; o17.topMovie = "Beast"; o17.totalUsersInMillions = 8; o17.region = "Tamil Nadu"; o17.subscription = s17;
        o17.getOttDetails(); System.out.println("----------------");

        Subscription s18 = new Subscription();
        s18.subId = 418; s18.planName = "Silver"; s18.price = 450.0; s18.validityDays = 90; s18.allowsOfflineDownload = true;
        OttPlatform o18 = new OttPlatform();
        o18.platformName = "Mubi"; o18.topMovie = "Parasite"; o18.totalUsersInMillions = 5; o18.region = "Global"; o18.subscription = s18;
        o18.getOttDetails(); System.out.println("----------------");

        Subscription s19 = new Subscription();
        s19.subId = 419; s19.planName = "Platinum"; s19.price = 2000.0; s19.validityDays = 730; s19.allowsOfflineDownload = true;
        OttPlatform o19 = new OttPlatform();
        o19.platformName = "AltBalaji"; o19.topMovie = "Lock Upp"; o19.totalUsersInMillions = 9; o19.region = "India"; o19.subscription = s19;
        o19.getOttDetails(); System.out.println("----------------");

        Subscription s20 = new Subscription();
        s20.subId = 420; s20.planName = "Starter"; s20.price = 19.0; s20.validityDays = 1; s20.allowsOfflineDownload = false;
        OttPlatform o20 = new OttPlatform();
        o20.platformName = "Hoichoi"; o20.topMovie = "Byomkesh"; o20.totalUsersInMillions = 4; o20.region = "Bengal"; o20.subscription = s20;
        o20.getOttDetails(); System.out.println("----------------");

        Subscription s21 = new Subscription();
        s21.subId = 421; s21.planName = "Night Owl"; s21.price = 80.0; s21.validityDays = 30; s21.allowsOfflineDownload = false;
        OttPlatform o21 = new OttPlatform();
        o21.platformName = "EpicON"; o21.topMovie = "History TV"; o21.totalUsersInMillions = 2; o21.region = "India"; o21.subscription = s21;
        o21.getOttDetails(); System.out.println("----------------");

        Subscription s22 = new Subscription();
        s22.subId = 422; s22.planName = "Streamer"; s22.price = 330.0; s22.validityDays = 30; s22.allowsOfflineDownload = true;
        OttPlatform o22 = new OttPlatform();
        o22.platformName = "Britbox"; o22.topMovie = "Sherlock"; o22.totalUsersInMillions = 3; o22.region = "UK"; o22.subscription = s22;
        o22.getOttDetails(); System.out.println("----------------");

        Subscription s23 = new Subscription();
        s23.subId = 423; s23.planName = "Plus"; s23.price = 150.0; s23.validityDays = 30; s23.allowsOfflineDownload = true;
        OttPlatform o23 = new OttPlatform();
        o23.platformName = "ErosNow"; o23.topMovie = "Bajirao"; o23.totalUsersInMillions = 11; o23.region = "Global"; o23.subscription = s23;
        o23.getOttDetails(); System.out.println("----------------");

        Subscription s24 = new Subscription();
        s24.subId = 424; s24.planName = "Mini"; s24.price = 25.0; s24.validityDays = 7; s24.allowsOfflineDownload = false;
        OttPlatform o24 = new OttPlatform();
        o24.platformName = "Manorama"; o24.topMovie = "Priyan"; o24.totalUsersInMillions = 2; o24.region = "Kerala"; o24.subscription = s24;
        o24.getOttDetails(); System.out.println("----------------");

        Subscription s25 = new Subscription();
        s25.subId = 425; s25.planName = "Holiday"; s25.price = 110.0; s25.validityDays = 15; s25.allowsOfflineDownload = true;
        OttPlatform o25 = new OttPlatform();
        o25.platformName = "Shudder"; o25.topMovie = "Host"; o25.totalUsersInMillions = 1; o25.region = "Canada"; o25.subscription = s25;
        o25.getOttDetails(); System.out.println("----------------");

        Subscription s26 = new Subscription();
        s26.subId = 426; s26.planName = "Annual"; s26.price = 2500.0; s26.validityDays = 365; s26.allowsOfflineDownload = true;
        OttPlatform o26 = new OttPlatform();
        o26.platformName = "Crave"; o26.topMovie = "Succession"; o26.totalUsersInMillions = 3; o26.region = "Canada"; o26.subscription = s26;
        o26.getOttDetails(); System.out.println("----------------");

        Subscription s27 = new Subscription();
        s27.subId = 427; s27.planName = "Trial-2"; s27.price = 1.0; s27.validityDays = 3; s27.allowsOfflineDownload = false;
        OttPlatform o27 = new OttPlatform();
        o27.platformName = "Rakuten"; o27.topMovie = "Oldboy"; o27.totalUsersInMillions = 6; o27.region = "Japan"; o27.subscription = s27;
        o27.getOttDetails(); System.out.println("----------------");

        Subscription s28 = new Subscription();
        s28.subId = 428; s28.planName = "Maximus"; s28.price = 5000.0; s28.validityDays = 1000; s28.allowsOfflineDownload = true;
        OttPlatform o28 = new OttPlatform();
        o28.platformName = "Viutv"; o28.topMovie = "Mirror"; o28.totalUsersInMillions = 4; o28.region = "HK"; o28.subscription = s28;
        o28.getOttDetails(); System.out.println("----------------");

        Subscription s29 = new Subscription();
        s29.subId = 429; s29.planName = "Solo"; s29.price = 135.0; s29.validityDays = 30; s29.allowsOfflineDownload = true;
        OttPlatform o29 = new OttPlatform();
        o29.platformName = "Shahid"; o29.topMovie = "Al Haiba"; o29.totalUsersInMillions = 7; o29.region = "Middle East"; o29.subscription = s29;
        o29.getOttDetails(); System.out.println("----------------");
    }
}