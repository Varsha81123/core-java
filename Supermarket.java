class Supermarket {

    public static String[] searchBrandByProduct(String productName) {

if(productName=="noodlebrands"){
String brands[]={"Maggi","Yippee","Top Ramen","Knorr",
"Ching's","Nissin","Koka","Samyang",
"Indomie","Patanjali","Sunfeast",
"Wai Wai","Ching's Secret","Blue Dragon",
"Master Chow","Saffola Oodles",
"Keya","Thai Choice","Nongshim",
"Mama","Ottogi","Lucky Me",
"Mr Noodles","Bambino","Urban Platter",
"Lee Kum Kee","Ramen Express",
"Desi Noodles","Cup Noodles",
"Nissin Demae","Yum Yum",
"Kellogg's Noodles","Bowl Ramen",
"Ching Chow","Top Ramen Curry",
"Nissin Cup","Koka Spicy"};
return brands;
}

if(productName=="biscuitbrands"){
    String brands[] = {"Oreo", "McVitie's", "Parle-G", "Britannia", "Marie Gold",
			"Sunfeast", "Good Day", "Bournvita", "Hide & Seek", "Monaco", "KrackJack",
			"50-50", "Jim Jam", "Tiger", "Milk Bikis", "Bisk Farm", "Unibic", "Anmol",
			"Priya", "Dukes", "Lotus Biscoff", "Digestive", "Hobnobs", "Chips Ahoy!",
			"Milano", "Thin Arrowroot", "Maryland Cookies", "Fox's", "Huntley & Palmers",
			"Carr's", "Tunnock's", "Biscoff", "Bahlsen", "Loacker", "Arnotts", "Tim Tam",
			"Arnott's Shapes"};
            return brands;
}

if(productName=="shampoobrands"){
    String brands[] = {"Head & Shoulders", "Pantene", "Dove", "L'Oréal Paris",
			"Sunsilk", "Tresemmé", "Herbal Essences", "Clinic Plus", "Garnier",
			"Mamaearth", "Biotique", "Himalaya", "Clinic Plus", "Clear", "Neutrogena",
			"Olaplex", "Sebamed", "Bare Anatomy", "Wow Skin Science", "Indulekha",
			"Plum", "Scalpe Pro", "Pilgrim", "Matrix", "Love Beauty & Planet",
			"Selsun Blue", "Nizoral", "Khadi Natural", "Forest Essentials", "CavinKare",
			"Meera", "Kérastase", "Schwarzkopf", "Redken", "Aveeno", "Johnson's",
			"Vidal Sassoon"};
            return brands;
}

if(productName=="toothpastebrands"){
String brands[]={"Colgate","Pepsodent","Closeup","Sensodyne","Oral-B",
"Dabur Red","Meswak","Vicco","Himalaya","Aquafresh",
"Cibaca","Promise","Babool","Anchor","Glister",
"Thermoseal","Lever Ayush","Colgate MaxFresh",
"Colgate Active Salt","Colgate Visible White",
"Sensodyne Rapid","Sensodyne Repair","Closeup Fire",
"Closeup Menthol","Oral-B Pro Health","Pepsodent Germicheck",
"Pepsodent Expert","Dant Kanti","Colgate Herbal",
"Meswak Herbal","Colgate Neem","Vicco Vajradanti",
"Babool Neem","Promise Gel","Aquafresh Triple",
"Glister Multi","Colgate Charcoal"};
return brands;
}

if(productName=="soapbrands"){
String brands[]={"Lux","Dove","Lifebuoy","Pears","Santoor","Dettol",
"Mysore Sandal","Cinthol","Medimix","Himalaya",
"Fiama","Godrej No1","Hamam","Liril","Nirma",
"Park Avenue","Wild Stone","Khadi","Forest Essentials",
"Johnson's","Sebamed","Patanjali","Ayush","Savlon",
"Palmolive","Camay","Yardley","Irish Spring",
"Dial","Olay","Neutrogena","Rexona","Zest",
"Imperial Leather","Fa","BoroPlus","Vivel"};
return brands;
}

if(productName=="ricebrands"){
String brands[]={"India Gate","Daawat","Fortune","Kohinoor","Tilda",
"24 Mantra","BB Royal","Sri Lalitha","Lal Qilla",
"Shakti Bhog","Aeroplane","Unity","Natureland",
"Organic Tattva","Patanjali","Royal","Charminar",
"Annapurna","Banno","Aashirvaad","Zebra",
"Udhayam","Maharani","Sona Masoori","Double Horse",
"Crown","Heritage","Pillsbury","Shubham",
"Jagdamba","Krishna","Elephant","Amulya",
"Saffola Rice","Veda","Laxmi","Green Farm"};
return brands;
}

if(productName=="milkbrands"){
String brands[]={"Amul","Nandini","Mother Dairy","Heritage","Arokya",
"Dodla","Nestle","Milky Mist","Thirumala","Akshayakalpa",
"Britannia","Jersey","Vijaya","Sudha","Verka",
"Warana","Gokul","Sanchi","Parag","Hatsun",
"Vita","Namaste India","Kwality","Dairy Best",
"Country Delight","Pride","Anik","Creamline",
"Govardhan","Saras","Milma","Amrutha",
"Good Life","Dynamix","Aavin","Palle2Patnam",
"FreshCo"};
return brands;
}

if(productName=="oilbrands"){
String brands[]={"Fortune","Saffola","Dhara","Sundrop","Gemini",
"Freedom","Gold Winner","Nature Fresh","Emami",
"Patanjali","Gokul","Ruchi Gold","Engine",
"Aadhar","Sunrich","Vimal","Annapurna",
"Oleev","Nutrela","Capri","Tez",
"Healthy & Tasty","Aashirvaad","Borges",
"Figaro","Disano","Sweekar","Markfed",
"King","Crystal","KLF","Double Horse",
"Ginni","Tilsona","Sampoorna",
"Sweekar Gold","Dhara Gold"};
return brands;
}

if(productName=="chocolatebrands"){
String brands[]={"Dairy Milk","KitKat","5 Star","Munch",
"Perk","Milkybar","Bournville","Ferrero Rocher",
"Toblerone","Snickers","Mars","Galaxy",
"Kinder Joy","Hershey's","Lindt",
"Cadbury Silk","Temptations","Bar One",
"Crunch","Reese's","Twix","Milka",
"Nestle Classic","Fuse","Amul Chocolate",
"Lotus","Campco","Choki Choki",
"LuvIt","Schmitten","Tango","Bounty",
"Ritter Sport","Alpenliebe","Pulse",
"Eclairs","Rolo"};
return brands;
}

if(productName=="teabrands"){
String brands[]={"Tata Tea","Red Label","Taj Mahal",
"3 Roses","Wagh Bakri","Society Tea",
"Brooke Bond","Tetley","Lipton","Girnar",
"Organic India","24 Mantra","Typhoo",
"Twinings","Dilmah","Golden Tips",
"Vahdam","Goodricke","Marvel Tea",
"AVT","Chamong","Teabox","Tealive",
"Tea Trunk","Blue Tokai","Rasa",
"Aarogyam","Teacurry","Eco Valley",
"Assamica","Teafloor","Happy Valley",
"Basilur","Teawala","Sugandh",
"Garden Fresh","Tulsi Tea"};
return brands;
}


if(productName=="coffeebrands"){
String brands[]={"Nescafe","Bru","Continental","Sunbean",
"Rage","Blue Tokai","Sleepy Owl",
"Davidoff","Lavazza","Starbucks",
"Country Bean","Araku","Third Wave",
"Flying Squirrel","Black Baza",
"Cothas","Seven Beans","Tata Coffee",
"Leo Coffee","Narasu's","Bayar's",
"Hatti Kaapi","Beanly","Rage Cold Brew",
"Sleepy Owl Cold","Rostaa",
"The Indian Bean","Subko","Bili Hu",
"Hallimane","Cafe Coffee Day",
"Costa","Barista","Slay Coffee",
"Toffee Coffee","TGL","Beanly Cold"};
return brands;
}

if(productName=="chipsbrands"){
String brands[]={"Lays","Kurkure","Bingo","Pringles",
"Uncle Chips","Too Yumm","Haldiram's",
"Balaji","Garden","Yellow Diamond",
"Ruffles","Doritos","Cheetos",
"Takis","Terra","Kettle",
"Popchips","Tyrrells","Walkers",
"Bluebird","Pipers","Herr's",
"Utz","Cape Cod","Munchos",
"Deep River","Boulder","Simply 7",
"Late July","SunChips","Hippeas",
"Beanitos","Snack A Jack","Thins",
"Balaji Wafers","Happilo","Cornitos"};
return brands;
}

if(productName=="icecreambrands"){
String brands[]={"Amul","Kwality Wall's","Mother Dairy",
"Vadilal","Havmor","Arun",
"Cream Bell","Baskin Robbins","Haagen Dazs",
"Naturals","Top N Town","London Dairy",
"Polar Bear","Milky Mist","Apsara",
"Ideal","Dairy Day","Scoops",
"Cold Stone","Gelato Vinto","Blue Bell",
"Ben & Jerry's","Magnum","Cornetto",
"Cassata","Paddle Pop","Feast",
"Joy Ice Cream","Ibaco","NIC",
"Giani's","Frozen Bottle","Hangyo",
"Snowberry","Movenpick","Amul Tricone",
"Havmor Zulubar"};
return brands;
}

if(productName=="detergentbrands"){
String brands[]={"Surf Excel","Ariel","Tide","Rin",
"Wheel","Ghadi","Nirma",
"Henko","Fena","Mr White",
"Sunlight","Ezee","Godrej Ezee",
"Comfort","Vanish","Persil",
"Omo","All","Purex",
"Arm & Hammer","Xtra","Wisk",
"Gain","Bold","Dash",
"Ala","Breeze","Bonux",
"Fab","Dynamo","Patanjali",
"Eco Clean","Tru Earth",
"Nature Clean","Power Wash",
"Clean Mate","Sparkle"};
return brands;
}

if(productName=="facewashbrands"){
String brands[]={"Garnier","Himalaya","Ponds","Clean & Clear",
"Lakme","Neutrogena","Mamaearth",
"Biotique","Wow","Plum",
"Simple","Cetaphil","Minimalist",
"Pilgrim","Forest Essentials",
"The Derma Co","Dot & Key",
"Nivea","Olay","L'Oreal",
"Pears","Dove","Khadi",
"Patanjali","Joy","Everyuth",
"VLCC","Good Vibes","Aroma Magic",
"Sebamed","Re'equil","The Face Shop",
"Innisfree","Kaya","Ayush",
"Medimix","Mamaearth Tea Tree"};
return brands;
}

if(productName=="deodorantbrands"){
String brands[]={"Axe","Fogg","Nivea","Wild Stone",
"Engage","Park Avenue","Denver",
"Adidas","Nike","Yardley",
"Brut","Old Spice","Layer'r",
"Beardo","Bella Vita","Bombay Shaving",
"Skinn","Ramsons","Cinthol",
"Envy","Set Wet","Jovan",
"Playboy","Guess","Calvin Klein",
"Jaguar","Police","Davidoff",
"Armaf","Rexona","Fa",
"Secret","Degree","Sure",
"Speed Stick","Right Guard","Azzaro"};
return brands;
}

if(productName=="perfumebrands"){
String brands[]={"Chanel","Dior","Gucci","Versace",
"Armani","Calvin Klein","Hugo Boss",
"Burberry","Dolce & Gabbana",
"Yves Saint Laurent","Prada",
"Tom Ford","Bvlgari","Hermes",
"Givenchy","Jean Paul Gaultier",
"Paco Rabanne","Mont Blanc",
"Davidoff","Armaf","Ajmal",
"Rasasi","Lattafa","Bella Vita",
"Titan Skinn","Zara","Guess",
"Jaguar","Police","Azzaro",
"Nautica","Jimmy Choo","Victoria Secret",
"Estee Lauder","Clinique","Jo Malone",
"Carolina Herrera"};
return brands;
}

if(productName=="wheatbrands"){
String brands[]={"Tata Sampann","Aashirvaad","24 Mantra",
"Organic Tattva","Fortune","BB Royal",
"Natureland","Patanjali","Sri Sri Tattva",
"Pro Nature","Dhampur Green",
"Simply Fresh","Vedaka","Annapurna",
"Lal Qilla","India Gate","Udhayam",
"Shakti Bhog","Sresta","Eco Valley",
"Just Organik","Graminway",
"Pure & Sure","Desi Basket",
"Organic India","True Elements",
"Farmley","Urban Platter",
"Viva","More Select","FreshCo",
"Daily Needs","Kitchen King",
"Shubham","Green Harvest",
"Healthy Choice","Anmol"};
return brands;
}

if(productName=="attabrands"){
String brands[]={"Aashirvaad","Pillsbury","Fortune",
"Nature Fresh","Annapurna",
"Tata Sampann","24 Mantra",
"Organic Tattva","BB Royal",
"Shakti Bhog","Rajdhani",
"Shubham","Pro Nature",
"Natureland","Sri Sri Tattva",
"Vedaka","Lal Qilla",
"India Gate","Dhampur Green",
"Graminway","Pure & Sure",
"Urban Platter","Farmley",
"Healthy Choice","Desi Basket",
"More Select","Daily Needs",
"Kitchen King","Anmol",
"Udhayam","Green Harvest",
"Eco Valley","Sresta",
"True Elements","Simply Fresh",
"FreshCo","Viva"};
return brands;
}

if(productName=="saltbrands"){
String brands[]={"Tata Salt","Aashirvaad Salt",
"Catch","Annapurna Salt",
"Captain Cook","Patanjali",
"24 Mantra","Organic Tattva",
"Natureland","Vedaka",
"Lal Qilla","India Gate",
"Shubham","More Select",
"Daily Needs","Kitchen King",
"Eco Valley","Healthy Choice",
"Pure & Sure","Graminway",
"Farmley","Desi Basket",
"FreshCo","Viva",
"Shakti Bhog","Sri Sri Tattva",
"Pro Nature","True Elements",
"Urban Platter","BB Royal",
"Dhampur Green","Sresta",
"Anmol","Udhayam",
"Green Harvest","Simply Fresh",
"Rock Salt Premium"};
return brands;
}

if(productName=="sugarbrands"){
String brands[]={"Madhur","Dhampur","Parry's",
"Dalmia","Trust","Uttam",
"Balrampur","Shakti Bhog",
"Annapurna","More Select",
"Daily Needs","Vedaka",
"BB Royal","Organic Tattva",
"24 Mantra","Natureland",
"Sresta","Pure & Sure",
"Farmley","Desi Basket",
"Green Harvest","Eco Valley",
"Healthy Choice","Shubham",
"FreshCo","Viva",
"Pro Nature","True Elements",
"Urban Platter","Kitchen King",
"Anmol","Udhayam",
"Simply Fresh","Sri Sri Tattva",
"Lal Qilla","India Gate",
"Sweet Crystal"};
return brands;
}

if(productName=="softdrinkbrands"){
String brands[]={"Coca Cola","Pepsi","Sprite",
"Fanta","Thumbs Up",
"7 Up","Mirinda",
"Mountain Dew","Limca",
"Maaza","Slice",
"Appy Fizz","Real Fruit Power",
"Tropicana","Paper Boat",
"Bovonto","RC Cola",
"Canada Dry","Dr Pepper",
"Schweppes","Monster",
"Red Bull","Sting",
"Gatorade","Powerade",
"Minute Maid","B Natural",
"Ocean Spray","Bisleri Pop",
"Kinley Soda","Catch Soda",
"Xalta","Frio","Lahori Zeera",
"Hector Beverages","Campa Cola",
"Cola Max"};
return brands;
}

if(productName=="breadbrands"){
String brands[]={"Britannia","Harvest Gold",
"Modern","English Oven",
"Fresho","Daily Bread",
"La Americana","Wibs",
"Perfect Bread","Kitty",
"Spencer's","More Select",
"Daily Needs","BB Royal",
"Farm Fresh","Viva",
"Anmol","Shubham",
"Eco Valley","Healthy Choice",
"Pro Nature","Pure & Sure",
"Urban Platter","Natureland",
"24 Mantra","Organic Tattva",
"Vedaka","Kitchen King",
"Green Harvest","FreshCo",
"Country Delight","Milky Mist",
"Mother Dairy","Amul",
"Nandini","Saras",
"Golden Wheat"};
return brands;
}

if(productName=="biscuitcreambrands"){
String brands[] = {"Jim Jam","Treat","Hide & Seek Fab","Bourbon","Little Debbie",
"Unibic Cream","Oreo","Sunfeast Bounce","Parle Fab","Lotte Cream",
"Good Day Cream","Tim Tam","Perk Cream","Mcvitie's","Britannia Milk Cream",
"Sandwich Bites","Happy Happy","Prince","Choki Choki","Tango",
"Creams of Joy","KrackJack Cream","Bisk Farm Cream","Loacker Cream",
"Fox's Creams","LuvIt","Cream-O","Fab!","Dream Cream","Yo! Treats",
"Creams by Oreo","Chocopie","Digestive Cream","Dukes Cream","Priya Cream",
"Sunfeast Dream","Café Cream"};
return brands;
}

if(productName=="hairoilbrands"){
String brands[] = {"Parachute","Bajaj Almond Drops","Indulekha","Dabur Amla",
"Vatika","Nihar Naturals","Kesh King","Navratna","Himalaya Herbals",
"Khadi Natural","Biotique","Mamaearth","Wow Skin Science",
"Forest Essentials","Emami","Trichup","Ayush","Aroma Magic",
"Baidyanath","Patanjali","Soulflower","Parachute Advansed","Kama Ayurveda",
"Almond Gold","Clinic Plus Hair Oil","Dove Elixir","Pantene Oil Replacement",
"Sesa","Nyle","Hair & Care","Fogg Hair Serum","L'Oreal Hair Oil","TRESemme",
"Head & Shoulders Oil","VCare","Rey Naturals","Anveya"};
return brands;
}

if(productName=="handwashbrands"){
String brands[] = {"Dettol","Lifebuoy","Savlon","Palmolive","Himalaya",
"Pears","Dove","Fiama","Godrej Protekt","Lux",
"Santoor","Cinthol","Medimix","Mamaearth","Wow Skin Science",
"Biotique","Liril","Khadi","Ayush","Nivea",
"Wild Stone","Park Avenue","Liril","Simple","Sebamed",
"Johnson’s","Softsoap","Harpic Handwash","Lysol","Himalaya Pure Hands",
"Nature’s Essence","The Body Shop","Body Cupid","Patanjali",
"Neemli","Forest Essentials","Dettol Re-energize","Dabur Handwash"};
return brands;
}

if(productName=="sanitizerbrands"){
String brands[] = {"Dettol","Lifebuoy","Savlon","Himalaya","Sterillium",
"Purell","Godrej Protekt","Dr Batra’s","Khadi Natural","Dr Rhazes",
"Zuci","Palmolive","Ayush","Dabur","Mamaearth",
"Wow Skin Science","Biotique","Medimix","Corvil","Sri Sri Tattva",
"CleanseWell","VLCC","Bodyguard","Cipla","Sterimax",
"Sanitol","Clenzol","Rubicon","Herbo Clean","Green Cross",
"Arkray","Aegis","Softol","Hexisol","Safehands","Protex","Sanitol Plus"};
return brands;
}

if(productName=="bodylotionbrands"){
String brands[] = {"Vaseline","Nivea","Pond's","Parachute","Dove",
"Biotique","Himalaya","Joy","Mamaearth","Wow Skin Science",
"Boroplus","Jergens","Palmer’s","Aveeno","The Body Shop",
"Plum","Khadi Natural","Forest Essentials","Bath & Body Works",
"Neutrogena","Lakme","VLCC","Lotus Herbals","Olay",
"Garnier","Re'equil","Cetaphil","Minimalist","Sebamed",
"Good Vibes","Simple","Soulflower","Aroma Magic","Love Beauty & Planet",
"Derma Co","SkinKraft","CeraVe"};
return brands;
}

if(productName=="shavingcreambrands"){
String brands[] = {"Gillette","Nivea","Old Spice","Park Avenue","Dettol",
"Axe","Vi-John","Foamie","Bombay Shaving Company","Beardo",
"Godrej","Himalaya","Palmolive","The Man Company","Spruce Shave Club",
"Williams","Barbasol","Colgate Palmolive","Feather","Super-Max",
"Edge","Skintimate","Clubman","Arko","Taylor of Old Bond Street",
"Harry’s","King C. Gillette","LEA","Barber Pro","Truefitt & Hill",
"Rockwell","Captain Fawcett","Lather & Wood","Proraso","Shaving Yeti",
"Body Shop Men","Wild Stone"};
return brands;
}

if(productName=="razorbrands"){
String brands[] = {"Gillette","Wilkinson Sword","Feather","Super-Max","Dorco",
"Bic","Harry's","Schick","KAI Razors","Merkur",
"Parker","Rockwell Razors","Bombay Shaving Company","Beardo","Philips Trimmer",
"Braun","Panasonic","Astra","Personna","Lord",
"Perma-Sharp","Voskhod","Treet","Zorrik","Laser",
"King C. Gillette","The Art of Shaving","Van Der Hagen",
"Captain Fawcett","Truefitt & Hill","Feather Popular","Bolin Webb",
"Barber Pro","Dollar","Ustraa","Syska","Nova",
"HTC Razors","Urban Gabru"};
return brands;
}

if(productName=="babyfoodbrands"){
String brands[] = {"Nestle Cerelac","Gerber","Heinz","Plum Organics","Earth’s Best",
"Happy Baby","Sprout","Beech-Nut","Little Spoon","Ella’s Kitchen",
"Holle","HiPP","Bellamy’s Organic","Tiny Spoons","Gerber Organic",
"Nestum","Farex","Similac","Enfamil","PediaSure",
"Aptamil","Meiji","Cow & Gate","R for Rabbit","Tasty Tales",
"Slurrp Farm","Early Foods","First Solids","Tiny Spoons","Yummy Valley",
"Sprightly","Gerber Yogurt Blends","Cerelac Multigrain","Nestle Ragi",
"Gerber Oatmeal","Stage 2 Meals","Tummy Yums"};
return brands;
}

if(productName=="diaperbrands"){
String brands[] = {"Pampers","Huggies","MamyPoko Pants","Supples","Mamaearth",
"Little Angel","Mee Mee","LuvLap","Teddyy","Bambo Nature",
"Himalaya","Seventh Generation","Honest","Kudos","Earth + Eden",
"Hello Bello","Andy Pandy","Dyper","Rascal + Friends","Snuggles",
"Snuggy","Bumtum","Papimo","ToffyHouse","Babyhug",
"Libero","Bella Baby Happy","Eco Boom","Cloth Diapers Co.","Kindii",
"Charlie Banana","BabyGo","Tiny Tots","Snuggies","Drypers",
"Booster Diaper","Happy Bottoms"};
return brands;
}

if(productName=="ketchupbrands"){
String brands[] = {"Kissan","Maggi","Heinz","Del Monte","Fun Foods",
"Tops","Veeba","American Garden","Keya","Smith & Jones",
"American Harvest","Orchard Lane","Swad","Sil","Ching's Secret",
"Tata Q","Mother’s Recipe","Organic Tattva","BB Royal","Urban Platter",
"Sprig","Sweet Baby Ray’s","Tabasco","Western Family","Natureland",
"Patanjali","24 Mantra","Farmley","Just Organik","Zesteez",
"Barilla","Ragu","Knorr","Madhur","Anmol","Hershey’s Tomato","Tomolina"};
return brands;
}

if(productName=="jambrands"){
String brands[] = {"Kissan","Tops","Mapro","Bhuira","Urban Platter",
"Sil","Mala's","Hershey's","Smucker's","Bonne Maman",
"Mother's Recipe","Veeba","American Garden","Orchard Lane",
"Del Monte","Patanjali","24 Mantra","Organic Tattva",
"BB Royal","Keya","Zevic","Farmley","Nutty Yogi",
"Freshona","Waitrose","Tesco","Hero","St Dalfour",
"Wilkin & Sons","Crofter's","Hartley's","Skippy Fruit Spread",
"Sunfeast","MTR","Annapurna","Saffola Spread","Golden Crown"};
return brands;
}



if(productName=="honeybrands"){
String brands[] = {"Dabur","Patanjali","Himalaya","Lion","Saffola",
"Zandu","24 Mantra","Organic India","BB Royal","Hitkari",
"Nature's Nectar","Apis Himalaya","Indigenous Honey",
"Farm Naturelle","Nutty Yogi","Natureland","Organic Tattva",
"Under The Mango Tree","Baidhyanath","Everest Honey",
"Capilano","Billy Bee","Manuka Health","Comvita",
"Dorothy's Honey","Little Bee","Golden Harvest",
"Wild Forest","Pure & Sure","Urban Platter",
"Nature's Basket","Kashmir Honey","Sundarban Honey",
"Village Honey","Green Leaf","Natural Gold","Bee Organic"};
return brands;
}

if(productName=="teapowderbrands"){
String brands[] = {"Tata Tea","Red Label","Taj Mahal","3 Roses","Wagh Bakri",
"Brooke Bond","Lipton","Tetley","Society Tea","Girnar",
"Organic India","Twinings","Typhoo","Dilmah","Marvel Tea",
"Assam Gold","Tata Gold","Chakra Gold","AVT","Goodricke",
"Golden Tips","Tea Trunk","Vahdam","Eco Valley","24 Mantra",
"Organic Tattva","BB Royal","Vedaka","Red Rose","TGL Co",
"Taj Mahal Gold","Royal Tea","Premium Leaf","Classic Tea",
"Nature Fresh","Green Label","Morning Fresh"};
return brands;
}

if(productName=="coffeepowderbrands"){
String brands[] = {"Nescafe","Bru","Tata Coffee","Continental","Levista",
"Rage Coffee","Sleepy Owl","Country Bean","Blue Tokai",
"Third Wave","Davidoff","Starbucks","Lavazza","CCD",
"Malabar Gold","Leo Coffee","Narasu's","Cothas","Bayar's",
"Seven Beans","Black Baza","Araku Coffee","Hallimane",
"Classic Coffee","Premium Brew","Strong Blend",
"Filter Coffee","Instant Gold","Dark Roast",
"Medium Roast","Light Roast","Morning Brew",
"Pure Coffee","Nature Fresh","Urban Brew",
"Fresh Cup","Golden Aroma"};
return brands;
}

if(productName=="wheatflourbrands"){
String brands[] = {"Aashirvaad","Pillsbury","Annapurna","Fortune",
"Nature Fresh","24 Mantra","Organic Tattva",
"BB Royal","Vedaka","Shakti Bhog",
"Golden Harvest","Farm Fresh","Eco Valley",
"Healthy Choice","Mother's Atta","Classic Wheat",
"Premium Flour","Desi Chakki","Village Fresh",
"Pure Harvest","Saffola Atta","ITC Atta",
"Rajdhani","Double Horse","Nirapara",
"Amul Atta","Urban Basket","Tata Sampann",
"Whole Wheat Gold","Super Fine Atta",
"Chakki Fresh","Green Leaf","Agro King",
"Royal Wheat","Sona Atta","Daily Needs",
"Healthy Grain"};
return brands;
}

if(productName=="dalbrands"){
String brands[] = {"Tata Sampann","24 Mantra","Organic Tattva",
"BB Royal","Vedaka","Fortune","Rajdhani",
"Natureland","Eco Valley","Healthy Choice",
"Mother's Dal","Classic Pulses","Premium Dal",
"Desi Tadka","Village Fresh","Shakti Bhog",
"Double Horse","Nirapara","Farm Fresh",
"Golden Harvest","Green Leaf","Agro King",
"Urban Basket","Royal Pulses","Daily Needs",
"Pure Harvest","Saffola Dal","Annapurna",
"Tata Pulses","Patanjali","Organic India",
"Healthy Grain","Super Fine Dal","Premium Protein",
"Chakki Fresh","Desi Protein","Nutri Dal"};
return brands;
}

if(productName=="oatsbrands"){
String brands[] = {"Quaker","Saffola","Kellogg's","Bagrry's",
"True Elements","Yoga Bar","24 Mantra",
"Organic Tattva","BB Royal","Vedaka",
"Natureland","Eco Valley","Healthy Choice",
"Mother's Oats","Classic Oats","Premium Oats",
"Desi Oats","Village Fresh","Farm Fresh",
"Golden Harvest","Green Leaf","Agro King",
"Urban Basket","Royal Oats","Daily Needs",
"Pure Harvest","Nutri Oats","High Fiber Oats",
"Instant Oats","Rolled Oats","Steel Cut Oats",
"Quick Cook Oats","Protein Oats","Multigrain Oats",
"Honey Oats","Fruit Oats","Healthy Grain"};
return brands;
}

if(productName=="cornflakesbrands"){
String brands[] = {"Kellogg's","Bagrry's","Nestle","True Elements",
"24 Mantra","Organic Tattva","BB Royal",
"Vedaka","Natureland","Eco Valley",
"Healthy Choice","Mother's Cornflakes",
"Classic Flakes","Premium Flakes",
"Desi Flakes","Village Fresh",
"Farm Fresh","Golden Harvest",
"Green Leaf","Agro King",
"Urban Basket","Royal Flakes",
"Daily Needs","Pure Harvest",
"Honey Flakes","Chocolate Flakes",
"Fruit Flakes","Crunchy Flakes",
"Protein Flakes","Multigrain Flakes",
"High Fiber Flakes","Instant Flakes",
"Super Crunch","Healthy Grain",
"Morning Flakes","Breakfast King",
"Cereal Master"};
return brands;
}

if(productName=="butterbrands"){
String brands[] = {"Amul","Nandini","Mother Dairy","Britannia",
"Milky Mist","Heritage","Gowardhan",
"President","Anchor","Aavin",
"Vijaya","Saras","Verka",
"Parag","Arun","Dynamix",
"Nova","Dodla","Creamline",
"Farm Fresh","Golden Harvest",
"Eco Valley","Healthy Choice",
"Village Fresh","Pure Harvest",
"Salted Butter","Unsalted Butter",
"Premium Butter","Classic Butter",
"Desi Butter","Organic Butter",
"Daily Needs","Royal Butter",
"Urban Dairy","Green Leaf",
"Agro Dairy","Super Cream"};
return brands;
}

if(productName=="cheesebrands"){
String brands[] = {"Amul","Britannia","Go Cheese","Milky Mist",
"Mother Dairy","Gowardhan","President",
"Anchor","La Vache Qui Rit","Arla",
"Parag","Dynamix","Nova",
"Heritage","Aavin","Verka",
"Saras","Vijaya","Dodla",
"Farm Fresh","Golden Harvest",
"Eco Valley","Healthy Choice",
"Village Fresh","Pure Harvest",
"Cheddar","Mozzarella",
"Processed Cheese","Cheese Slices",
"Cheese Cubes","Cheese Spread",
"Parmesan","Cream Cheese",
"Swiss Cheese","Blue Cheese",
"Organic Cheese","Royal Cheese"};
return brands;
}

if(productName=="pizzabrands"){
String brands[] = {"Dominos","Pizza Hut","La Pinoz","Chicago Pizza",
"Oven Story","Mojo Pizza","US Pizza",
"Papa Johns","Smokin Joes","Lazeez Pizza",
"Pizza Corner","Cheese Burst","Italiano",
"Farmhouse Pizza","Veggie Delight",
"Spicy Treat","Urban Pizza",
"Royal Slice","Hot Oven",
"Pizza World","Crusty Bite",
"Cheezy Wheel","Pizza Hub",
"Slice King","Pizza Express",
"Classic Crust","Italian Crust",
"Fresh Oven","Pizza Palace",
"Daily Pizza","Golden Slice",
"Super Pizza","Mega Crust",
"Premium Pizza","Cheese Heaven",
"Tasty Slice","Foodies Pizza"};
return brands;
}

if(productName=="burgerbrands"){
String brands[] = {"McDonalds","Burger King","KFC Zinger",
"Wendys","Smash Burger","Burger Farm",
"Biggies Burger","Louis Burger",
"Burger Singh","Jumboking",
"Grill House","Cheese Burger",
"Spicy Burger","Veg Supreme",
"Chicken Delight","Burger Hub",
"Urban Burger","Classic Burger",
"Royal Burger","Burger Point",
"Burger Express","Street Burger",
"Farm Burger","Mega Burger",
"Daily Burger","Premium Burger",
"Hot Patty","Crispy Bite",
"Snack King","Burger Palace",
"Food Court Burger","Quick Bite",
"Tasty Patty","Super Burger",
"Deluxe Burger","Fresh Grill",
"Grill King"};
return brands;
}

if(productName=="cakebrands"){
String brands[] = {"Monginis","CakeZone","Just Bake",
"Sweet Truth","Winni","Ferns N Petals",
"WarmOven","Theobroma","IBACO Cakes",
"Sweet Chariot","Cake Palace",
"Chocolate Truffle","Black Forest",
"White Forest","Red Velvet",
"Pineapple Delight","Fruit Cake",
"Butterscotch","Vanilla Dream",
"Royal Cake","Premium Bake",
"Urban Cakes","Classic Bakery",
"Daily Bake","Golden Oven",
"Sweet Treat","Cake World",
"Sugar Bliss","Creamy Delight",
"Party Cake","Mega Bake",
"Fresh Cream","Cake Studio",
"Dream Cake","Heavenly Bake",
"Tasty Layers","Deluxe Cake"};
return brands;
}

if(productName=="juicebrands"){
String brands[] = {"Tropicana","Real","Minute Maid",
"B Natural","Paper Boat","Safal",
"24 Mantra","Patanjali Juice",
"Urban Platter","Mapro",
"Mango Delight","Orange Fresh",
"Apple Treat","Mixed Fruit",
"Guava Punch","Pomegranate Bliss",
"Litchi Love","Pineapple Joy",
"Fresh Sip","Daily Juice",
"Premium Juice","Golden Drop",
"Healthy Sip","Fruit Valley",
"Natural Boost","Cool Sip",
"Royal Juice","Energy Drink",
"Fruit Splash","Mega Sip",
"Classic Juice","Urban Sip",
"Green Fresh","Pure Sip",
"Organic Juice","Farm Fresh Juice",
"Tasty Drink"};
return brands;
}

if(productName=="waterbrands"){
String brands[] = {"Bisleri","Kinley","Aquafina",
"Bailley","Himalayan","Rail Neer",
"Kingfisher Water","Catch Water",
"Aquasure","Tata Copper Plus",
"Fresh Drop","Pure Aqua",
"Healthy Water","Crystal Clear",
"Mountain Spring","River Fresh",
"Urban Water","Classic Aqua",
"Daily Water","Premium Aqua",
"Golden Drop Water","Clear Sip",
"Blue Wave","Super Fresh",
"Hydro Pure","Aqua Life",
"Royal Water","Green Aqua",
"Nature Spring","Cool Aqua",
"Fresh Valley","Pure Life",
"Mega Water","Urban Spring",
"Sparkle Water","Safe Sip",
"Healthy Drop"};
return brands;
}

if(productName=="penbrands"){
String brands[] = {"Reynolds","Cello","Parker",
"Flair","Pilot","Linc",
"Add Gel","Classmate","Montex",
"Luxor","Sharp Pen","Smooth Write",
"Fast Write","Gel King",
"Royal Pen","Daily Use",
"Premium Pen","Blue Ink",
"Black Ink","Red Ink",
"Fine Tip","Bold Tip",
"Urban Pen","Classic Pen",
"Super Grip","Easy Flow",
"Writer Pro","Student Pen",
"Office Pen","Signature Pen",
"Golden Pen","Silver Pen",
"Mega Write","Smart Pen",
"Quick Ink","Smooth Flow",
"Ultra Pen"};
return brands;
}

if(productName=="notebookbrands"){
String brands[] = {"Classmate","Navneet","Camlin",
"Mead","Paperkraft","Luxor",
"Scholar","Sundaram","ITC Notebook",
"Campus Book","Hard Cover",
"Soft Cover","Spiral Book",
"Long Book","Short Book",
"Graph Book","Drawing Book",
"Project Book","College Book",
"Office Book","Premium Note",
"Daily Note","Urban Book",
"Classic Note","Golden Book",
"Smart Book","Mega Note",
"Super Notebook","Fresh Pages",
"Royal Book","Eco Notebook",
"Green Pages","Student Choice",
"Writer Book","Note Master",
"Page King","Book Hub"};
return brands;
}

if(productName=="batterybrands"){
String brands[] = {"Duracell","Eveready","Panasonic",
"Nippo","Amaron","Exide",
"Power Cell","Ultra Power",
"Long Life","Super Charge",
"Energy Plus","Mega Power",
"Daily Power","Premium Cell",
"Gold Battery","Silver Cell",
"Urban Power","Classic Cell",
"Power King","Charge Pro",
"Safe Power","Eco Cell",
"Green Battery","Max Power",
"Quick Charge","Heavy Duty",
"Strong Cell","Royal Power",
"Battery Hub","Smart Cell",
"Power Boost","Energy King",
"Volt Plus","Charge Master",
"Battery World","Super Volt",
"Ultra Cell"};
return brands;
}

if(productName=="bulbbrands"){
String brands[] = {"Philips","Havells","Syska",
"Wipro","Bajaj","Crompton",
"Surya","Eveready LED",
"Gold Light","Bright Star",
"Super Glow","Ultra Light",
"Daily Glow","Premium LED",
"Smart Bulb","Energy Saver",
"White Glow","Warm Light",
"Cool Light","Urban LED",
"Classic Light","Mega Glow",
"Royal Bulb","Eco LED",
"Green Light","Power Light",
"Bright LED","Shine Pro",
"Light King","Glow Master",
"Safe Light","LED Hub",
"Fresh Glow","Super Shine",
"Golden Light","Crystal LED",
"Ultra Shine"};
return brands;
}

if(productName=="chargerbrands"){
String brands[] = {"Samsung","Mi","Realme",
"Boat","Anker","Syska",
"Portronics","Ambrane","OnePlus",
"Oppo","Fast Charge",
"Super Charge","Quick Adapter",
"Turbo Charger","Power Brick",
"USB Pro","Type C Charger",
"Smart Charger","Premium Adapter",
"Daily Charger","Urban Charge",
"Classic Charger","Mega Charge",
"Royal Adapter","Safe Charger",
"Power Hub","Energy Adapter",
"Charge Plus","Volt Charger",
"Charge King","Ultra Adapter",
"Fast Hub","Power Boost",
"Charge Master","Adapter Pro",
"Super Volt","Quick Hub"};
return brands;
}

if(productName=="curdbrands"){
String brands[] = {"Amul Curd","Nandini Curd","Mother Dairy Curd","Heritage Curd",
"Milky Mist Curd","Dodla Curd","Creamline Curd",
"Vijaya Curd","Saras Curd","Verka Curd",
"Arun Curd","Gowardhan Curd","Nova Curd",
"Daily Fresh Curd","Farm Fresh Curd","Premium Curd",
"Classic Curd","Healthy Curd","Village Curd",
"Organic Curd","Pure Curd","Fresh Bowl",
"Urban Dairy Curd","Golden Dairy","Super Fresh",
"Green Farm","Royal Dairy","Desi Curd",
"Natural Curd","Tasty Curd","Mega Dairy",
"Creamy Bowl","Happy Dairy","Fresh Delight",
"Healthy Bowl","Smart Dairy","Pure Bowl"};
return brands;
}

if(productName=="paneerbrands"){
String brands[] = {"Amul Paneer","Nandini Paneer","Mother Dairy Paneer","Milky Mist Paneer",
"Heritage Paneer","Gowardhan Paneer","Dodla Paneer",
"Creamline Paneer","Nova Paneer","Vijaya Paneer",
"Saras Paneer","Verka Paneer","Arun Paneer",
"Fresh Paneer","Premium Paneer","Classic Paneer",
"Organic Paneer","Pure Paneer","Village Paneer",
"Desi Paneer","Urban Paneer","Golden Paneer",
"Healthy Paneer","Farm Paneer","Royal Paneer",
"Green Paneer","Smart Paneer","Daily Paneer",
"Mega Paneer","Super Paneer","Soft Paneer",
"Creamy Paneer","Natural Paneer","Fresh Delight",
"Paneer King","Paneer Hub","Tasty Paneer"};
return brands;
}

if(productName=="yogurtbrands"){
String brands[] = {"Epigamia","Nestle Yogurt","Amul Yogurt","Mother Dairy Yogurt",
"Milky Mist Yogurt","Heritage Yogurt","Britannia Yogurt",
"Danone Yogurt","Gowardhan Yogurt","Saras Yogurt",
"Verka Yogurt","Vijaya Yogurt","Nova Yogurt",
"Fresh Yogurt","Premium Yogurt","Greek Yogurt",
"Strawberry Yogurt","Mango Yogurt","Blueberry Yogurt",
"Vanilla Yogurt","Classic Yogurt","Organic Yogurt",
"Pure Yogurt","Healthy Yogurt","Urban Yogurt",
"Farm Yogurt","Royal Yogurt","Green Yogurt",
"Natural Yogurt","Daily Yogurt","Mega Yogurt",
"Super Yogurt","Creamy Yogurt","Tasty Yogurt",
"Smart Yogurt","Fresh Bowl","Yogurt Delight"};
return brands;
}

if(productName=="spicebrands"){
String brands[] = {"MDH","Everest","Catch",
"Aachi","Suhana","MTR",
"Badshah","Ramdev","Patanjali",
"Tata Sampann","Eastern","Goldiee",
"Fresh Spices","Premium Masala","Classic Masala",
"Kitchen King","Garam Masala","Red Chilli",
"Turmeric","Coriander","Cumin",
"Pepper","Cardamom","Clove",
"Urban Spice","Royal Spice","Green Spice",
"Daily Spice","Mega Masala","Super Spice",
"Pure Masala","Organic Spice","Healthy Masala",
"Smart Spice","Golden Masala","Spice Hub",
"Flavor King"};
return brands;
}

if(productName=="picklesbrands"){
String brands[] = {"Priya Pickles","Mother's Recipe","Aachi Pickle","Patanjali Pickle",
"Ramdev Pickle","Eastern Pickle","MTR Pickle",
"Nilons","Goldiee Pickle","Suhana Pickle",
"Fresh Pickle","Premium Pickle","Classic Pickle",
"Mango Pickle","Lemon Pickle","Mixed Pickle",
"Garlic Pickle","Chilli Pickle","Gongura Pickle",
"Urban Pickle","Royal Pickle","Village Pickle",
"Desi Pickle","Organic Pickle","Pure Pickle",
"Healthy Pickle","Daily Pickle","Mega Pickle",
"Super Pickle","Green Pickle","Smart Pickle",
"Spicy Treat","Tasty Pickle","Farm Pickle",
"Golden Pickle","Pickle Hub","Pickle King"};
return brands;
}

if(productName=="papadbrands"){
String brands[] = {"Lijjat","MTR Papad","Aachi Papad","Patanjali Papad",
"Ramdev Papad","Eastern Papad","Suhana Papad",
"Fresh Papad","Premium Papad","Classic Papad",
"Masala Papad","Punjabi Papad","Urad Papad",
"Moong Papad","Rice Papad","Garlic Papad",
"Chilli Papad","Urban Papad","Royal Papad",
"Village Papad","Desi Papad","Organic Papad",
"Pure Papad","Healthy Papad","Daily Papad",
"Mega Papad","Super Papad","Green Papad",
"Smart Papad","Golden Papad","Papad Hub",
"Papad King","Tasty Papad","Farm Papad",
"Crispy Bite","Snack Papad","Crunch Papad"};
return brands;
}

if(productName=="saucebrands"){
String brands[] = {"Kissan","Maggi Sauce","Heinz","Del Monte",
"Veeba","Cremica","Patanjali Sauce",
"Chings Sauce","Schezwan Sauce","Tomato Sauce",
"Chilli Sauce","Soy Sauce","Green Chilli",
"Red Chilli","Garlic Sauce","BBQ Sauce",
"Pizza Sauce","Pasta Sauce","Urban Sauce",
"Royal Sauce","Premium Sauce","Classic Sauce",
"Daily Sauce","Mega Sauce","Super Sauce",
"Pure Sauce","Organic Sauce","Healthy Sauce",
"Smart Sauce","Golden Sauce","Sauce Hub",
"Sauce King","Tasty Sauce","Flavor Sauce",
"Farm Sauce","Kitchen Sauce","Spicy Sauce"};
return brands;
}

if(productName=="dryfruitbrands"){
String brands[] = {"Happilo","Nutraj","24 Mantra",
"Urban Platter","Tulsi Dryfruits","Rostaa",
"Farmley","Solimo","Vedaka",
"Premium Almonds","Cashew Delight","Raisin King",
"Pistachio Treat","Walnut World","Dryfruit Hub",
"Royal Nuts","Green Nuts","Healthy Nuts",
"Organic Nuts","Pure Nuts","Daily Nuts",
"Mega Nuts","Super Nuts","Nutri King",
"Golden Nuts","Smart Nuts","Farm Nuts",
"Classic Nuts","Urban Nuts","Fresh Nuts",
"Nut Delight","Tasty Nuts","Energy Nuts",
"Protein Nuts","Desi Nuts","Dryfruit King",
"Nut Palace"};
return brands;
}

if(productName=="cerealbrands"){
String brands[] = {"Kelloggs","Bagrrys","Quaker",
"Saffola","Nestle Cereal","Yoga Bar",
"Muesli Delight","Cornflakes Gold","Choco Flakes",
"Fruit Muesli","Honey Crunch","Oats Delight",
"Healthy Start","Daily Cereal","Premium Cereal",
"Classic Cereal","Urban Cereal","Royal Cereal",
"Green Cereal","Smart Cereal","Golden Crunch",
"Mega Cereal","Super Crunch","Energy Flakes",
"Protein Cereal","Organic Cereal","Pure Flakes",
"Tasty Crunch","Farm Cereal","Nutri Flakes",
"Fresh Crunch","Breakfast King","Morning Delight",
"Cereal Hub","Happy Start","Quick Breakfast",
"Smart Start"};
return brands;
}

if(productName=="mayonnaisebrands"){
String brands[] = {"Veeba Mayo","Del Monte Mayo","Funfoods Mayo","Heinz Mayo",
"Cremica Mayo","Kissan Mayo","Urban Mayo",
"Garlic Mayo","Mint Mayo","Chilli Mayo",
"Eggless Mayo","Classic Mayo","Premium Mayo",
"Royal Mayo","Green Mayo","Healthy Mayo",
"Organic Mayo","Pure Mayo","Daily Mayo",
"Mega Mayo","Super Mayo","Golden Mayo",
"Smart Mayo","Tasty Mayo","Sandwich Mayo",
"Burger Mayo","Pizza Mayo","Spicy Mayo",
"Farm Mayo","Kitchen Mayo","Flavor Mayo",
"Fresh Mayo","Urban Kitchen","Chef Mayo",
"Mayo Hub","Mayo King","Creamy Mayo"};
return brands;
}

if(productName=="biscuitbrands2"){
String brands[] = {"Oreo","Good Day","Marie Gold","Hide & Seek",
"Bourbon","Treat Croissant","50-50",
"Nice Time","Milk Bikis","Dark Fantasy",
"Little Hearts","Jim Jam","Krackjack",
"Milk Shortcake","Tiger","Top",
"Happy Happy","Nutri Choice","Cream Treat",
"Choco Chips","Butter Bite","Sugar Free",
"Digestive","Honey Crunch","Fruit Biscuit",
"Vanilla Cream","Strawberry Cream","Chocolate Cream",
"Premium Biscuit","Classic Biscuit","Daily Biscuit",
"Urban Biscuit","Royal Biscuit","Mega Biscuit",
"Super Biscuit","Golden Biscuit","Smart Biscuit"};
return brands;
}

if(productName=="namkeenbrands"){
String brands[] = {"Haldirams","Bikaji","Balaji Wafers","Bingo",
"Kurkure","Lays","Too Yumm",
"Yellow Diamond","Pringles","Uncle Chips",
"Moong Dal","Aloo Bhujia","Mixture",
"Chana Dal","Sev","Khatta Meetha",
"Masala Peanuts","Salted Peanuts","Corn Rings",
"Nachos","Tortilla Chips","Banana Chips",
"Murukku","Ribbon Pakoda","Samosa",
"Kachori","Premium Namkeen","Classic Namkeen",
"Daily Namkeen","Urban Namkeen","Royal Namkeen",
"Mega Namkeen","Super Namkeen","Golden Namkeen",
"Smart Namkeen","Snack King","Crunchy Bite"};
return brands;
}

if(productName=="icecubebrands"){
String brands[] = {"Arctic Ice","Fresh Ice","Crystal Ice","Snow Drop",
"Cool Cubes","Pure Ice","Himalayan Ice",
"Frosty Ice","Ice King","Ice World",
"Chill Cubes","Urban Ice","Royal Ice",
"Premium Ice","Classic Ice","Daily Ice",
"Mega Ice","Super Ice","Golden Ice",
"Smart Ice","Green Ice","Clear Ice",
"Ice Hub","Ice Palace","Frozen Drop",
"Snow King","Ice Delight","Frost King",
"Cool King","Chill Master","Ice Star",
"Ice Plus","Ice Pro","Fresh Chill",
"Snow Fresh","Crystal Clear","Ice Cube Co"};
return brands;
}

if(productName=="toothbrushbrands"){
String brands[] = {"Colgate","Oral B","Pepsodent","Sensodyne",
"Closeup Brush","Dabur Brush","Vicco Brush",
"Soft Brush","Medium Brush","Hard Brush",
"Charcoal Brush","Kids Brush","Adult Brush",
"Premium Brush","Classic Brush","Daily Brush",
"Urban Brush","Royal Brush","Mega Brush",
"Super Brush","Golden Brush","Smart Brush",
"Eco Brush","Green Brush","Healthy Brush",
"Pro Clean","Fresh Clean","Deep Clean",
"Gum Care","White Clean","Flexi Brush",
"Ultra Brush","Brush King","Brush Hub",
"Clean Master","Smile Brush","Bright Brush"};
return brands;
}

if(productName=="mouthwashbrands"){
String brands[] = {"Listerine","Colgate Mouthwash","Oral B Rinse","Pepsodent Rinse",
"Closeup Rinse","Dabur Rinse","Vicco Rinse",
"Mint Fresh","Cool Mint","Fresh Mint",
"Strong Mint","Herbal Rinse","Charcoal Rinse",
"Premium Rinse","Classic Rinse","Daily Rinse",
"Urban Rinse","Royal Rinse","Mega Rinse",
"Super Rinse","Golden Rinse","Smart Rinse",
"Healthy Rinse","Green Rinse","Fresh Care",
"Gum Care Rinse","White Care","Deep Clean Rinse",
"Pro Fresh","Ultra Fresh","Mouth Clean",
"Fresh Breath","Rinse King","Rinse Hub",
"Cool Care","Mint Care","Smile Rinse"};
return brands;
}

if(productName=="tissuebrands"){
String brands[] = {"Origami","Bella","Premier","Softy",
"Selpak","Paseo","Flora",
"Fresh Tissue","Premium Tissue","Classic Tissue",
"Daily Tissue","Urban Tissue","Royal Tissue",
"Mega Tissue","Super Tissue","Golden Tissue",
"Smart Tissue","Soft Touch","Pure Tissue",
"Eco Tissue","Green Tissue","White Tissue",
"Soft Care","Gentle Touch","Tissue Hub",
"Tissue King","Clean Wipe","Soft Wipe",
"Ultra Wipe","Fresh Wipe","Hygiene Tissue",
"Comfort Tissue","Dry Tissue","Wet Tissue",
"Paper Soft","Silk Tissue","Cloud Tissue"};
return brands;
}

if(productName=="garbagebagbrands"){
String brands[] = {"Clean Mate","Garbo","Fresh Bags","Eco Bags",
"Green Bags","Urban Bags","Royal Bags",
"Premium Bags","Classic Bags","Daily Bags",
"Mega Bags","Super Bags","Golden Bags",
"Smart Bags","Strong Bags","Heavy Duty",
"Black Bags","Blue Bags","Large Bags",
"Medium Bags","Small Bags","Kitchen Bags",
"Dustbin Bags","Waste Bags","Trash Bags",
"Eco Friendly","Bio Bags","Pure Bags",
"Safe Bags","Tough Bags","Flexi Bags",
"Bag King","Bag Hub","Clean Bags",
"Hygiene Bags","Fresh Bin","Super Bin"};
return brands;
}

if(productName=="floorcleanerbrands"){
String brands[] = {"Lizol","Domex","Harpic Floor","Colin Floor",
"Dettol Floor","Savlon Floor","Vim Floor",
"Fresh Floor","Premium Cleaner","Classic Cleaner",
"Daily Cleaner","Urban Cleaner","Royal Cleaner",
"Mega Cleaner","Super Cleaner","Golden Cleaner",
"Smart Cleaner","Lemon Fresh","Lavender Fresh",
"Pine Fresh","Herbal Fresh","Strong Clean",
"Deep Clean","Power Clean","Ultra Clean",
"Green Clean","Eco Clean","Safe Clean",
"Shine Floor","Floor King","Floor Hub",
"Sparkle Clean","Pure Clean","Hygiene Clean",
"Clean Master","Fresh Shine","Bright Floor"};
return brands;
}

if(productName=="glasscleanerbrands"){
String brands[] = {"Colin","Lizol Glass","Domex Glass","Vim Glass",
"Dettol Glass","Savlon Glass","Sparkle Glass",
"Fresh Glass","Premium Glass","Classic Glass",
"Daily Glass","Urban Glass","Royal Glass",
"Mega Glass","Super Glass","Golden Glass",
"Smart Glass","Shine Glass","Clear Glass",
"Crystal Glass","Ultra Glass","Power Glass",
"Deep Glass","Green Glass","Eco Glass",
"Safe Glass","Glass King","Glass Hub",
"Bright Glass","Clean Glass","Spark Glass",
"Pure Glass","Hygiene Glass","Pro Glass",
"Fresh Shine","Crystal Clean","Glass Master"};
return brands;
}

if(productName=="roomfreshenerbrands"){
String brands[] = {"Odonil","Airwick","Godrej Aer","Ambi Pur",
"Fresh Home","Premium Fresh","Classic Fresh",
"Daily Freshener","Urban Freshener","Royal Freshener",
"Mega Freshener","Super Freshener","Golden Freshener",
"Smart Freshener","Lavender Mist","Rose Mist",
"Jasmine Mist","Ocean Mist","Citrus Fresh",
"Lemon Fresh","Pine Fresh","Herbal Fresh",
"Cool Breeze","Mountain Fresh","Green Fresh",
"Eco Fresh","Safe Fresh","Room King",
"Fresh Hub","Air Fresh","Fresh Spray",
"Gel Fresh","Auto Fresh","Fresh Plus",
"Pure Fresh","Aroma Fresh","Fresh Master"};
return brands;
}

if(productName=="washingpowderbrands"){
String brands[] = {"Surf Excel","Ariel","Tide","Rin",
"Ghadi","Nirma","Wheel",
"Henko","Fena","Mr White",
"Premium Wash","Classic Wash","Daily Wash",
"Ultra Wash","Power Wash","Deep Clean",
"Fresh Wash","Lemon Wash","Floral Wash",
"Smart Wash","Super Wash","Mega Wash",
"Royal Wash","Golden Wash","Eco Wash",
"Green Wash","Quick Wash","Strong Wash",
"Bright Wash","White Care","Fabric Care",
"Clean Master","Wash King","Wash Hub",
"Pure Wash","Active Wash","Total Clean"};
return brands;
}

if(productName=="fabricsoftenerbrands"){
String brands[] = {"Comfort","Ezee","Ujala Soft","Surf Soft",
"Downy","Bounce","Fresh Soft",
"Premium Soft","Classic Soft","Daily Soft",
"Ultra Soft","Royal Soft","Golden Soft",
"Smart Soft","Mega Soft","Super Soft",
"Floral Soft","Lavender Soft","Rose Soft",
"Ocean Soft","Lemon Soft","Fabric Fresh",
"Eco Soft","Green Soft","Gentle Soft",
"Soft Care","Cloth Care","Pure Soft",
"Silky Soft","Smooth Touch","Soft King",
"Soft Hub","Fresh Touch","Soft Plus",
"Ultra Care","Fabric King","Total Soft"};
return brands;
}

if(productName=="dishwashbrands"){
String brands[] = {"Vim","Pril","Exo","Giffy",
"Clean Mate Dish","Power Dish","Fresh Dish",
"Lemon Dish","Premium Dish","Classic Dish",
"Daily Dish","Ultra Dish","Royal Dish",
"Golden Dish","Smart Dish","Mega Dish",
"Super Dish","Strong Dish","Deep Dish",
"Quick Dish","Eco Dish","Green Dish",
"Pure Dish","Sparkle Dish","Shine Dish",
"Dish King","Dish Hub","Clean Plate",
"Safe Dish","Hygiene Dish","Active Dish",
"Foam Dish","Bright Dish","Total Dish",
"Dish Care","Pro Dish","Fresh Clean"};
return brands;
}

if(productName=="handcreambrands"){
String brands[] = {"Vaseline","Nivea","Ponds","Lakme",
"Himalaya","Lotus","Dove",
"Premium Cream","Classic Cream","Daily Cream",
"Ultra Cream","Royal Cream","Golden Cream",
"Smart Cream","Mega Cream","Super Cream",
"Aloe Cream","Herbal Cream","Vitamin Cream",
"Moist Cream","Soft Cream","Smooth Cream",
"Eco Cream","Green Cream","Pure Cream",
"Hand Care","Skin Care","Glow Cream",
"Fresh Cream","Care Plus","Cream King",
"Cream Hub","Beauty Cream","Soft Touch",
"Total Care","Healthy Glow","Cream Pro"};
return brands;
}

if(productName=="lipbalmbrands"){
String brands[] = {"Maybelline","Nivea Lip","Vaseline Lip","Himalaya Lip",
"Lakme Lip","Lotus Lip","Biotique Lip",
"Premium Balm","Classic Balm","Daily Balm",
"Ultra Balm","Royal Balm","Golden Balm",
"Smart Balm","Mega Balm","Super Balm",
"Strawberry Balm","Cherry Balm","Mint Balm",
"Aloe Balm","Herbal Balm","Vitamin Balm",
"Soft Balm","Smooth Balm","Pure Balm",
"Lip Care","Glow Balm","Fresh Balm",
"Eco Balm","Green Balm","Natural Balm",
"Beauty Balm","Balm King","Balm Hub",
"Moist Balm","Healthy Lips","Lip Pro"};
return brands;
}

if(productName=="facecreambrands"){
String brands[] = {"Ponds","Nivea","Lakme","Garnier",
"Lotus","Himalaya","Olay",
"Loreal","Fair & Lovely","Biotique",
"Premium Cream","Classic Cream","Daily Cream",
"Ultra Cream","Royal Cream","Golden Cream",
"Smart Cream","Mega Cream","Super Cream",
"Aloe Cream","Herbal Cream","Vitamin Cream",
"Glow Cream","Bright Cream","Soft Cream",
"Smooth Cream","Pure Cream","Eco Cream",
"Green Cream","Skin Care","Beauty Cream",
"Fresh Glow","Healthy Skin","Cream King",
"Cream Hub","Care Plus","Total Glow"};
return brands;
}

if(productName=="hairgelbrands"){
String brands[] = {"Set Wet","Gatsby","Bryan & Candy","Urban Gabru",
"Beardo","Livon Gel","Streax Gel",
"Premium Gel","Classic Gel","Daily Gel",
"Ultra Gel","Royal Gel","Golden Gel",
"Smart Gel","Mega Gel","Super Gel",
"Strong Hold","Soft Hold","Wet Look",
"Matte Look","Eco Gel","Green Gel",
"Pure Gel","Hair Care","Style Gel",
"Fresh Gel","Active Gel","Gel King",
"Gel Hub","Cool Gel","Power Gel",
"Long Hold","Shine Gel","Smooth Gel",
"Hair Pro","Style King","Total Style"};
return brands;
}

if(productName=="shavinggelbrands"){
String brands[] = {"Gillette","Old Spice","Park Avenue","Bombay Shaving",
"Vi John","Nivea Men","Beardo",
"Premium Gel","Classic Gel","Daily Gel",
"Ultra Gel","Royal Gel","Golden Gel",
"Smart Gel","Mega Gel","Super Gel",
"Cooling Gel","Fresh Gel","Strong Gel",
"Smooth Gel","Eco Gel","Green Gel",
"Pure Gel","Shave Care","Soft Shave",
"Deep Shave","Pro Shave","Gel King",
"Gel Hub","Active Gel","Power Gel",
"Men Care","Total Shave","Shave Plus",
"Fresh Care","Ultra Shave","Smooth Care"};
return brands;
}

if(productName=="razorbladebrands"){
String brands[] = {"Gillette Blade","Supermax","Laser","Topaz",
"Vi John Blade","Premium Blade","Classic Blade",
"Daily Blade","Ultra Blade","Royal Blade",
"Golden Blade","Smart Blade","Mega Blade",
"Super Blade","Sharp Blade","Strong Blade",
"Smooth Blade","Eco Blade","Green Blade",
"Pure Blade","Pro Blade","Blade King",
"Blade Hub","Active Blade","Power Blade",
"Safe Blade","Men Blade","Fresh Blade",
"Quick Blade","Double Edge","Triple Edge",
"Steel Blade","Silver Blade","Gold Blade",
"Ultra Edge","Sharp Edge","Clean Edge"};
return brands;
}

if(productName=="umbrellaBrands"){
String brands[] = {"Popy","Sun","Citizen","Johns",
"Royal Umbrella","Classic Umbrella","Daily Umbrella",
"Premium Umbrella","Ultra Umbrella","Mega Umbrella",
"Super Umbrella","Golden Umbrella","Smart Umbrella",
"Rain Shield","Rain Guard","Storm Guard",
"Wind Proof","Foldable Umbrella","Auto Umbrella",
"Eco Umbrella","Green Umbrella","Kids Umbrella",
"Travel Umbrella","Compact Umbrella","Strong Umbrella",
"Urban Umbrella","Style Umbrella","Fashion Umbrella",
"Rain King","Rain Hub","Fresh Umbrella",
"Heavy Duty","Large Umbrella","Small Umbrella",
"Color Umbrella","Safe Umbrella","Total Rain"};
return brands;
}

if(productName=="slipperbrands"){
String brands[] = {"Bata","Paragon","Relaxo","Sparx",
"Liberty","Woodland","Crocs",
"Premium Slipper","Classic Slipper","Daily Slipper",
"Ultra Slipper","Royal Slipper","Golden Slipper",
"Smart Slipper","Mega Slipper","Super Slipper",
"Soft Slipper","Comfort Slipper","Eco Slipper",
"Green Slipper","Pure Slipper","Urban Slipper",
"Style Slipper","Fashion Slipper","Kids Slipper",
"Men Slipper","Women Slipper","Beach Slipper",
"Home Slipper","Travel Slipper","Light Slipper",
"Strong Slipper","Slipper King","Slipper Hub",
"Fresh Slipper","Flexi Slipper","Total Comfort"};
return brands;
}

if(productName=="shampooconditionerbrands"){
String brands[] = {"Dove Conditioner","Clinic Plus Conditioner","Pantene Conditioner","Tresemme Conditioner",
"Loreal Conditioner","Sunsilk Conditioner","Head & Shoulders Conditioner",
"Garnier Conditioner","Himalaya Conditioner","Biotique Conditioner",
"Premium Conditioner","Classic Conditioner","Daily Conditioner",
"Ultra Conditioner","Royal Conditioner","Golden Conditioner",
"Smart Conditioner","Mega Conditioner","Super Conditioner",
"Smooth Conditioner","Soft Conditioner","Shine Conditioner",
"Eco Conditioner","Green Conditioner","Pure Conditioner",
"Hair Care","Deep Repair","Damage Care",
"Moist Care","Fresh Care","Style Care",
"Conditioner King","Conditioner Hub","Care Plus",
"Healthy Hair","Total Repair","Silky Hair"};
return brands;
}

if(productName=="bedsheetbrands"){
String brands[] = {"Bombay Dyeing","Spaces","Portico","DDecor",
"Raymond Home","Trident","Welspun",
"Premium Bedsheet","Classic Bedsheet","Daily Bedsheet",
"Ultra Bedsheet","Royal Bedsheet","Golden Bedsheet",
"Smart Bedsheet","Mega Bedsheet","Super Bedsheet",
"Cotton Bedsheet","Silk Bedsheet","King Size",
"Queen Size","Single Size","Double Size",
"Eco Bedsheet","Green Bedsheet","Soft Sheet",
"Comfort Sheet","Printed Sheet","Plain Sheet",
"Floral Sheet","Kids Sheet","Luxury Sheet",
"Urban Sheet","Home Sheet","Sheet King",
"Sheet Hub","Fresh Sheet","Total Comfort"};
return brands;
}

if(productName=="pillowbrands"){
String brands[] = {"Sleepwell","Kurlon","Duroflex","Wakefit",
"Nilkamal","Centuary","Peps",
"Premium Pillow","Classic Pillow","Daily Pillow",
"Ultra Pillow","Royal Pillow","Golden Pillow",
"Smart Pillow","Mega Pillow","Super Pillow",
"Soft Pillow","Hard Pillow","Memory Foam",
"Cotton Pillow","Fiber Pillow","Eco Pillow",
"Green Pillow","Pure Pillow","Comfort Pillow",
"Luxury Pillow","Travel Pillow","Kids Pillow",
"Neck Pillow","Back Pillow","Pillow King",
"Pillow Hub","Fresh Pillow","Sleep Pillow",
"Dream Pillow","Cloud Pillow","Total Sleep"};
return brands;
}

if(productName=="curtainbrands"){
String brands[] = {"DDecor Curtains","Spaces Curtains","Portico Curtains","Raymond Curtains",
"Home Centre","Ikea Curtains","Trident Curtains",
"Premium Curtain","Classic Curtain","Daily Curtain",
"Ultra Curtain","Royal Curtain","Golden Curtain",
"Smart Curtain","Mega Curtain","Super Curtain",
"Cotton Curtain","Silk Curtain","Sheer Curtain",
"Blackout Curtain","Printed Curtain","Plain Curtain",
"Eco Curtain","Green Curtain","Luxury Curtain",
"Window Curtain","Door Curtain","Urban Curtain",
"Home Curtain","Curtain King","Curtain Hub",
"Fresh Curtain","Soft Curtain","Heavy Curtain",
"Light Curtain","Style Curtain","Total Decor"};
return brands;
}

if(productName=="bagbrands"){
String brands[] = {"Skybags","American Tourister","Wildcraft","VIP",
"Safari","Aristocrat","Lavie",
"Premium Bag","Classic Bag","Daily Bag",
"Ultra Bag","Royal Bag","Golden Bag",
"Smart Bag","Mega Bag","Super Bag",
"School Bag","College Bag","Travel Bag",
"Laptop Bag","Hand Bag","Eco Bag",
"Green Bag","Pure Bag","Fashion Bag",
"Office Bag","Urban Bag","Style Bag",
"Kids Bag","Men Bag","Women Bag",
"Bag King","Bag Hub","Strong Bag",
"Light Bag","Fresh Bag","Total Carry"};
return brands;
}

if(productName=="watchbrands"){
String brands[] = {"Titan","Fastrack","Sonata","Casio",
"Timex","Fossil","Boat Watch",
"Premium Watch","Classic Watch","Daily Watch",
"Ultra Watch","Royal Watch","Golden Watch",
"Smart Watch","Mega Watch","Super Watch",
"Digital Watch","Analog Watch","Sports Watch",
"Luxury Watch","Eco Watch","Green Watch",
"Pure Watch","Urban Watch","Style Watch",
"Men Watch","Women Watch","Kids Watch",
"Watch King","Watch Hub","Fresh Watch",
"Steel Watch","Leather Watch","Chrono Watch",
"Quartz Watch","Auto Watch","Total Time"};
return brands;
}

if(productName=="sunglassesbrands"){
String brands[] = {"RayBan","Fastrack Glass","Polaroid","IDEE",
"Vincent Chase","Oakley","Titan Eye",
"Premium Glass","Classic Glass","Daily Glass",
"Ultra Glass","Royal Glass","Golden Glass",
"Smart Glass","Mega Glass","Super Glass",
"UV Protect","Polarized Glass","Sports Glass",
"Luxury Glass","Eco Glass","Green Glass",
"Pure Glass","Urban Glass","Style Glass",
"Men Glass","Women Glass","Kids Glass",
"Glass King","Glass Hub","Fresh Glass",
"Black Glass","Blue Glass","Round Glass",
"Square Glass","Cool Glass","Total Style"};
return brands;
}

if(productName=="helmetbrands"){
String brands[] = {"Studds","Vega","Steelbird","LS2",
"Axor","SMK","Royal Enfield Helmet",
"Premium Helmet","Classic Helmet","Daily Helmet",
"Ultra Helmet","Royal Helmet","Golden Helmet",
"Smart Helmet","Mega Helmet","Super Helmet",
"Full Face","Half Face","Open Face",
"Racing Helmet","Eco Helmet","Green Helmet",
"Pure Helmet","Urban Helmet","Safe Helmet",
"Strong Helmet","Light Helmet","Helmet King",
"Helmet Hub","Fresh Helmet","Bike Helmet",
"Men Helmet","Women Helmet","Kids Helmet",
"Pro Helmet","Sport Helmet","Total Safety"};
return brands;
}

if(productName=="powerbankbrands"){
String brands[] = {"Mi Powerbank","Realme Powerbank","Boat Powerbank","Ambrane",
"Portronics","Anker","Syska Powerbank",
"Premium Powerbank","Classic Powerbank","Daily Powerbank",
"Ultra Powerbank","Royal Powerbank","Golden Powerbank",
"Smart Powerbank","Mega Powerbank","Super Powerbank",
"Fast Charge","Quick Charge","Type C Power",
"Eco Powerbank","Green Powerbank","Pure Powerbank",
"Urban Powerbank","Strong Powerbank","Light Powerbank",
"Power King","Power Hub","Fresh Power",
"Heavy Duty","Slim Powerbank","Mini Powerbank",
"Big Powerbank","Travel Powerbank","Pro Powerbank",
"Safe Powerbank","Energy Bank","Total Power"};
return brands;
}
return null;
}
}

