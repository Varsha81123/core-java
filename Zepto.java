class Zepto {

public static double search(String itemName){

double price=0.00;

// 1–10
if(itemName=="Milk"){ price=50; }
else if(itemName=="Curd"){ price=40; }
else if(itemName=="Butter"){ price=60; }
else if(itemName=="Cheese"){ price=80; }
else if(itemName=="Paneer"){ price=90; }
else if(itemName=="Eggs"){ price=70; }
else if(itemName=="Bread"){ price=30; }
else if(itemName=="Brown Bread"){ price=40; }
else if(itemName=="Jam"){ price=100; }
else if(itemName=="Honey"){ price=120; }

// 11–20
else if(itemName=="Rice"){ price=60; }
else if(itemName=="Wheat Flour"){ price=50; }
else if(itemName=="Rava"){ price=45; }
else if(itemName=="Maida"){ price=40; }
else if(itemName=="Sugar"){ price=45; }
else if(itemName=="Salt"){ price=20; }
else if(itemName=="Oil"){ price=150; }
else if(itemName=="Ghee"){ price=200; }
else if(itemName=="Toor Dal"){ price=110; }
else if(itemName=="Moong Dal"){ price=100; }

// 21–30
else if(itemName=="Chana Dal"){ price=90; }
else if(itemName=="Masoor Dal"){ price=95; }
else if(itemName=="Turmeric Powder"){ price=60; }
else if(itemName=="Chilli Powder"){ price=70; }
else if(itemName=="Coriander Powder"){ price=65; }
else if(itemName=="Garam Masala"){ price=80; }
else if(itemName=="Cumin Seeds"){ price=90; }
else if(itemName=="Mustard Seeds"){ price=50; }
else if(itemName=="Pepper"){ price=120; }
else if(itemName=="Cardamom"){ price=200; }

// 31–40
else if(itemName=="Apple"){ price=150; }
else if(itemName=="Banana"){ price=60; }
else if(itemName=="Orange"){ price=80; }
else if(itemName=="Grapes"){ price=90; }
else if(itemName=="Watermelon"){ price=70; }
else if(itemName=="Mango"){ price=120; }
else if(itemName=="Pineapple"){ price=100; }
else if(itemName=="Papaya"){ price=80; }
else if(itemName=="Guava"){ price=70; }
else if(itemName=="Strawberry"){ price=140; }

// 41–50
else if(itemName=="Potato"){ price=40; }
else if(itemName=="Onion"){ price=50; }
else if(itemName=="Tomato"){ price=45; }
else if(itemName=="Carrot"){ price=60; }
else if(itemName=="Beans"){ price=70; }
else if(itemName=="Cabbage"){ price=50; }
else if(itemName=="Cauliflower"){ price=60; }
else if(itemName=="Spinach"){ price=30; }
else if(itemName=="Cucumber"){ price=40; }
else if(itemName=="Capsicum"){ price=80; }

// 51–59
else if(itemName=="Biscuits"){ price=30; }
else if(itemName=="Chips"){ price=20; }
else if(itemName=="Soft Drink"){ price=50; }
else if(itemName=="Juice"){ price=60; }
else if(itemName=="Chocolate"){ price=80; }
else if(itemName=="Ice Cream"){ price=100; }
else if(itemName=="Noodles"){ price=40; }
else if(itemName=="Pasta"){ price=70; }
else if(itemName=="Oats"){ price=90; }

else{
System.out.println(itemName+" Not Found");
}

return price;
}


// SECOND METHOD
public static double search(String itemName,int quantity){

double price=0.00;

// SAME 59 ITEMS
if(itemName=="Milk"){ price=50*quantity; }
else if(itemName=="Curd"){ price=40*quantity; }
else if(itemName=="Butter"){ price=60*quantity; }
else if(itemName=="Cheese"){ price=80*quantity; }
else if(itemName=="Paneer"){ price=90*quantity; }
else if(itemName=="Eggs"){ price=70*quantity; }
else if(itemName=="Bread"){ price=30*quantity; }
else if(itemName=="Brown Bread"){ price=40*quantity; }
else if(itemName=="Jam"){ price=100*quantity; }
else if(itemName=="Honey"){ price=120*quantity; }

else if(itemName=="Rice"){ price=60*quantity; }
else if(itemName=="Wheat Flour"){ price=50*quantity; }
else if(itemName=="Rava"){ price=45*quantity; }
else if(itemName=="Maida"){ price=40*quantity; }
else if(itemName=="Sugar"){ price=45*quantity; }
else if(itemName=="Salt"){ price=20*quantity; }
else if(itemName=="Oil"){ price=150*quantity; }
else if(itemName=="Ghee"){ price=200*quantity; }
else if(itemName=="Toor Dal"){ price=110*quantity; }
else if(itemName=="Moong Dal"){ price=100*quantity; }

else if(itemName=="Chana Dal"){ price=90*quantity; }
else if(itemName=="Masoor Dal"){ price=95*quantity; }
else if(itemName=="Turmeric Powder"){ price=60*quantity; }
else if(itemName=="Chilli Powder"){ price=70*quantity; }
else if(itemName=="Coriander Powder"){ price=65*quantity; }
else if(itemName=="Garam Masala"){ price=80*quantity; }
else if(itemName=="Cumin Seeds"){ price=90*quantity; }
else if(itemName=="Mustard Seeds"){ price=50*quantity; }
else if(itemName=="Pepper"){ price=120*quantity; }
else if(itemName=="Cardamom"){ price=200*quantity; }

else if(itemName=="Apple"){ price=150*quantity; }
else if(itemName=="Banana"){ price=60*quantity; }
else if(itemName=="Orange"){ price=80*quantity; }
else if(itemName=="Grapes"){ price=90*quantity; }
else if(itemName=="Watermelon"){ price=70*quantity; }
else if(itemName=="Mango"){ price=120*quantity; }
else if(itemName=="Pineapple"){ price=100*quantity; }
else if(itemName=="Papaya"){ price=80*quantity; }
else if(itemName=="Guava"){ price=70*quantity; }
else if(itemName=="Strawberry"){ price=140*quantity; }

else if(itemName=="Potato"){ price=40*quantity; }
else if(itemName=="Onion"){ price=50*quantity; }
else if(itemName=="Tomato"){ price=45*quantity; }
else if(itemName=="Carrot"){ price=60*quantity; }
else if(itemName=="Beans"){ price=70*quantity; }
else if(itemName=="Cabbage"){ price=50*quantity; }
else if(itemName=="Cauliflower"){ price=60*quantity; }
else if(itemName=="Spinach"){ price=30*quantity; }
else if(itemName=="Cucumber"){ price=40*quantity; }
else if(itemName=="Capsicum"){ price=80*quantity; }

else if(itemName=="Biscuits"){ price=30*quantity; }
else if(itemName=="Chips"){ price=20*quantity; }
else if(itemName=="Soft Drink"){ price=50*quantity; }
else if(itemName=="Juice"){ price=60*quantity; }
else if(itemName=="Chocolate"){ price=80*quantity; }
else if(itemName=="Ice Cream"){ price=100*quantity; }
else if(itemName=="Noodles"){ price=40*quantity; }
else if(itemName=="Pasta"){ price=70*quantity; }
else if(itemName=="Oats"){ price=90*quantity; }

else{
System.out.println(itemName+" Not Found");
}

return price;
}
}