class Zee5 {

static String hindiSeries[] = {"Abhay","Sunflower","Rangbaaz","Kaafir","State of Siege",
"Qubool Hai 2.0","Broken News","Duranga","Mukhbir","Jeet Ki Zid","Churails","Code M",
"Married Woman","Taj","Mithya","Tripling","Chargesheet","Bicchoo Ka Khel","Never Kiss",
"Karenjit Kaur","Poison","Jamai 2.0","Fittrat","Fixerr","His Storyy","Dev DD","Aafat",
"Cubicles","RejctX","Bang Baang"};

static String englishSeries[] = {"Good Doctor","Mentalist","Seinfeld","Big Bang Theory",
"Young Sheldon","Two Half Men","Person of Interest","Fringe","Lucifer","Supernatural",
"Vampire Diaries","Originals","Gotham","Arrow","Flash","Smallville","Blindspot","Rookie",
"Castle","Elementary","MacGyver","Hawaii Five 0","NCIS","Blacklist","Mad Men","Breaking Bad",
"Better Call Saul","Suits","The 100","Leftovers"};

static String tamilSeries[] = {"Ayali","Auto Shankar","Thiravam","Vilangu","Anantham",
"PUBGOA","Paper Rocket","Fingertip","America Mappillai","Queen Tamil","Godman","Kallachirippu",
"Black Sheep","Nila Nila","Inspector Rishi","Vadhandhi","Suzhal","Label","Triples",
"Hello World","Topless","Mugilan","Time Boss","High Priestess","Meme Boys","Police Diary",
"Thiruvalar","Kaamraj","Tamizh Padam","Queen Series"};

static String teluguSeries[] = {"Recce","Loser","Sin","In Name of God","Kudi Yedamaithe",
"High Priestess","Locked","Mansion 24","Parampara","Newsense","Jhansi","Meet Cute","Family Story",
"Bahishkarana","Dayaa","ATM","Gaalivaana","Anya Tutorial","Pitta Kathalu","Shaitan","Vadhuvu",
"Aha Naa Pellanta","Save Tigers","9 Hours","Telugu Queen","Telugu Mafia","Andhra Crime",
"Hyderabad Files","Telugu Nights","Rayalaseema"};

static String marathiSeries[] = {"Date with Saie","High Time","Kaale Dhande","Aani Kay Hava",
"Ek Begum","Mrs Mukhyamantri","Lagiram Jhala","Ratris Khel","Jai Malhar","Asmita","Devmanus",
"Aggabai","Chala Hawa","Sa Re Ga","Nach Baliye","Swarajya","Man Udu","Dil Dosti","Julun Yeti",
"Avantika","Tujhyat Jeev","Honar Sun","Majhya Navryachi","Nisha","Lalit 205","Pillu","Almost Sufal",
"Begum 2","Marathi Queen","Marathi Crime"};

static String bengaliSeries[] = {"Byomkesh","Feluda","Karagar","Indubala","Tansener Tanpura",
"Montu Pilot","Mohanagar","Srikanto","Hello","Dupur Thakurpo","Paap","Shei Je Holud Pakhi",
"Murder in Hills","Eken Babu","Hoichoi Special","Bengal Files","City Kolkata","Rajkahini",
"Kolkata Crime","Detective","Shobdo Jobdo","Rahasya","Bhooter Bari","Durgeshgorer","Golpo",
"Bangla Nights","Bangla Mafia","Bangla Love","Bangla Thriller","Bangla Queen"};

public static void main(String[] args) {

    getHindiSeries();
    getEnglishSeries();
    getTamilSeries();
    getTeluguSeries();
    getMarathiSeries();
    getBengaliSeries();
}

static void getHindiSeries(){
    System.out.println("Hindi Series:\n");
    for(String s:hindiSeries)
        System.out.println(s);
}

static void getEnglishSeries(){
    System.out.println("\nEnglish Series:\n");
    for(String s:englishSeries)
        System.out.println(s);
}

static void getTamilSeries(){
    System.out.println("\nTamil Series:\n");
    for(String s:tamilSeries)
        System.out.println(s);
}

static void getTeluguSeries(){
    System.out.println("\nTelugu Series:\n");
    for(String s:teluguSeries)
        System.out.println(s);
}

static void getMarathiSeries(){
    System.out.println("\nMarathi Series:\n");
    for(String s:marathiSeries)
        System.out.println(s);
}

static void getBengaliSeries(){
    System.out.println("\nBengali Series:\n");
    for(String s:bengaliSeries)
        System.out.println(s);
}

}