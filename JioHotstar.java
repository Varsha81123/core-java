class JioHotstar {

static String hindiSeries[] = {"Special Ops","Aarya","Criminal Justice","City of Dreams",
"Human","Night Manager","Taaza Khabar","Hostages","Grahan","Rudra","Masoom","Ghar Waapsi",
"The Freelancer","Showtime","Lootere","Kaala","Ranneeti","Saas Bahu","The Empire","1962 War",
"Hundred","Crackdown","Triples Hindi","Moving In","Parampara","Escaype Live","OK Computer",
"Roar of Lion","Commander Karan","Out of Love"};

static String englishSeries[] = {"Game of Thrones","House of Dragon","Modern Family",
"Prison Break","HIMYM","Walking Dead","Lost","Greys Anatomy","Homeland","Chernobyl","Succession",
"Last of Us","True Detective","Westworld","Big Little Lies","The Office","24","This Is Us","Bones",
"The Americans","Silicon Valley","Barry","The Wire","Veep","Friends","Scandal","Sherlock","Glee",
"Sopranos","Euphoria"};

static String tamilSeries[] = {"Live Telecast","November Story","Fall","Label","Mathagam",
"Triples","Office","Chinna Thambi","Raja Rani","Anbudan Kushi","Eeramana Rojave","Pandian Stores",
"Baakiyalakshmi","Mouna Raagam","Vani Rani","Saravanan Meenatchi","Deivamagal","Rettai Roja",
"Sundari","Katrukenna","Nenjathai Killathe","Chithi 2","Kalyanam","Roja Serial","Aranmanai Kili",
"Thamizhum Saraswathi","Kana Kaanum","Bharathi Kannamma","Idhu Solla","Sembaruthi"};

static String teluguSeries[] = {"Save The Tigers","9 Hours","Parampara","Kumari Srimathi",
"Mansion 24","Locked","ATM","Jhansi","Newsense","Bahishkarana","Shaitan","Vadhuvu","Dayaa",
"Anya Tutorial","Gaalivaana","Aha Naa Pellanta","Meet Cute","Family Story","Recce",
"High Priestess","Loser","Sin","In The Name","11th Hour","Pitta Kathalu","Kudi Yedamaithe",
"Unheard","Shaitan Telugu","ATM 2","Mansion 25"};

static String malayalamSeries[] = {"Kerala Crime Files","Masterpeace","Perilloor Premier",
"Nagendran Honeymoon","1000 Babies","Jai Mahendran","Love Under Construction","Identity",
"Anandam","Pappachan","Vaashi","RDX","The Teacher","Night Drive","Dear Friend","Kaaval",
"Pulimada","Rekha","Ariyippu","Iratta","One","Irul","Kurup","Minnal Murali","Drishyam 2",
"Lucifer 2","Bangalore Days 2","Premam 2","Kaapa","Thallumaala"};

static String marathiSeries[] = {"City of Dreams Marathi","Ek Thi Begum Marathi",
"Date with Saie","High Time","Kaale Dhande","Aani Kay Hava","Mrs Mukhyamantri","Tula Pahate Re",
"Lagiram Jhala Ji","Ratris Khel Chale","Jai Malhar","Asmita","Devmanus","Aggabai Sasubai",
"Chala Hawa Yeu Dya","Sa Re Ga Ma Pa","Nach Baliye Marathi","Swarajya","Man Udu Udu","Dil Dosti",
"Julun Yeti","Avantika","Tujhyat Jeev","Honar Sun","Majhya Navryachi","Nisha","Lalit 205",
"Pillu Bachelor","Almost Sufal","Ek Begum 2"};

public static void main(String[] args) {

    getHindiSeries();
    getEnglishSeries();
    getTamilSeries();
    getTeluguSeries();
    getMalayalamSeries();
    getMarathiSeries();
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

static void getMalayalamSeries(){
    System.out.println("\nMalayalam Series:\n");
    for(String s:malayalamSeries)
        System.out.println(s);
}

static void getMarathiSeries(){
    System.out.println("\nMarathi Series:\n");
    for(String s:marathiSeries)
        System.out.println(s);
}

}