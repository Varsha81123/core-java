class EatSure {

public static double search(String foodName){

double price=0.00;

// 1–10
if(foodName=="Classic Thali"){ price=180; }
else if(foodName=="Deluxe Thali"){ price=220; }
else if(foodName=="Mini Thali"){ price=150; }
else if(foodName=="North Indian Thali"){ price=200; }
else if(foodName=="South Indian Thali"){ price=190; }
else if(foodName=="Paneer Butter Masala"){ price=210; }
else if(foodName=="Dal Tadka"){ price=160; }
else if(foodName=="Jeera Rice"){ price=140; }
else if(foodName=="Veg Pulao"){ price=150; }
else if(foodName=="Curd Rice"){ price=130; }

// 11–20
else if(foodName=="Lemon Rice"){ price=120; }
else if(foodName=="Tomato Rice"){ price=130; }
else if(foodName=="Fried Rice"){ price=170; }
else if(foodName=="Veg Noodles"){ price=160; }
else if(foodName=="Hakka Noodles"){ price=180; }
else if(foodName=="Schezwan Noodles"){ price=190; }
else if(foodName=="Chilli Paneer"){ price=200; }
else if(foodName=="Gobi Manchurian"){ price=180; }
else if(foodName=="Veg Manchurian"){ price=170; }
else if(foodName=="Spring Rolls"){ price=150; }

// 21–30
else if(foodName=="Masala Dosa"){ price=120; }
else if(foodName=="Plain Dosa"){ price=90; }
else if(foodName=="Rava Dosa"){ price=130; }
else if(foodName=="Onion Dosa"){ price=140; }
else if(foodName=="Idli Sambar"){ price=80; }
else if(foodName=="Vada Sambar"){ price=90; }
else if(foodName=="Poori Bhaji"){ price=110; }
else if(foodName=="Chapati Curry"){ price=140; }
else if(foodName=="Paratha"){ price=100; }
else if(foodName=="Aloo Paratha"){ price=120; }

// 31–40
else if(foodName=="Paneer Paratha"){ price=140; }
else if(foodName=="Stuffed Kulcha"){ price=150; }
else if(foodName=="Butter Naan"){ price=60; }
else if(foodName=="Garlic Naan"){ price=70; }
else if(foodName=="Plain Naan"){ price=50; }
else if(foodName=="Veg Biryani"){ price=180; }
else if(foodName=="Paneer Biryani"){ price=200; }
else if(foodName=="Mushroom Biryani"){ price=190; }
else if(foodName=="Egg Biryani"){ price=210; }
else if(foodName=="Chicken Biryani"){ price=240; }

// 41–50
else if(foodName=="Mutton Biryani"){ price=280; }
else if(foodName=="Hyderabadi Biryani"){ price=260; }
else if(foodName=="Kesari Bath"){ price=90; }
else if(foodName=="Gulab Jamun"){ price=100; }
else if(foodName=="Rasgulla"){ price=110; }
else if(foodName=="Ice Cream Cup"){ price=120; }
else if(foodName=="Falooda"){ price=150; }
else if(foodName=="Lassi"){ price=80; }
else if(foodName=="Buttermilk"){ price=60; }
else if(foodName=="Fresh Lime Juice"){ price=70; }

// 51–59
else if(foodName=="Mango Juice"){ price=90; }
else if(foodName=="Orange Juice"){ price=80; }
else if(foodName=="Apple Juice"){ price=100; }
else if(foodName=="Cold Coffee"){ price=110; }
else if(foodName=="Milkshake"){ price=130; }
else if(foodName=="Chocolate Milkshake"){ price=140; }
else if(foodName=="Strawberry Milkshake"){ price=130; }
else if(foodName=="Oreo Milkshake"){ price=150; }
else if(foodName=="Vanilla Ice Cream"){ price=100; }

else{
System.out.println(foodName+" Not Found");
}

return price;
}


// SECOND METHOD (WITH QUANTITY)

public static double search(String foodName,int quantity){

double price=0.00;

// 1–10
if(foodName=="Classic Thali"){ price=180*quantity; }
else if(foodName=="Deluxe Thali"){ price=220*quantity; }
else if(foodName=="Mini Thali"){ price=150*quantity; }
else if(foodName=="North Indian Thali"){ price=200*quantity; }
else if(foodName=="South Indian Thali"){ price=190*quantity; }
else if(foodName=="Paneer Butter Masala"){ price=210*quantity; }
else if(foodName=="Dal Tadka"){ price=160*quantity; }
else if(foodName=="Jeera Rice"){ price=140*quantity; }
else if(foodName=="Veg Pulao"){ price=150*quantity; }
else if(foodName=="Curd Rice"){ price=130*quantity; }

// 11–20
else if(foodName=="Lemon Rice"){ price=120*quantity; }
else if(foodName=="Tomato Rice"){ price=130*quantity; }
else if(foodName=="Fried Rice"){ price=170*quantity; }
else if(foodName=="Veg Noodles"){ price=160*quantity; }
else if(foodName=="Hakka Noodles"){ price=180*quantity; }
else if(foodName=="Schezwan Noodles"){ price=190*quantity; }
else if(foodName=="Chilli Paneer"){ price=200*quantity; }
else if(foodName=="Gobi Manchurian"){ price=180*quantity; }
else if(foodName=="Veg Manchurian"){ price=170*quantity; }
else if(foodName=="Spring Rolls"){ price=150*quantity; }

// 21–30
else if(foodName=="Masala Dosa"){ price=120*quantity; }
else if(foodName=="Plain Dosa"){ price=90*quantity; }
else if(foodName=="Rava Dosa"){ price=130*quantity; }
else if(foodName=="Onion Dosa"){ price=140*quantity; }
else if(foodName=="Idli Sambar"){ price=80*quantity; }
else if(foodName=="Vada Sambar"){ price=90*quantity; }
else if(foodName=="Poori Bhaji"){ price=110*quantity; }
else if(foodName=="Chapati Curry"){ price=140*quantity; }
else if(foodName=="Paratha"){ price=100*quantity; }
else if(foodName=="Aloo Paratha"){ price=120*quantity; }

// 31–40
else if(foodName=="Paneer Paratha"){ price=140*quantity; }
else if(foodName=="Stuffed Kulcha"){ price=150*quantity; }
else if(foodName=="Butter Naan"){ price=60*quantity; }
else if(foodName=="Garlic Naan"){ price=70*quantity; }
else if(foodName=="Plain Naan"){ price=50*quantity; }
else if(foodName=="Veg Biryani"){ price=180*quantity; }
else if(foodName=="Paneer Biryani"){ price=200*quantity; }
else if(foodName=="Mushroom Biryani"){ price=190*quantity; }
else if(foodName=="Egg Biryani"){ price=210*quantity; }
else if(foodName=="Chicken Biryani"){ price=240*quantity; }

// 41–50
else if(foodName=="Mutton Biryani"){ price=280*quantity; }
else if(foodName=="Hyderabadi Biryani"){ price=260*quantity; }
else if(foodName=="Kesari Bath"){ price=90*quantity; }
else if(foodName=="Gulab Jamun"){ price=100*quantity; }
else if(foodName=="Rasgulla"){ price=110*quantity; }
else if(foodName=="Ice Cream Cup"){ price=120*quantity; }
else if(foodName=="Falooda"){ price=150*quantity; }
else if(foodName=="Lassi"){ price=80*quantity; }
else if(foodName=="Buttermilk"){ price=60*quantity; }
else if(foodName=="Fresh Lime Juice"){ price=70*quantity; }

// 51–59
else if(foodName=="Mango Juice"){ price=90*quantity; }
else if(foodName=="Orange Juice"){ price=80*quantity; }
else if(foodName=="Apple Juice"){ price=100*quantity; }
else if(foodName=="Cold Coffee"){ price=110*quantity; }
else if(foodName=="Milkshake"){ price=130*quantity; }
else if(foodName=="Chocolate Milkshake"){ price=140*quantity; }
else if(foodName=="Strawberry Milkshake"){ price=130*quantity; }
else if(foodName=="Oreo Milkshake"){ price=150*quantity; }
else if(foodName=="Vanilla Ice Cream"){ price=100*quantity; }

else{
System.out.println(foodName+" Not Found");
}

return price;
}

}