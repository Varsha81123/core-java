class Grab {

public static double search(String foodName){

double price=0.00;

// 1–10
if(foodName=="Sushi"){ price=200; }
else if(foodName=="Ramen"){ price=180; }
else if(foodName=="Tempura"){ price=220; }
else if(foodName=="Udon"){ price=170; }
else if(foodName=="Miso Soup"){ price=90; }
else if(foodName=="Spring Sushi"){ price=210; }
else if(foodName=="Teriyaki Chicken"){ price=250; }
else if(foodName=="Katsu Curry"){ price=260; }
else if(foodName=="Onigiri"){ price=120; }
else if(foodName=="Takoyaki"){ price=150; }

// 11–20
else if(foodName=="Pad Thai"){ price=180; }
else if(foodName=="Green Curry"){ price=200; }
else if(foodName=="Red Curry"){ price=210; }
else if(foodName=="Tom Yum Soup"){ price=190; }
else if(foodName=="Thai Fried Rice"){ price=170; }
else if(foodName=="Basil Chicken"){ price=200; }
else if(foodName=="Mango Sticky Rice"){ price=160; }
else if(foodName=="Satay Chicken"){ price=180; }
else if(foodName=="Thai Noodles"){ price=150; }
else if(foodName=="Coconut Soup"){ price=140; }

// 21–30
else if(foodName=="Dim Sum"){ price=220; }
else if(foodName=="Fried Dumplings"){ price=200; }
else if(foodName=="Sweet and Sour Chicken"){ price=230; }
else if(foodName=="Kung Pao Chicken"){ price=240; }
else if(foodName=="Hakka Noodles"){ price=160; }
else if(foodName=="Schezwan Rice"){ price=170; }
else if(foodName=="Chilli Paneer"){ price=180; }
else if(foodName=="Hot and Sour Soup"){ price=150; }
else if(foodName=="Manchow Soup"){ price=140; }
else if(foodName=="Spring Rolls Veg"){ price=130; }

// 31–40
else if(foodName=="Beef Burger"){ price=250; }
else if(foodName=="Chicken Wings"){ price=220; }
else if(foodName=="BBQ Ribs"){ price=300; }
else if(foodName=="Steak"){ price=350; }
else if(foodName=="Grilled Chicken"){ price=260; }
else if(foodName=="Caesar Salad"){ price=180; }
else if(foodName=="Greek Salad"){ price=170; }
else if(foodName=="Pasta Alfredo"){ price=220; }
else if(foodName=="Lasagna"){ price=240; }
else if(foodName=="Mac and Cheese"){ price=200; }

// 41–50
else if(foodName=="Chocolate Cake"){ price=150; }
else if(foodName=="Cheesecake"){ price=180; }
else if(foodName=="Ice Latte"){ price=120; }
else if(foodName=="Cappuccino"){ price=130; }
else if(foodName=="Espresso"){ price=100; }
else if(foodName=="Mocha"){ price=140; }
else if(foodName=="Smoothie"){ price=160; }
else if(foodName=="Milk Tea"){ price=110; }
else if(foodName=="Bubble Tea"){ price=130; }
else if(foodName=="Lemonade"){ price=90; }

// 51–59
else if(foodName=="Nachos"){ price=150; }
else if(foodName=="Tacos"){ price=180; }
else if(foodName=="Burrito"){ price=200; }
else if(foodName=="Quesadilla"){ price=190; }
else if(foodName=="Fajitas"){ price=220; }
else if(foodName=="Churros"){ price=140; }
else if(foodName=="Guacamole"){ price=160; }
else if(foodName=="Salsa Chips"){ price=120; }
else if(foodName=="Enchiladas"){ price=210; }

else{
System.out.println(foodName+" Not Found");
}

return price;
}


// SECOND METHOD
public static double search(String foodName,int quantity){

double price=0.00;

// SAME 59 ITEMS
if(foodName=="Sushi"){ price=200*quantity; }
else if(foodName=="Ramen"){ price=180*quantity; }
else if(foodName=="Tempura"){ price=220*quantity; }
else if(foodName=="Udon"){ price=170*quantity; }
else if(foodName=="Miso Soup"){ price=90*quantity; }
else if(foodName=="Spring Sushi"){ price=210*quantity; }
else if(foodName=="Teriyaki Chicken"){ price=250*quantity; }
else if(foodName=="Katsu Curry"){ price=260*quantity; }
else if(foodName=="Onigiri"){ price=120*quantity; }
else if(foodName=="Takoyaki"){ price=150*quantity; }

else if(foodName=="Pad Thai"){ price=180*quantity; }
else if(foodName=="Green Curry"){ price=200*quantity; }
else if(foodName=="Red Curry"){ price=210*quantity; }
else if(foodName=="Tom Yum Soup"){ price=190*quantity; }
else if(foodName=="Thai Fried Rice"){ price=170*quantity; }
else if(foodName=="Basil Chicken"){ price=200*quantity; }
else if(foodName=="Mango Sticky Rice"){ price=160*quantity; }
else if(foodName=="Satay Chicken"){ price=180*quantity; }
else if(foodName=="Thai Noodles"){ price=150*quantity; }
else if(foodName=="Coconut Soup"){ price=140*quantity; }

else if(foodName=="Dim Sum"){ price=220*quantity; }
else if(foodName=="Fried Dumplings"){ price=200*quantity; }
else if(foodName=="Sweet and Sour Chicken"){ price=230*quantity; }
else if(foodName=="Kung Pao Chicken"){ price=240*quantity; }
else if(foodName=="Hakka Noodles"){ price=160*quantity; }
else if(foodName=="Schezwan Rice"){ price=170*quantity; }
else if(foodName=="Chilli Paneer"){ price=180*quantity; }
else if(foodName=="Hot and Sour Soup"){ price=150*quantity; }
else if(foodName=="Manchow Soup"){ price=140*quantity; }
else if(foodName=="Spring Rolls Veg"){ price=130*quantity; }

else if(foodName=="Beef Burger"){ price=250*quantity; }
else if(foodName=="Chicken Wings"){ price=220*quantity; }
else if(foodName=="BBQ Ribs"){ price=300*quantity; }
else if(foodName=="Steak"){ price=350*quantity; }
else if(foodName=="Grilled Chicken"){ price=260*quantity; }
else if(foodName=="Caesar Salad"){ price=180*quantity; }
else if(foodName=="Greek Salad"){ price=170*quantity; }
else if(foodName=="Pasta Alfredo"){ price=220*quantity; }
else if(foodName=="Lasagna"){ price=240*quantity; }
else if(foodName=="Mac and Cheese"){ price=200*quantity; }

else if(foodName=="Chocolate Cake"){ price=150*quantity; }
else if(foodName=="Cheesecake"){ price=180*quantity; }
else if(foodName=="Ice Latte"){ price=120*quantity; }
else if(foodName=="Cappuccino"){ price=130*quantity; }
else if(foodName=="Espresso"){ price=100*quantity; }
else if(foodName=="Mocha"){ price=140*quantity; }
else if(foodName=="Smoothie"){ price=160*quantity; }
else if(foodName=="Milk Tea"){ price=110*quantity; }
else if(foodName=="Bubble Tea"){ price=130*quantity; }
else if(foodName=="Lemonade"){ price=90*quantity; }

else if(foodName=="Nachos"){ price=150*quantity; }
else if(foodName=="Tacos"){ price=180*quantity; }
else if(foodName=="Burrito"){ price=200*quantity; }
else if(foodName=="Quesadilla"){ price=190*quantity; }
else if(foodName=="Fajitas"){ price=220*quantity; }
else if(foodName=="Churros"){ price=140*quantity; }
else if(foodName=="Guacamole"){ price=160*quantity; }
else if(foodName=="Salsa Chips"){ price=120*quantity; }
else if(foodName=="Enchiladas"){ price=210*quantity; }

else{
System.out.println(foodName+" Not Found");
}

return price;
}
}