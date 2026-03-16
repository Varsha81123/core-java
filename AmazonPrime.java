class AmazonPrime {

static String hindiSeries[] = {"Mirzapur","Family Man","Paatal Lok","Panchayat",
"Breathe","Farzi","Dahaad","Tandav","Hostel Daze","Comicstaan","Aashram","Crash Course",
"Hush Hush","Jubilee","Suzhal","Vadhandhi","Poacher","Modern Love","Bandish Bandits",
"Inside Edge","Rasbhari","Laakhon Mein Ek","Made in Heaven","Four More Shots","Call Me Bae",
"Campus Beats","Mumbai Diaries","Gen V Hindi","Reacher Hindi","Citadel Hindi"};

static String englishSeries[] = {"The Boys","Reacher","Jack Ryan","Upload","Gen V","Good Omens",
"Hunters","Wheel of Time","Fleabag","Bosch","Citadel","Expanse","Invincible","Clarkson Farm",
"American Gods","Goliath","Homecoming","Outer Range","Carnival Row","Night Sky","Terminal List",
"Paper Girls","Peripheral","Swarm","Truth Seekers","Modern Love US","Upload S2","Reacher S2",
"The Rig","Dead Ringers"};

static String tamilMovies[] = {"Master","Jai Bhim","Soorarai","Kaithi","Asuran","Doctor","Don",
"Sardar","Varisu","Beast","Leo","Jailer","Thunivu","96","Karnan","Enemy","Captain Miller","Valimai",
"Maanaadu","Indian 2","Ratsasan","Sethupathi","Bigil","Annaatthe","Aadai","Aruvi","Viswasam","Kaappaan",
"Vikram","Etharkkum"};

static String teluguMovies[] = {"RRR","Pushpa","Eega","Baahubali","Ala Vaikunthapurramuloo",
"Arjun Reddy","Maharshi","Fidaa","Geetha Govindam","Magadheera","Jersey","Athadu","Srimanthudu",
"Rangasthalam","Chatrapathi","Businessman","Kick","Temper","Pokiri","Dear Comrade","Race Gurram",
"Bharat Ane Nenu","Sye","Akhanda","Bheemla Nayak","GodFather","Waltair Veerayya","Guntur Kaaram",
"Hi Nanna","Salaar"};

static String malayalamMovies[] = {"Drishyam","Minnal Murali","Premam","Bangalore Days","Lucifer",
"Nayattu","Kurup","Forensic","Irul","Kappela","Jana Gana Mana","RDX","Vaashi","Padavettu","Thallumaala",
"Kaapa","Ariyippu","The Teacher","One","Iratta","Night Drive","Rekha","Pulimada","Kaaval","Dear Friend",
"Oru Thekkan","Attention Please","Thundu","Kuttavum","Thottapan"};

static String kannadaMovies[] = {"Kantara","KGF1","777 Charlie","Roberrt","James","Yuvarathnaa",
"Pogaru","Vikrant Rona","Kabzaa","Kotigobba 3","Badava Rascal","Gaalipata 2","Hero","Salaga","Love Mocktail",
"Dia","Tagaru","RangiTaranga","Raajakumara","Power","Chowka","Googly","Mungaru Male","Hebbuli","Sarkari School",
"Bell Bottom","Rider","Ugramm","Lucky Man","Avane Srimannarayana"};

public static void main(String[] args) {

    getHindiSeries();
    getEnglishSeries();
    getTamilMovies();
    getTeluguMovies();
    getMalayalamMovies();
    getKannadaMovies();
}

static void getHindiSeries(){
    System.out.println("Hindi Series:\n");
    for(String s : hindiSeries)
        System.out.println(s);
}

static void getEnglishSeries(){
    System.out.println("\nEnglish Series:\n");
    for(String s : englishSeries)
        System.out.println(s);
}

static void getTamilMovies(){
    System.out.println("\nTamil Movies:\n");
    for(String s : tamilMovies)
        System.out.println(s);
}

static void getTeluguMovies(){
    System.out.println("\nTelugu Movies:\n");
    for(String s : teluguMovies)
        System.out.println(s);
}

static void getMalayalamMovies(){
    System.out.println("\nMalayalam Movies:\n");
    for(String s : malayalamMovies)
        System.out.println(s);
}

static void getKannadaMovies(){
    System.out.println("\nKannada Movies:\n");
    for(String s : kannadaMovies)
        System.out.println(s);
}

}