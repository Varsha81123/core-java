class Zomato {

public static double search(String foodName){

double price=0.00;

if(foodName=="Burger"){ price=99; return price; }
else if(foodName=="Veg Biriyani"){ price=230; return price; }
else if(foodName=="Chicken Biriyani"){ price=280; return price; }
else if(foodName=="Mutton Biriyani"){ price=350; return price; }
else if(foodName=="Paneer Butter Masala"){ price=220; return price; }
else if(foodName=="Butter Naan"){ price=40; return price; }
else if(foodName=="Masala Dosa"){ price=90; return price; }
else if(foodName=="Plain Dosa"){ price=70; return price; }
else if(foodName=="Idli"){ price=50; return price; }
else if(foodName=="Vada"){ price=45; return price; }
else if(foodName=="Puri Bhaji"){ price=80; return price; }
else if(foodName=="Veg Fried Rice"){ price=150; return price; }
else if(foodName=="Chicken Fried Rice"){ price=180; return price; }
else if(foodName=="Egg Fried Rice"){ price=160; return price; }
else if(foodName=="Veg Noodles"){ price=140; return price; }
else if(foodName=="Chicken Noodles"){ price=170; return price; }
else if(foodName=="Paneer Tikka"){ price=260; return price; }
else if(foodName=="Chicken Tikka"){ price=300; return price; }
else if(foodName=="Gobi Manchurian"){ price=160; return price; }
else if(foodName=="Chilli Chicken"){ price=220; return price; }
else if(foodName=="Spring Roll"){ price=120; return price; }
else if(foodName=="Veg Burger"){ price=110; return price; }
else if(foodName=="Chicken Burger"){ price=150; return price; }
else if(foodName=="French Fries"){ price=100; return price; }
else if(foodName=="Pizza Margherita"){ price=250; return price; }
else if(foodName=="Chicken Pizza"){ price=320; return price; }
else if(foodName=="Veg Sandwich"){ price=90; return price; }
else if(foodName=="Grilled Sandwich"){ price=120; return price; }
else if(foodName=="Club Sandwich"){ price=180; return price; }
else if(foodName=="Tomato Soup"){ price=80; return price; }
else if(foodName=="Sweet Corn Soup"){ price=100; return price; }
else if(foodName=="Hot and Sour Soup"){ price=110; return price; }
else if(foodName=="Ice Cream"){ price=90; return price; }
else if(foodName=="Chocolate Cake"){ price=150; return price; }
else if(foodName=="Gulab Jamun"){ price=70; return price; }
else if(foodName=="Rasgulla"){ price=75; return price; }
else if(foodName=="Falooda"){ price=130; return price; }
else if(foodName=="Cold Coffee"){ price=120; return price; }
else if(foodName=="Milkshake"){ price=140; return price; }
else if(foodName=="Lassi"){ price=80; return price; }
else if(foodName=="Tea"){ price=20; return price; }
else if(foodName=="Coffee"){ price=25; return price; }
else if(foodName=="Mojito"){ price=110; return price; }
else if(foodName=="Pasta Alfredo"){ price=200; return price; }
else if(foodName=="Pasta Red Sauce"){ price=190; return price; }
else if(foodName=="Lasagna"){ price=280; return price; }
else if(foodName=="Tandoori Roti"){ price=30; return price; }
else if(foodName=="Jeera Rice"){ price=130; return price; }
else if(foodName=="Curd Rice"){ price=100; return price; }
else if(foodName=="Lemon Rice"){ price=90; return price; }
else if(foodName=="Upma"){ price=60; return price; }
else if(foodName=="Poha"){ price=50; return price; }
else if(foodName=="Pav Bhaji"){ price=140; return price; }
else if(foodName=="Chole Bhature"){ price=160; return price; }
else if(foodName=="Rajma Chawal"){ price=150; return price; }
else if(foodName=="Dal Makhani"){ price=180; return price; }
else if(foodName=="Fish Fry"){ price=260; return price; }
else if(foodName=="Prawn Curry"){ price=320; return price; }
else if(foodName=="Chicken Biryani Family Pack"){ price=450; return price; }

else{
System.out.println(foodName+" Not Found");
}
return 0.00;
}


public static double search(String foodName,int quantity){

double price=0.00;

if(foodName=="Burger"){ price=99*quantity; return price; }
else if(foodName=="Veg Biriyani"){ price=230*quantity; return price; }
else if(foodName=="Chicken Biriyani"){ price=280*quantity; return price; }
else if(foodName=="Mutton Biriyani"){ price=350*quantity; return price; }
else if(foodName=="Paneer Butter Masala"){ price=220*quantity; return price; }
else if(foodName=="Butter Naan"){ price=40*quantity; return price; }
else if(foodName=="Masala Dosa"){ price=90*quantity; return price; }
else if(foodName=="Plain Dosa"){ price=70*quantity; return price; }
else if(foodName=="Idli"){ price=50*quantity; return price; }
else if(foodName=="Vada"){ price=45*quantity; return price; }
else if(foodName=="Puri Bhaji"){ price=80*quantity; return price; }
else if(foodName=="Veg Fried Rice"){ price=150*quantity; return price; }
else if(foodName=="Chicken Fried Rice"){ price=180*quantity; return price; }
else if(foodName=="Egg Fried Rice"){ price=160*quantity; return price; }
else if(foodName=="Veg Noodles"){ price=140*quantity; return price; }
else if(foodName=="Chicken Noodles"){ price=170*quantity; return price; }
else if(foodName=="Paneer Tikka"){ price=260*quantity; return price; }
else if(foodName=="Chicken Tikka"){ price=300*quantity; return price; }
else if(foodName=="Gobi Manchurian"){ price=160*quantity; return price; }
else if(foodName=="Chilli Chicken"){ price=220*quantity; return price; }
else if(foodName=="Spring Roll"){ price=120*quantity; return price; }
else if(foodName=="Veg Burger"){ price=110*quantity; return price; }
else if(foodName=="Chicken Burger"){ price=150*quantity; return price; }
else if(foodName=="French Fries"){ price=100*quantity; return price; }
else if(foodName=="Pizza Margherita"){ price=250*quantity; return price; }
else if(foodName=="Chicken Pizza"){ price=320*quantity; return price; }
else if(foodName=="Veg Sandwich"){ price=90*quantity; return price; }
else if(foodName=="Grilled Sandwich"){ price=120*quantity; return price; }
else if(foodName=="Club Sandwich"){ price=180*quantity; return price; }
else if(foodName=="Tomato Soup"){ price=80*quantity; return price; }
else if(foodName=="Sweet Corn Soup"){ price=100*quantity; return price; }
else if(foodName=="Hot and Sour Soup"){ price=110*quantity; return price; }
else if(foodName=="Ice Cream"){ price=90*quantity; return price; }
else if(foodName=="Chocolate Cake"){ price=150*quantity; return price; }
else if(foodName=="Gulab Jamun"){ price=70*quantity; return price; }
else if(foodName=="Rasgulla"){ price=75*quantity; return price; }
else if(foodName=="Falooda"){ price=130*quantity; return price; }
else if(foodName=="Cold Coffee"){ price=120*quantity; return price; }
else if(foodName=="Milkshake"){ price=140*quantity; return price; }
else if(foodName=="Lassi"){ price=80*quantity; return price; }
else if(foodName=="Tea"){ price=20*quantity; return price; }
else if(foodName=="Coffee"){ price=25*quantity; return price; }
else if(foodName=="Mojito"){ price=110*quantity; return price; }
else if(foodName=="Pasta Alfredo"){ price=200*quantity; return price; }
else if(foodName=="Pasta Red Sauce"){ price=190*quantity; return price; }
else if(foodName=="Lasagna"){ price=280*quantity; return price; }
else if(foodName=="Tandoori Roti"){ price=30*quantity; return price; }
else if(foodName=="Jeera Rice"){ price=130*quantity; return price; }
else if(foodName=="Curd Rice"){ price=100*quantity; return price; }
else if(foodName=="Lemon Rice"){ price=90*quantity; return price; }
else if(foodName=="Upma"){ price=60*quantity; return price; }
else if(foodName=="Poha"){ price=50*quantity; return price; }
else if(foodName=="Pav Bhaji"){ price=140*quantity; return price; }
else if(foodName=="Chole Bhature"){ price=160*quantity; return price; }
else if(foodName=="Rajma Chawal"){ price=150*quantity; return price; }
else if(foodName=="Dal Makhani"){ price=180*quantity; return price; }
else if(foodName=="Fish Fry"){ price=260*quantity; return price; }
else if(foodName=="Prawn Curry"){ price=320*quantity; return price; }
else if(foodName=="Chicken Biryani Family Pack"){ price=450*quantity; return price; }

else{
System.out.println(foodName+" Not Found");
}
return price;
}
}