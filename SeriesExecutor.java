class SeriesExecutor {
    public static void main(String[] args) {
        Episode e1 = new Episode();
        e1.episodeId = 701; e1.episodeTitle = "Winter is Coming"; e1.airTimeHrs = 1.0; e1.views = 1500000; e1.isFiller = false;
        Series s1 = new Series();
        s1.seriesName = "Game of Thrones"; s1.genre = "Fantasy"; s1.imdbRating = 9.2; s1.totalSeasons = 8; s1.episode = e1;
        s1.getSeriesDetails(); System.out.println("----------------");

        Episode e2 = new Episode();
        e2.episodeId = 702; e2.episodeTitle = "The Vanishing"; e2.airTimeHrs = 0.8; e2.views = 1200000; e2.isFiller = false;
        Series s2 = new Series();
        s2.seriesName = "Stranger Things"; s2.genre = "Sci-Fi"; s2.imdbRating = 8.7; s2.totalSeasons = 4; s2.episode = e2;
        s2.getSeriesDetails(); System.out.println("----------------");

        Episode e3 = new Episode();
        e3.episodeId = 703; e3.episodeTitle = "Pilot"; e3.airTimeHrs = 0.9; e3.views = 2000000; e3.isFiller = false;
        Series s3 = new Series();
        s3.seriesName = "Breaking Bad"; s3.genre = "Drama"; s3.imdbRating = 9.5; s3.totalSeasons = 5; s3.episode = e3;
        s3.getSeriesDetails(); System.out.println("----------------");

        Episode e4 = new Episode();
        e4.episodeId = 704; e4.episodeTitle = "Days Gone Bye"; e4.airTimeHrs = 1.1; e4.views = 900000; e4.isFiller = false;
        Series s4 = new Series();
        s4.seriesName = "The Walking Dead"; s4.genre = "Horror"; s4.imdbRating = 8.1; s4.totalSeasons = 11; s4.episode = e4;
        s4.getSeriesDetails(); System.out.println("----------------");

        Episode e5 = new Episode();
        e5.episodeId = 705; e5.episodeTitle = "The National Anthem"; e5.airTimeHrs = 1.0; e5.views = 850000; e5.isFiller = false;
        Series s5 = new Series();
        s5.seriesName = "Black Mirror"; s5.genre = "Anthology"; s5.imdbRating = 8.8; s5.totalSeasons = 6; s5.episode = e5;
        s5.getSeriesDetails(); System.out.println("----------------");

        Episode e6 = new Episode();
        e6.episodeId = 706; e6.episodeTitle = "The Heist"; e6.airTimeHrs = 0.7; e6.views = 1100000; e6.isFiller = true;
        Series s6 = new Series();
        s6.seriesName = "Money Heist"; s6.genre = "Action"; s6.imdbRating = 8.2; s6.totalSeasons = 5; s6.episode = e6;
        s6.getSeriesDetails(); System.out.println("----------------");

        Episode e7 = new Episode();
        e7.episodeId = 707; e7.episodeTitle = "Red Light"; e7.airTimeHrs = 0.9; e7.views = 3000000; e7.isFiller = false;
        Series s7 = new Series();
        s7.seriesName = "Squid Game"; s7.genre = "Thriller"; s7.imdbRating = 8.0; s7.totalSeasons = 1; s7.episode = e7;
        s7.getSeriesDetails(); System.out.println("----------------");

        Episode e8 = new Episode();
        e8.episodeId = 708; e8.episodeTitle = "The Reichenbach Fall"; e8.airTimeHrs = 1.5; e8.views = 700000; e8.isFiller = false;
        Series s8 = new Series();
        s8.seriesName = "Sherlock"; s8.genre = "Mystery"; s8.imdbRating = 9.1; s8.totalSeasons = 4; s8.episode = e8;
        s8.getSeriesDetails(); System.out.println("----------------");

        Episode e9 = new Episode();
        e9.episodeId = 709; e9.episodeTitle = "The Morning After"; e9.airTimeHrs = 0.8; e9.views = 500000; e9.isFiller = true;
        Series s9 = new Series();
        s9.seriesName = "The Witcher"; s9.genre = "Fantasy"; s9.imdbRating = 8.1; s9.totalSeasons = 3; s9.episode = e9;
        s9.getSeriesDetails(); System.out.println("----------------");

        Episode e10 = new Episode();
        e10.episodeId = 710; e10.episodeTitle = "Viper"; e10.airTimeHrs = 0.7; e10.views = 400000; e10.isFiller = false;
        Series s10 = new Series();
        s10.seriesName = "Gotham"; s10.genre = "Crime"; s10.imdbRating = 7.8; s10.totalSeasons = 5; s10.episode = e10;
        s10.getSeriesDetails(); System.out.println("----------------");

        Episode e11 = new Episode();
        e11.episodeId = 711; e11.episodeTitle = "Reunion"; e11.airTimeHrs = 0.95; e11.views = 650000; e11.isFiller = false;
        Series s11 = new Series();
        s11.seriesName = "Succession"; s11.genre = "Business"; s11.imdbRating = 8.9; s11.totalSeasons = 4; s11.episode = e11;
        s11.getSeriesDetails(); System.out.println("----------------");

        Episode e12 = new Episode();
        e12.episodeId = 712; e12.episodeTitle = "Chapter One"; e12.airTimeHrs = 0.85; e12.views = 1000000; e12.isFiller = false;
        Series s12 = new Series();
        s12.seriesName = "The Crown"; s12.genre = "History"; s12.imdbRating = 8.6; s12.totalSeasons = 6; s12.episode = e12;
        s12.getSeriesDetails(); System.out.println("----------------");

        Episode e13 = new Episode();
        e13.episodeId = 713; e13.episodeTitle = "The Ghost"; e13.airTimeHrs = 1.0; e13.views = 300000; e13.isFiller = true;
        Series s13 = new Series();
        s13.seriesName = "Haunting of Hill House"; s13.genre = "Horror"; s13.imdbRating = 8.6; s13.totalSeasons = 1; s13.episode = e13;
        s13.getSeriesDetails(); System.out.println("----------------");

        Episode e14 = new Episode();
        e14.episodeId = 714; e14.episodeTitle = "Baggage"; e14.airTimeHrs = 0.75; e14.views = 450000; e14.isFiller = false;
        Series s14 = new Series();
        s14.seriesName = "Ted Lasso"; s14.genre = "Comedy"; s14.imdbRating = 8.8; s14.totalSeasons = 3; s14.episode = e14;
        s14.getSeriesDetails(); System.out.println("----------------");

        Episode e15 = new Episode();
        e15.episodeId = 715; e15.episodeTitle = "Smoke and Mirrors"; e15.airTimeHrs = 0.82; e15.views = 250000; e15.isFiller = false;
        Series s15 = new Series();
        s15.seriesName = "Peaky Blinders"; s15.genre = "Historical"; s15.imdbRating = 8.8; s15.totalSeasons = 6; s15.episode = e15;
        s15.getSeriesDetails(); System.out.println("----------------");

        Episode e16 = new Episode();
        e16.episodeId = 716; e16.episodeTitle = "The Deep"; e16.airTimeHrs = 0.9; e16.views = 800000; e16.isFiller = false;
        Series s16 = new Series();
        s16.seriesName = "The Boys"; s16.genre = "Heroic"; s16.imdbRating = 8.7; s16.totalSeasons = 4; s16.episode = e16;
        s16.getSeriesDetails(); System.out.println("----------------");

        Episode e17 = new Episode();
        e17.episodeId = 717; e17.episodeTitle = "Connections"; e17.airTimeHrs = 0.5; e17.views = 5000000; e17.isFiller = true;
        Series s17 = new Series();
        s17.seriesName = "Modern Family"; s17.genre = "Sitcom"; s17.imdbRating = 8.5; s17.totalSeasons = 11; s17.episode = e17;
        s17.getSeriesDetails(); System.out.println("----------------");

        Episode e18 = new Episode();
        e18.episodeId = 718; e18.episodeTitle = "Last Hope"; e18.airTimeHrs = 1.2; e18.views = 150000; e18.isFiller = false;
        Series s18 = new Series();
        s18.seriesName = "The Last of Us"; s18.genre = "Post-Apoc"; s18.imdbRating = 8.9; s18.totalSeasons = 1; s18.episode = e18;
        s18.getSeriesDetails(); System.out.println("----------------");

        Episode e19 = new Episode();
        e19.episodeId = 719; e19.episodeTitle = "Dragonstone"; e19.airTimeHrs = 1.1; e19.views = 2100000; e19.isFiller = false;
        Series s19 = new Series();
        s19.seriesName = "House of the Dragon"; s19.genre = "Fantasy"; s19.imdbRating = 8.4; s19.totalSeasons = 2; s19.episode = e19;
        s19.getSeriesDetails(); System.out.println("----------------");

        Episode e20 = new Episode();
        e20.episodeId = 720; e20.episodeTitle = "The Duel"; e20.airTimeHrs = 0.4; e20.views = 4200000; e20.isFiller = false;
        Series s20 = new Series();
        s20.seriesName = "The Office"; s20.genre = "Cringe-Comedy"; s20.imdbRating = 9.0; s20.totalSeasons = 9; s20.episode = e20;
        s20.getSeriesDetails(); System.out.println("----------------");

        Episode e21 = new Episode();
        e21.episodeId = 721; e21.episodeTitle = "Nightmare"; e21.airTimeHrs = 0.9; e21.views = 130000; e21.isFiller = false;
        Series s21 = new Series();
        s21.seriesName = "Dark"; s21.genre = "German-SciFi"; s21.imdbRating = 8.7; s21.totalSeasons = 3; s21.episode = e21;
        s21.getSeriesDetails(); System.out.println("----------------");

        Episode e22 = new Episode();
        e22.episodeId = 722; e22.episodeTitle = "The Wall"; e22.airTimeHrs = 1.0; e22.views = 600000; e22.isFiller = true;
        Series s22 = new Series();
        s22.seriesName = "Narcos"; s22.genre = "Crime-Drama"; s22.imdbRating = 8.8; s22.totalSeasons = 3; s22.episode = e22;
        s22.getSeriesDetails(); System.out.println("----------------");

        Episode e23 = new Episode();
        e23.episodeId = 723; e23.episodeTitle = "Red Button"; e23.airTimeHrs = 0.8; e23.views = 190000; e23.isFiller = false;
        Series s23 = new Series();
        s23.seriesName = "Chernobyl"; s23.genre = "Docudrama"; s23.imdbRating = 9.4; s23.totalSeasons = 1; s23.episode = e23;
        s23.getSeriesDetails(); System.out.println("----------------");

        Episode e24 = new Episode();
        e24.episodeId = 724; e24.episodeTitle = "Shadows"; e24.airTimeHrs = 0.7; e24.views = 280000; e24.isFiller = false;
        Series s24 = new Series();
        s24.seriesName = "Manifest"; s24.genre = "Mystery-SciFi"; s24.imdbRating = 7.1; s24.totalSeasons = 4; s24.episode = e24;
        s24.getSeriesDetails(); System.out.println("----------------");

        Episode e25 = new Episode();
        e25.episodeId = 725; e25.episodeTitle = "Beginnings"; e25.airTimeHrs = 0.6; e25.views = 500000; e25.isFiller = false;
        Series s25 = new Series();
        s25.seriesName = "Vikings"; s25.genre = "Historical-War"; s25.imdbRating = 8.5; s25.totalSeasons = 6; s25.episode = e25;
        s25.getSeriesDetails(); System.out.println("----------------");

        Episode e26 = new Episode();
        e26.episodeId = 726; e26.episodeTitle = "The Hunt"; e26.airTimeHrs = 0.8; e26.views = 350000; e26.isFiller = false;
        Series s26 = new Series();
        s26.seriesName = "Dexter"; s26.genre = "Slasher"; s26.imdbRating = 8.6; s26.totalSeasons = 8; s26.episode = e26;
        s26.getSeriesDetails(); System.out.println("----------------");

        Episode e27 = new Episode();
        e27.episodeId = 727; e27.episodeTitle = "New York"; e27.airTimeHrs = 0.5; e27.views = 10000000; e27.isFiller = true;
        Series s27 = new Series();
        s27.seriesName = "Friends"; s27.genre = "Rom-Com"; s27.imdbRating = 8.9; s27.totalSeasons = 10; s27.episode = e27;
        s27.getSeriesDetails(); System.out.println("----------------");

        Episode e28 = new Episode();
        e28.episodeId = 728; e28.episodeTitle = "The Suit"; e28.airTimeHrs = 0.7; e28.views = 550000; e28.isFiller = false;
        Series s28 = new Series();
        s28.seriesName = "Suits"; s28.genre = "Legal"; s28.imdbRating = 8.4; s28.totalSeasons = 9; s28.episode = e28;
        s28.getSeriesDetails(); System.out.println("----------------");

        Episode e29 = new Episode();
        e29.episodeId = 729; e29.episodeTitle = "Zero Hour"; e29.airTimeHrs = 0.9; e29.views = 400000; e29.isFiller = false;
        Series s29 = new Series();
        s29.seriesName = " Homeland"; s29.genre = "Spy"; s29.imdbRating = 8.3; s29.totalSeasons = 8; s29.episode = e29;
        s29.getSeriesDetails(); System.out.println("----------------");
    }
}