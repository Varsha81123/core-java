class DoorDash {

public static double search(String foodName){

double price=0.00;

// 1–10
if(foodName=="BBQ Chicken Pizza"){ price=250; }
else if(foodName=="Pepperoni Pizza"){ price=260; }
else if(foodName=="Veggie Pizza"){ price=220; }
else if(foodName=="Cheese Pizza"){ price=200; }
else if(foodName=="Margherita Pizza"){ price=210; }
else if(foodName=="Chicken Wrap"){ price=180; }
else if(foodName=="Veg Wrap"){ price=150; }
else if(foodName=="Falafel Wrap"){ price=160; }
else if(foodName=="Chicken Shawarma"){ price=190; }
else if(foodName=="Paneer Wrap"){ price=170; }

// 11–20
else if(foodName=="Chicken Nuggets"){ price=140; }
else if(foodName=="Fish Fingers"){ price=180; }
else if(foodName=="Chicken Popcorn"){ price=150; }
else if(foodName=="Garlic Bread"){ price=120; }
else if(foodName=="Cheese Garlic Bread"){ price=140; }
else if(foodName=="Stuffed Crust Pizza"){ price=300; }
else if(foodName=="Loaded Fries"){ price=160; }
else if(foodName=="Peri Peri Fries"){ price=130; }
else if(foodName=="Zinger Burger"){ price=180; }
else if(foodName=="Double Chicken Burger"){ price=220; }

// 21–30
else if(foodName=="Veg Supreme Burger"){ price=170; }
else if(foodName=="Chicken Taco"){ price=160; }
else if(foodName=="Veg Taco"){ price=140; }
else if(foodName=="Chicken Burrito"){ price=200; }
else if(foodName=="Veg Burrito"){ price=180; }
else if(foodName=="Chicken Quesadilla"){ price=210; }
else if(foodName=="Veg Quesadilla"){ price=190; }
else if(foodName=="Nacho Platter"){ price=180; }
else if(foodName=="Chicken Pasta"){ price=220; }
else if(foodName=="Veg Pasta"){ price=200; }

// 31–40
else if(foodName=="White Sauce Pasta"){ price=210; }
else if(foodName=="Red Sauce Pasta"){ price=200; }
else if(foodName=="Chicken Alfredo"){ price=240; }
else if(foodName=="Spaghetti"){ price=190; }
else if(foodName=="Macaroni"){ price=180; }
else if(foodName=="Chicken Soup"){ price=150; }
else if(foodName=="Veg Soup"){ price=120; }
else if(foodName=="Corn Soup"){ price=130; }
else if(foodName=="Mushroom Soup"){ price=140; }
else if(foodName=="Hot Chocolate"){ price=120; }

// 41–50
else if(foodName=="Cold Coffee"){ price=110; }
else if(foodName=="Vanilla Shake"){ price=130; }
else if(foodName=="Chocolate Shake"){ price=140; }
else if(foodName=="Strawberry Shake"){ price=130; }
else if(foodName=="Oreo Shake"){ price=150; }
else if(foodName=="Brownie"){ price=120; }
else if(foodName=="Cupcake"){ price=100; }
else if(foodName=="Donut"){ price=90; }
else if(foodName=="Muffin"){ price=110; }
else if(foodName=="Pancakes"){ price=160; }

// 51–59
else if(foodName=="Waffles"){ price=170; }
else if(foodName=="French Toast"){ price=150; }
else if(foodName=="Granola Bowl"){ price=180; }
else if(foodName=="Fruit Bowl"){ price=160; }
else if(foodName=="Protein Shake"){ price=200; }
else if(foodName=="Energy Drink"){ price=120; }
else if(foodName=="Iced Latte"){ price=130; }
else if(foodName=="Black Coffee"){ price=100; }
else if(foodName=="Green Tea"){ price=90; }

else{
System.out.println(foodName+" Not Found");
}

return price;
}


// SECOND METHOD (WITH QUANTITY)

public static double search(String foodName,int quantity){

double price=0.00;

// 1–10
if(foodName=="BBQ Chicken Pizza"){ price=250*quantity; }
else if(foodName=="Pepperoni Pizza"){ price=260*quantity; }
else if(foodName=="Veggie Pizza"){ price=220*quantity; }
else if(foodName=="Cheese Pizza"){ price=200*quantity; }
else if(foodName=="Margherita Pizza"){ price=210*quantity; }
else if(foodName=="Chicken Wrap"){ price=180*quantity; }
else if(foodName=="Veg Wrap"){ price=150*quantity; }
else if(foodName=="Falafel Wrap"){ price=160*quantity; }
else if(foodName=="Chicken Shawarma"){ price=190*quantity; }
else if(foodName=="Paneer Wrap"){ price=170*quantity; }

// 11–20
else if(foodName=="Chicken Nuggets"){ price=140*quantity; }
else if(foodName=="Fish Fingers"){ price=180*quantity; }
else if(foodName=="Chicken Popcorn"){ price=150*quantity; }
else if(foodName=="Garlic Bread"){ price=120*quantity; }
else if(foodName=="Cheese Garlic Bread"){ price=140*quantity; }
else if(foodName=="Stuffed Crust Pizza"){ price=300*quantity; }
else if(foodName=="Loaded Fries"){ price=160*quantity; }
else if(foodName=="Peri Peri Fries"){ price=130*quantity; }
else if(foodName=="Zinger Burger"){ price=180*quantity; }
else if(foodName=="Double Chicken Burger"){ price=220*quantity; }

// 21–30
else if(foodName=="Veg Supreme Burger"){ price=170*quantity; }
else if(foodName=="Chicken Taco"){ price=160*quantity; }
else if(foodName=="Veg Taco"){ price=140*quantity; }
else if(foodName=="Chicken Burrito"){ price=200*quantity; }
else if(foodName=="Veg Burrito"){ price=180*quantity; }
else if(foodName=="Chicken Quesadilla"){ price=210*quantity; }
else if(foodName=="Veg Quesadilla"){ price=190*quantity; }
else if(foodName=="Nacho Platter"){ price=180*quantity; }
else if(foodName=="Chicken Pasta"){ price=220*quantity; }
else if(foodName=="Veg Pasta"){ price=200*quantity; }

// 31–40
else if(foodName=="White Sauce Pasta"){ price=210*quantity; }
else if(foodName=="Red Sauce Pasta"){ price=200*quantity; }
else if(foodName=="Chicken Alfredo"){ price=240*quantity; }
else if(foodName=="Spaghetti"){ price=190*quantity; }
else if(foodName=="Macaroni"){ price=180*quantity; }
else if(foodName=="Chicken Soup"){ price=150*quantity; }
else if(foodName=="Veg Soup"){ price=120*quantity; }
else if(foodName=="Corn Soup"){ price=130*quantity; }
else if(foodName=="Mushroom Soup"){ price=140*quantity; }
else if(foodName=="Hot Chocolate"){ price=120*quantity; }

// 41–50
else if(foodName=="Cold Coffee"){ price=110*quantity; }
else if(foodName=="Vanilla Shake"){ price=130*quantity; }
else if(foodName=="Chocolate Shake"){ price=140*quantity; }
else if(foodName=="Strawberry Shake"){ price=130*quantity; }
else if(foodName=="Oreo Shake"){ price=150*quantity; }
else if(foodName=="Brownie"){ price=120*quantity; }
else if(foodName=="Cupcake"){ price=100*quantity; }
else if(foodName=="Donut"){ price=90*quantity; }
else if(foodName=="Muffin"){ price=110*quantity; }
else if(foodName=="Pancakes"){ price=160*quantity; }

// 51–59
else if(foodName=="Waffles"){ price=170*quantity; }
else if(foodName=="French Toast"){ price=150*quantity; }
else if(foodName=="Granola Bowl"){ price=180*quantity; }
else if(foodName=="Fruit Bowl"){ price=160*quantity; }
else if(foodName=="Protein Shake"){ price=200*quantity; }
else if(foodName=="Energy Drink"){ price=120*quantity; }
else if(foodName=="Iced Latte"){ price=130*quantity; }
else if(foodName=="Black Coffee"){ price=100*quantity; }
else if(foodName=="Green Tea"){ price=90*quantity; }

else{
System.out.println(foodName+" Not Found");
}

return price;
}

}