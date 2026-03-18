class FoodPanda {

public static double search(String foodName){

double price=0.00;

if(foodName=="Samosa"){ price=20; }
else if(foodName=="Kachori"){ price=25; }
else if(foodName=="Aloo Paratha"){ price=60; }
else if(foodName=="Onion Pakoda"){ price=50; }
else if(foodName=="Bonda"){ price=40; }
else if(foodName=="Mirchi Bajji"){ price=45; }
else if(foodName=="Bread Omelette"){ price=70; }
else if(foodName=="Egg Curry"){ price=120; }
else if(foodName=="Chicken Curry"){ price=180; }
else if(foodName=="Mutton Curry"){ price=250; }

else if(foodName=="Paneer Fried Rice"){ price=150; }
else if(foodName=="Mushroom Masala"){ price=160; }
else if(foodName=="Baby Corn Manchurian"){ price=140; }
else if(foodName=="Dragon Chicken"){ price=200; }
else if(foodName=="Chicken Lollipop"){ price=220; }
else if(foodName=="Tandoori Chicken"){ price=300; }
else if(foodName=="Egg Noodles"){ price=130; }
else if(foodName=="Paneer Noodles"){ price=140; }
else if(foodName=="Veg Momos"){ price=100; }
else if(foodName=="Chicken Momos"){ price=120; }

else if(foodName=="Steamed Momos"){ price=110; }
else if(foodName=="Fried Momos"){ price=130; }
else if(foodName=="Cheese Sandwich"){ price=90; }
else if(foodName=="Chicken Wrap"){ price=140; }
else if(foodName=="Veg Wrap"){ price=120; }
else if(foodName=="Paneer Wrap"){ price=130; }
else if(foodName=="Corn Pizza"){ price=220; }
else if(foodName=="Cheese Pizza"){ price=260; }
else if(foodName=="BBQ Chicken Pizza"){ price=320; }
else if(foodName=="Garlic Bread"){ price=110; }

else if(foodName=="Cheese Balls"){ price=150; }
else if(foodName=="Chicken Nuggets"){ price=180; }
else if(foodName=="Peri Peri Fries"){ price=120; }
else if(foodName=="Veg Pasta"){ price=160; }
else if(foodName=="Chicken Pasta"){ price=200; }
else if(foodName=="White Sauce Pasta"){ price=180; }
else if(foodName=="Red Sauce Pasta"){ price=170; }
else if(foodName=="Chocolate Milkshake"){ price=120; }
else if(foodName=="Strawberry Milkshake"){ price=130; }
else if(foodName=="Vanilla Milkshake"){ price=110; }

else if(foodName=="Black Coffee"){ price=40; }
else if(foodName=="Green Tea"){ price=30; }
else if(foodName=="Lemon Tea"){ price=25; }
else if(foodName=="Oreo Shake"){ price=140; }
else if(foodName=="Kitkat Shake"){ price=150; }
else if(foodName=="Brownie"){ price=120; }
else if(foodName=="Cupcake"){ price=80; }
else if(foodName=="Donut"){ price=90; }
else if(foodName=="Waffle"){ price=140; }
else if(foodName=="Pancake"){ price=150; }

else if(foodName=="Fruit Salad"){ price=100; }
else if(foodName=="Veg Salad"){ price=90; }
else if(foodName=="Chicken Salad"){ price=150; }
else if(foodName=="Boiled Egg"){ price=20; }
else if(foodName=="Omelette"){ price=50; }
else if(foodName=="Scrambled Egg"){ price=60; }
else if(foodName=="Fish Curry"){ price=220; }
else if(foodName=="Grilled Fish"){ price=260; }
else if(foodName=="Prawn Fry"){ price=280; }

else{
System.out.println(foodName+" Not Found");
}

return price;
}


// SECOND METHOD (ALL SAME 59 ITEMS)
public static double search(String foodName,int quantity){

double price=0.00;

if(foodName=="Samosa"){ price=20*quantity; }
else if(foodName=="Kachori"){ price=25*quantity; }
else if(foodName=="Aloo Paratha"){ price=60*quantity; }
else if(foodName=="Onion Pakoda"){ price=50*quantity; }
else if(foodName=="Bonda"){ price=40*quantity; }
else if(foodName=="Mirchi Bajji"){ price=45*quantity; }
else if(foodName=="Bread Omelette"){ price=70*quantity; }
else if(foodName=="Egg Curry"){ price=120*quantity; }
else if(foodName=="Chicken Curry"){ price=180*quantity; }
else if(foodName=="Mutton Curry"){ price=250*quantity; }

else if(foodName=="Paneer Fried Rice"){ price=150*quantity; }
else if(foodName=="Mushroom Masala"){ price=160*quantity; }
else if(foodName=="Baby Corn Manchurian"){ price=140*quantity; }
else if(foodName=="Dragon Chicken"){ price=200*quantity; }
else if(foodName=="Chicken Lollipop"){ price=220*quantity; }
else if(foodName=="Tandoori Chicken"){ price=300*quantity; }
else if(foodName=="Egg Noodles"){ price=130*quantity; }
else if(foodName=="Paneer Noodles"){ price=140*quantity; }
else if(foodName=="Veg Momos"){ price=100*quantity; }
else if(foodName=="Chicken Momos"){ price=120*quantity; }

else if(foodName=="Steamed Momos"){ price=110*quantity; }
else if(foodName=="Fried Momos"){ price=130*quantity; }
else if(foodName=="Cheese Sandwich"){ price=90*quantity; }
else if(foodName=="Chicken Wrap"){ price=140*quantity; }
else if(foodName=="Veg Wrap"){ price=120*quantity; }
else if(foodName=="Paneer Wrap"){ price=130*quantity; }
else if(foodName=="Corn Pizza"){ price=220*quantity; }
else if(foodName=="Cheese Pizza"){ price=260*quantity; }
else if(foodName=="BBQ Chicken Pizza"){ price=320*quantity; }
else if(foodName=="Garlic Bread"){ price=110*quantity; }

else if(foodName=="Cheese Balls"){ price=150*quantity; }
else if(foodName=="Chicken Nuggets"){ price=180*quantity; }
else if(foodName=="Peri Peri Fries"){ price=120*quantity; }
else if(foodName=="Veg Pasta"){ price=160*quantity; }
else if(foodName=="Chicken Pasta"){ price=200*quantity; }
else if(foodName=="White Sauce Pasta"){ price=180*quantity; }
else if(foodName=="Red Sauce Pasta"){ price=170*quantity; }
else if(foodName=="Chocolate Milkshake"){ price=120*quantity; }
else if(foodName=="Strawberry Milkshake"){ price=130*quantity; }
else if(foodName=="Vanilla Milkshake"){ price=110*quantity; }

else if(foodName=="Black Coffee"){ price=40*quantity; }
else if(foodName=="Green Tea"){ price=30*quantity; }
else if(foodName=="Lemon Tea"){ price=25*quantity; }
else if(foodName=="Oreo Shake"){ price=140*quantity; }
else if(foodName=="Kitkat Shake"){ price=150*quantity; }
else if(foodName=="Brownie"){ price=120*quantity; }
else if(foodName=="Cupcake"){ price=80*quantity; }
else if(foodName=="Donut"){ price=90*quantity; }
else if(foodName=="Waffle"){ price=140*quantity; }
else if(foodName=="Pancake"){ price=150*quantity; }

else if(foodName=="Fruit Salad"){ price=100*quantity; }
else if(foodName=="Veg Salad"){ price=90*quantity; }
else if(foodName=="Chicken Salad"){ price=150*quantity; }
else if(foodName=="Boiled Egg"){ price=20*quantity; }
else if(foodName=="Omelette"){ price=50*quantity; }
else if(foodName=="Scrambled Egg"){ price=60*quantity; }
else if(foodName=="Fish Curry"){ price=220*quantity; }
else if(foodName=="Grilled Fish"){ price=260*quantity; }
else if(foodName=="Prawn Fry"){ price=280*quantity; }

else{
System.out.println(foodName+" Not Found");
}

return price;
}
}