class Magicpin {

public static double search(String foodName){

double price=0.00;

// 1–10
if(foodName=="Burger"){ price=120; }
else if(foodName=="Cheese Burger"){ price=150; }
else if(foodName=="Veg Burger"){ price=100; }
else if(foodName=="Chicken Burger"){ price=160; }
else if(foodName=="French Fries"){ price=90; }
else if(foodName=="Peri Peri Fries"){ price=110; }
else if(foodName=="Pizza"){ price=200; }
else if(foodName=="Cheese Pizza"){ price=220; }
else if(foodName=="Veg Pizza"){ price=180; }
else if(foodName=="Chicken Pizza"){ price=250; }

// 11–20
else if(foodName=="Sandwich"){ price=100; }
else if(foodName=="Grilled Sandwich"){ price=130; }
else if(foodName=="Veg Sandwich"){ price=90; }
else if(foodName=="Club Sandwich"){ price=140; }
else if(foodName=="Pasta"){ price=160; }
else if(foodName=="White Sauce Pasta"){ price=180; }
else if(foodName=="Red Sauce Pasta"){ price=170; }
else if(foodName=="Maggi"){ price=80; }
else if(foodName=="Cheese Maggi"){ price=100; }
else if(foodName=="Masala Maggi"){ price=90; }

// 21–30
else if(foodName=="Dosa"){ price=100; }
else if(foodName=="Masala Dosa"){ price=120; }
else if(foodName=="Plain Dosa"){ price=90; }
else if(foodName=="Rava Dosa"){ price=130; }
else if(foodName=="Idli"){ price=60; }
else if(foodName=="Vada"){ price=70; }
else if(foodName=="Upma"){ price=80; }
else if(foodName=="Poha"){ price=70; }
else if(foodName=="Pongal"){ price=90; }
else if(foodName=="Poori"){ price=100; }

// 31–40
else if(foodName=="Biryani"){ price=220; }
else if(foodName=="Veg Biryani"){ price=180; }
else if(foodName=="Chicken Biryani"){ price=250; }
else if(foodName=="Mutton Biryani"){ price=300; }
else if(foodName=="Fried Rice"){ price=170; }
else if(foodName=="Veg Fried Rice"){ price=150; }
else if(foodName=="Chicken Fried Rice"){ price=200; }
else if(foodName=="Noodles"){ price=160; }
else if(foodName=="Veg Noodles"){ price=140; }
else if(foodName=="Chicken Noodles"){ price=190; }

// 41–50
else if(foodName=="Ice Cream"){ price=100; }
else if(foodName=="Chocolate Ice Cream"){ price=120; }
else if(foodName=="Vanilla Ice Cream"){ price=90; }
else if(foodName=="Strawberry Ice Cream"){ price=110; }
else if(foodName=="Milkshake"){ price=130; }
else if(foodName=="Chocolate Milkshake"){ price=150; }
else if(foodName=="Strawberry Milkshake"){ price=140; }
else if(foodName=="Cold Coffee"){ price=120; }
else if(foodName=="Lassi"){ price=80; }
else if(foodName=="Buttermilk"){ price=60; }

// 51–59
else if(foodName=="Tea"){ price=30; }
else if(foodName=="Coffee"){ price=40; }
else if(foodName=="Green Tea"){ price=50; }
else if(foodName=="Black Coffee"){ price=60; }
else if(foodName=="Mojito"){ price=90; }
else if(foodName=="Lemon Juice"){ price=70; }
else if(foodName=="Orange Juice"){ price=80; }
else if(foodName=="Apple Juice"){ price=100; }
else if(foodName=="Mango Juice"){ price=90; }

else{
System.out.println(foodName+" Not Found");
}

return price;
}


// SECOND METHOD (WITH QUANTITY)

public static double search(String foodName,int quantity){

double price=0.00;

// 1–10
if(foodName=="Burger"){ price=120*quantity; }
else if(foodName=="Cheese Burger"){ price=150*quantity; }
else if(foodName=="Veg Burger"){ price=100*quantity; }
else if(foodName=="Chicken Burger"){ price=160*quantity; }
else if(foodName=="French Fries"){ price=90*quantity; }
else if(foodName=="Peri Peri Fries"){ price=110*quantity; }
else if(foodName=="Pizza"){ price=200*quantity; }
else if(foodName=="Cheese Pizza"){ price=220*quantity; }
else if(foodName=="Veg Pizza"){ price=180*quantity; }
else if(foodName=="Chicken Pizza"){ price=250*quantity; }

// 11–20
else if(foodName=="Sandwich"){ price=100*quantity; }
else if(foodName=="Grilled Sandwich"){ price=130*quantity; }
else if(foodName=="Veg Sandwich"){ price=90*quantity; }
else if(foodName=="Club Sandwich"){ price=140*quantity; }
else if(foodName=="Pasta"){ price=160*quantity; }
else if(foodName=="White Sauce Pasta"){ price=180*quantity; }
else if(foodName=="Red Sauce Pasta"){ price=170*quantity; }
else if(foodName=="Maggi"){ price=80*quantity; }
else if(foodName=="Cheese Maggi"){ price=100*quantity; }
else if(foodName=="Masala Maggi"){ price=90*quantity; }

// 21–30
else if(foodName=="Dosa"){ price=100*quantity; }
else if(foodName=="Masala Dosa"){ price=120*quantity; }
else if(foodName=="Plain Dosa"){ price=90*quantity; }
else if(foodName=="Rava Dosa"){ price=130*quantity; }
else if(foodName=="Idli"){ price=60*quantity; }
else if(foodName=="Vada"){ price=70*quantity; }
else if(foodName=="Upma"){ price=80*quantity; }
else if(foodName=="Poha"){ price=70*quantity; }
else if(foodName=="Pongal"){ price=90*quantity; }
else if(foodName=="Poori"){ price=100*quantity; }

// 31–40
else if(foodName=="Biryani"){ price=220*quantity; }
else if(foodName=="Veg Biryani"){ price=180*quantity; }
else if(foodName=="Chicken Biryani"){ price=250*quantity; }
else if(foodName=="Mutton Biryani"){ price=300*quantity; }
else if(foodName=="Fried Rice"){ price=170*quantity; }
else if(foodName=="Veg Fried Rice"){ price=150*quantity; }
else if(foodName=="Chicken Fried Rice"){ price=200*quantity; }
else if(foodName=="Noodles"){ price=160*quantity; }
else if(foodName=="Veg Noodles"){ price=140*quantity; }
else if(foodName=="Chicken Noodles"){ price=190*quantity; }

// 41–50
else if(foodName=="Ice Cream"){ price=100*quantity; }
else if(foodName=="Chocolate Ice Cream"){ price=120*quantity; }
else if(foodName=="Vanilla Ice Cream"){ price=90*quantity; }
else if(foodName=="Strawberry Ice Cream"){ price=110*quantity; }
else if(foodName=="Milkshake"){ price=130*quantity; }
else if(foodName=="Chocolate Milkshake"){ price=150*quantity; }
else if(foodName=="Strawberry Milkshake"){ price=140*quantity; }
else if(foodName=="Cold Coffee"){ price=120*quantity; }
else if(foodName=="Lassi"){ price=80*quantity; }
else if(foodName=="Buttermilk"){ price=60*quantity; }

// 51–59
else if(foodName=="Tea"){ price=30*quantity; }
else if(foodName=="Coffee"){ price=40*quantity; }
else if(foodName=="Green Tea"){ price=50*quantity; }
else if(foodName=="Black Coffee"){ price=60*quantity; }
else if(foodName=="Mojito"){ price=90*quantity; }
else if(foodName=="Lemon Juice"){ price=70*quantity; }
else if(foodName=="Orange Juice"){ price=80*quantity; }
else if(foodName=="Apple Juice"){ price=100*quantity; }
else if(foodName=="Mango Juice"){ price=90*quantity; }

else{
System.out.println(foodName+" Not Found");
}

return price;
}

}