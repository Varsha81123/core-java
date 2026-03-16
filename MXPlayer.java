class MXPlayer {
    public static void main(String[] args) {

        String hindi[]={"Aashram","Ek Thi Begum","Bhaukaal","Raktanchal","Matsya Kaand",
		"Roohaniyat","Campus Diaries","Indori Ishq","Queen","Hello Mini","Mastram","Cartel",
		"Dangerous","Fantasy","Nakaab","Broken","Cheesecake","Times Music","Thinkistan","Shukla",
		"Hey Prabhu","Singles","Flames","Pawan Pooja","Code M","Bullets","High","Runaway","Dhahanam","Sanak"};

        String english[]={"Queen South","Mr Robot","Vikings","Originals","Good Wife",
		"Dexter","Under Dome","Strain","Salvation","Taken","Brave","Gifted","Timeless",
		"Crossing","Revenge","Following","Limitless","Containment","Legion","Event",
		"Terra Nova","Almost Human","Heroes","Grimm","Passage","Dark Angel","Shadowhunters",
		"Tick","Black Sails","12 Monkeys"};

        String tamil[]={"Queen Tamil","Vilangu","Auto Shankar","Office","Kana Kaanum",
		"Vamsam","Sathya","Yaaradi Nee","Anbe Vaa","Azhagu","Kolangal","Metti Oli",
		"Chithi","Roja","Valli","Kalyanam","Sembaruthi","Pandavar","Thirumathi",
		"Idhayam","Chinna Papa","Rekka","Anandham","Nila","Maya","Thalattu","Aranmanai",
		"Poove","Rettai Roja","Deivam"};

        String telugu[]={"Suryakantham","Kumkuma","Chakravakam","Mogali","Sravanthi","Radhamma",
		"Ruthu","Abhishekam","Anasuya","Ninne Pelladatha","Kalyana","Swathi","Ammoru","Devatha",
		"Gorintaku","Agni Poolu","Muddha","Manasu","Chandramukhi","Athadu Aame","Sravana",
		"Subhadra","Attarintiki","Padamati","Gruhalakshmi","Trinayani","Prema","Intinti",
		"Telugu Serial 1","Telugu Serial 2"};

        String punjabi[]={"Yaar Jigree","Warning","Zila Sangrur","Shooter","Sufna",
		"Ardaas","Qismat","Carry On Jatta","Punjab 1984","Chal Mera Putt","Angrej","Love Punjab",
		"Rabb Da Radio","Nikka Zaildar","Jatt Boys","Manje Bistre","Muklawa","Super Singh",
		"Daana Paani","Sardar Ji","Laung Laachi","Kala Shah","Jinde Meriye",
		"Paani Ch Madhaani","Surkhi Bindi","Shadaa","Yamla Pagla","Teeja Punjab","Punjab Files","Punjab Queen"};

        String bhojpuri[]={"Nirahua","Sasura Bada","Border","Ganga","Dulha Hindustani",
		"Patna Se Pakistan","Nirahua Rickshaw","Gadar","Mehandi","Lallu Ki Laila","Baaghi",
		"Raja Babu","Hum Hai","Devra Bada","Bhojpuri Queen","Jila Champaran","Crack Fighter",
		"Coolie No 1","Sher E Hindustan","Nagina","Policewala","Dabang Sarkar","Loha","Muqaddar",
		"Challenge","Saiyan Superstar","Ganga Devi","Dushman","Rangdari","Bhojpuri Crime"};

        System.out.println("Hindi Series:\n");
        for(String s:hindi) System.out.println(s);

        System.out.println("\nEnglish Series:\n");
        for(String s:english) System.out.println(s);

        System.out.println("\nTamil Series:\n");
        for(String s:tamil) System.out.println(s);

        System.out.println("\nTelugu Series:\n");
        for(String s:telugu) System.out.println(s);

        System.out.println("\nPunjabi Series:\n");
        for(String s:punjabi) System.out.println(s);

        System.out.println("\nBhojpuri Series:\n");
        for(String s:bhojpuri) System.out.println(s);
    }
}