class UberEats {

public static double search(String foodName){

double price=0.00;

// 1–10
if(foodName=="Idli"){ price=30; }
else if(foodName=="Vada"){ price=25; }
else if(foodName=="Masala Dosa"){ price=80; }
else if(foodName=="Plain Dosa"){ price=60; }
else if(foodName=="Rava Dosa"){ price=90; }
else if(foodName=="Set Dosa"){ price=70; }
else if(foodName=="Pongal"){ price=50; }
else if(foodName=="Upma"){ price=40; }
else if(foodName=="Poori"){ price=60; }
else if(foodName=="Chole Bhature"){ price=120; }

// 11–20
else if(foodName=="Rajma Rice"){ price=110; }
else if(foodName=="Curd Rice"){ price=80; }
else if(foodName=="Lemon Rice"){ price=70; }
else if(foodName=="Puliyogare"){ price=75; }
else if(foodName=="Bisibele Bath"){ price=90; }
else if(foodName=="Veg Meals"){ price=150; }
else if(foodName=="Chicken Meals"){ price=200; }
else if(foodName=="Fish Meals"){ price=220; }
else if(foodName=="Egg Meals"){ price=140; }
else if(foodName=="Paneer Butter Masala"){ price=180; }

// 21–30
else if(foodName=="Dal Fry"){ price=120; }
else if(foodName=="Jeera Rice"){ price=100; }
else if(foodName=="Veg Biryani"){ price=150; }
else if(foodName=="Chicken Biryani"){ price=220; }
else if(foodName=="Mutton Biryani"){ price=280; }
else if(foodName=="Egg Biryani"){ price=160; }
else if(foodName=="Paneer Biryani"){ price=170; }
else if(foodName=="Gobi Manchurian"){ price=140; }
else if(foodName=="Paneer Manchurian"){ price=160; }
else if(foodName=="Chicken Manchurian"){ price=200; }

// 31–40
else if(foodName=="Spring Rolls"){ price=130; }
else if(foodName=="Veg Burger"){ price=100; }
else if(foodName=="Chicken Burger"){ price=150; }
else if(foodName=="French Fries"){ price=90; }
else if(foodName=="Cheese Fries"){ price=120; }
else if(foodName=="Hot Dog"){ price=130; }
else if(foodName=="Club Sandwich"){ price=150; }
else if(foodName=="Grilled Sandwich"){ price=120; }
else if(foodName=="Cold Coffee"){ price=110; }
else if(foodName=="Iced Tea"){ price=90; }

// 41–50
else if(foodName=="Mojito"){ price=100; }
else if(foodName=="Orange Juice"){ price=80; }
else if(foodName=="Apple Juice"){ price=90; }
else if(foodName=="Watermelon Juice"){ price=70; }
else if(foodName=="Pineapple Juice"){ price=80; }
else if(foodName=="Falooda"){ price=120; }
else if(foodName=="Ice Cream"){ price=90; }
else if(foodName=="Kulfi"){ price=70; }
else if(foodName=="Gulab Jamun"){ price=60; }
else if(foodName=="Rasgulla"){ price=60; }

// 51–59
else if(foodName=="Jalebi"){ price=50; }
else if(foodName=="Kaju Katli"){ price=200; }
else if(foodName=="Laddu"){ price=80; }
else if(foodName=="Barfi"){ price=90; }
else if(foodName=="Halwa"){ price=100; }
else if(foodName=="Kesari Bath"){ price=70; }
else if(foodName=="Roti"){ price=20; }
else if(foodName=="Naan"){ price=40; }
else if(foodName=="Butter Naan"){ price=50; }

else{
System.out.println(foodName+" Not Found");
}

return price;
}



public static double search(String foodName,int quantity){

double price=0.00;


if(foodName=="Idli"){ price=30*quantity; }
else if(foodName=="Vada"){ price=25*quantity; }
else if(foodName=="Masala Dosa"){ price=80*quantity; }
else if(foodName=="Plain Dosa"){ price=60*quantity; }
else if(foodName=="Rava Dosa"){ price=90*quantity; }
else if(foodName=="Set Dosa"){ price=70*quantity; }
else if(foodName=="Pongal"){ price=50*quantity; }
else if(foodName=="Upma"){ price=40*quantity; }
else if(foodName=="Poori"){ price=60*quantity; }
else if(foodName=="Chole Bhature"){ price=120*quantity; }

else if(foodName=="Rajma Rice"){ price=110*quantity; }
else if(foodName=="Curd Rice"){ price=80*quantity; }
else if(foodName=="Lemon Rice"){ price=70*quantity; }
else if(foodName=="Puliyogare"){ price=75*quantity; }
else if(foodName=="Bisibele Bath"){ price=90*quantity; }
else if(foodName=="Veg Meals"){ price=150*quantity; }
else if(foodName=="Chicken Meals"){ price=200*quantity; }
else if(foodName=="Fish Meals"){ price=220*quantity; }
else if(foodName=="Egg Meals"){ price=140*quantity; }
else if(foodName=="Paneer Butter Masala"){ price=180*quantity; }

else if(foodName=="Dal Fry"){ price=120*quantity; }
else if(foodName=="Jeera Rice"){ price=100*quantity; }
else if(foodName=="Veg Biryani"){ price=150*quantity; }
else if(foodName=="Chicken Biryani"){ price=220*quantity; }
else if(foodName=="Mutton Biryani"){ price=280*quantity; }
else if(foodName=="Egg Biryani"){ price=160*quantity; }
else if(foodName=="Paneer Biryani"){ price=170*quantity; }
else if(foodName=="Gobi Manchurian"){ price=140*quantity; }
else if(foodName=="Paneer Manchurian"){ price=160*quantity; }
else if(foodName=="Chicken Manchurian"){ price=200*quantity; }

else if(foodName=="Spring Rolls"){ price=130*quantity; }
else if(foodName=="Veg Burger"){ price=100*quantity; }
else if(foodName=="Chicken Burger"){ price=150*quantity; }
else if(foodName=="French Fries"){ price=90*quantity; }
else if(foodName=="Cheese Fries"){ price=120*quantity; }
else if(foodName=="Hot Dog"){ price=130*quantity; }
else if(foodName=="Club Sandwich"){ price=150*quantity; }
else if(foodName=="Grilled Sandwich"){ price=120*quantity; }
else if(foodName=="Cold Coffee"){ price=110*quantity; }
else if(foodName=="Iced Tea"){ price=90*quantity; }

else if(foodName=="Mojito"){ price=100*quantity; }
else if(foodName=="Orange Juice"){ price=80*quantity; }
else if(foodName=="Apple Juice"){ price=90*quantity; }
else if(foodName=="Watermelon Juice"){ price=70*quantity; }
else if(foodName=="Pineapple Juice"){ price=80*quantity; }
else if(foodName=="Falooda"){ price=120*quantity; }
else if(foodName=="Ice Cream"){ price=90*quantity; }
else if(foodName=="Kulfi"){ price=70*quantity; }
else if(foodName=="Gulab Jamun"){ price=60*quantity; }
else if(foodName=="Rasgulla"){ price=60*quantity; }

else if(foodName=="Jalebi"){ price=50*quantity; }
else if(foodName=="Kaju Katli"){ price=200*quantity; }
else if(foodName=="Laddu"){ price=80*quantity; }
else if(foodName=="Barfi"){ price=90*quantity; }
else if(foodName=="Halwa"){ price=100*quantity; }
else if(foodName=="Kesari Bath"){ price=70*quantity; }
else if(foodName=="Roti"){ price=20*quantity; }
else if(foodName=="Naan"){ price=40*quantity; }
else if(foodName=="Butter Naan"){ price=50*quantity; }

else{
System.out.println(foodName+" Not Found");
}

return price;
}
}