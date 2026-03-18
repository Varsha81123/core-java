class Swiggy{

public static double search(String foodName){

double price=0.00;
if(foodName=="Burger"){
    price=99.00;
	return price;
}
else if(foodName=="Veg Biriyani"){
    price=230.00;
	return price;
}
else if(foodName=="Veg Biriyani"){
    price=230.00;
    return price;
}
else if(foodName=="Chicken Biriyani"){
    price=280.00;
    return price;
}
else if(foodName=="Mutton Biriyani"){
    price=350.00;
    return price;
}
else if(foodName=="Paneer Butter Masala"){
    price=220.00;
    return price;
}
else if(foodName=="Butter Naan"){
    price=40.00;
    return price;
}
else if(foodName=="Masala Dosa"){
    price=90.00;
    return price;
}
else if(foodName=="Plain Dosa"){
    price=70.00;
    return price;
}
else if(foodName=="Idli"){
    price=50.00;
    return price;
}
else if(foodName=="Vada"){
    price=45.00;
    return price;
}
else if(foodName=="Puri Bhaji"){
    price=80.00;
    return price;
}
else if(foodName=="Veg Fried Rice"){
    price=150.00;
    return price;
}
else if(foodName=="Chicken Fried Rice"){
    price=180.00;
    return price;
}
else if(foodName=="Egg Fried Rice"){
    price=160.00;
    return price;
}
else if(foodName=="Veg Noodles"){
    price=140.00;
    return price;
}
else if(foodName=="Chicken Noodles"){
    price=170.00;
    return price;
}
else if(foodName=="Paneer Tikka"){
    price=260.00;
    return price;
}
else if(foodName=="Chicken Tikka"){
    price=300.00;
    return price;
}
else if(foodName=="Gobi Manchurian"){
    price=160.00;
    return price;
}
else if(foodName=="Chilli Chicken"){
    price=220.00;
    return price;
}
else if(foodName=="Spring Roll"){
    price=120.00;
    return price;
}
else if(foodName=="Veg Burger"){
    price=110.00;
    return price;
}
else if(foodName=="Chicken Burger"){
    price=150.00;
    return price;
}
else if(foodName=="French Fries"){
    price=100.00;
    return price;
}
else if(foodName=="Pizza Margherita"){
    price=250.00;
    return price;
}
else if(foodName=="Chicken Pizza"){
    price=320.00;
    return price;
}
else if(foodName=="Veg Sandwich"){
    price=90.00;
    return price;
}
else if(foodName=="Grilled Sandwich"){
    price=120.00;
    return price;
}
else if(foodName=="Club Sandwich"){
    price=180.00;
    return price;
}
else if(foodName=="Tomato Soup"){
    price=80.00;
    return price;
}
else if(foodName=="Sweet Corn Soup"){
    price=100.00;
    return price;
}
else if(foodName=="Hot and Sour Soup"){
    price=110.00;
    return price;
}
else if(foodName=="Ice Cream"){
    price=90.00;
    return price;
}
else if(foodName=="Chocolate Cake"){
    price=150.00;
    return price;
}
else if(foodName=="Gulab Jamun"){
    price=70.00;
    return price;
}
else if(foodName=="Rasgulla"){
    price=75.00;
    return price;
}
else if(foodName=="Falooda"){
    price=130.00;
    return price;
}
else if(foodName=="Cold Coffee"){
    price=120.00;
    return price;
}
else if(foodName=="Milkshake"){
    price=140.00;
    return price;
}
else if(foodName=="Lassi"){
    price=80.00;
    return price;
}
else if(foodName=="Tea"){
    price=20.00;
    return price;
}
else if(foodName=="Coffee"){
    price=25.00;
    return price;
}
else if(foodName=="Mojito"){
    price=110.00;
    return price;
}
else if(foodName=="Pasta Alfredo"){
    price=200.00;
    return price;
}
else if(foodName=="Pasta Red Sauce"){
    price=190.00;
    return price;
}
else if(foodName=="Lasagna"){
    price=280.00;
    return price;
}
else if(foodName=="Tandoori Roti"){
    price=30.00;
    return price;
}
else if(foodName=="Jeera Rice"){
    price=130.00;
    return price;
}
else if(foodName=="Curd Rice"){
    price=100.00;
    return price;
}
else if(foodName=="Lemon Rice"){
    price=90.00;
    return price;
}
else if(foodName=="Upma"){
    price=60.00;
    return price;
}
else if(foodName=="Poha"){
    price=50.00;
    return price;
}
else if(foodName=="Pav Bhaji"){
    price=140.00;
    return price;
}
else if(foodName=="Chole Bhature"){
    price=160.00;
    return price;
}
else if(foodName=="Rajma Chawal"){
    price=150.00;
    return price;
}
else if(foodName=="Dal Makhani"){
    price=180.00;
    return price;
}
else{
	System.out.println(foodName+"Not found");
}
return 0.00;
}


public static double search(String foodName,int quantity){
double price=0.00;
if(foodName=="Burger"){
	price=99*quantity;
	return price;
}else if(foodName=="Veg Biriyani"){
price=230*quantity;
return price;
}
else if(foodName=="Veg Biriyani"){
    price=230.00*quantity;
    return price;
}
else if(foodName=="Chicken Biriyani"){
    price=280.00*quantity;
    return price;
}
else if(foodName=="Mutton Biriyani"){
    price=350.00*quantity;
    return price;
}
else if(foodName=="Paneer Butter Masala"){
    price=220.00*quantity;
    return price;
}
else if(foodName=="Butter Naan"){
    price=40.00*quantity;
    return price;
}
else if(foodName=="Masala Dosa"){
    price=90.00*quantity;
    return price;
}
else if(foodName=="Plain Dosa"){
    price=70.00*quantity;
    return price;
}
else if(foodName=="Idli"){
    price=50.00*quantity;
    return price;
}
else if(foodName=="Vada"){
    price=45.00*quantity;
    return price;
}
else if(foodName=="Puri Bhaji"){
    price=80.00*quantity;
    return price;
}
else if(foodName=="Veg Fried Rice"){
    price=150.00*quantity;
    return price;
}
else if(foodName=="Chicken Fried Rice"){
    price=180.00*quantity;
    return price;
}
else if(foodName=="Egg Fried Rice"){
    price=160.00*quantity;
    return price;
}
else if(foodName=="Veg Noodles"){
    price=140.00*quantity;
    return price;
}
else if(foodName=="Chicken Noodles"){
    price=170.00*quantity;
    return price;
}
else if(foodName=="Paneer Tikka"){
    price=260.00*quantity;
    return price;
}
else if(foodName=="Chicken Tikka"){
    price=300.00*quantity;
    return price;
}
else if(foodName=="Gobi Manchurian"){
    price=160.00*quantity;
    return price;
}
else if(foodName=="Chilli Chicken"){
    price=220.00*quantity;
    return price;
}
else if(foodName=="Spring Roll"){
    price=120.00*quantity;
    return price;
}
else if(foodName=="Veg Burger"){
    price=110.00*quantity;
    return price;
}
else if(foodName=="Chicken Burger"){
    price=150.00*quantity;
    return price;
}
else if(foodName=="French Fries"){
    price=100.00*quantity;
    return price;
}
else if(foodName=="Pizza Margherita"){
    price=250.00*quantity;
    return price;
}
else if(foodName=="Chicken Pizza"){
    price=320.00*quantity;
    return price;
}
else if(foodName=="Veg Sandwich"){
    price=90.00*quantity;
    return price;
}
else if(foodName=="Grilled Sandwich"){
    price=120.00*quantity;
    return price;
}
else if(foodName=="Club Sandwich"){
    price=180.00*quantity;
    return price;
}
else if(foodName=="Tomato Soup"){
    price=80.00*quantity;
    return price;
}
else if(foodName=="Sweet Corn Soup"){
    price=100.00*quantity;
    return price;
}
else if(foodName=="Hot and Sour Soup"){
    price=110.00*quantity;
    return price;
}
else if(foodName=="Ice Cream"){
    price=90.00*quantity;
    return price;
}
else if(foodName=="Chocolate Cake"){
    price=150.00*quantity;
    return price;
}
else if(foodName=="Gulab Jamun"){
    price=70.00*quantity;
    return price;
}
else if(foodName=="Rasgulla"){
    price=75.00*quantity;
    return price;
}
else if(foodName=="Falooda"){
    price=130.00*quantity;
    return price;
}
else if(foodName=="Cold Coffee"){
    price=120.00*quantity;
    return price;
}
else if(foodName=="Milkshake"){
    price=140.00*quantity;
    return price;
}
else if(foodName=="Lassi"){
    price=80.00*quantity;
    return price;
}
else if(foodName=="Tea"){
    price=20.00*quantity;
    return price;
}
else if(foodName=="Coffee"){
    price=25.00*quantity;
    return price;
}
else if(foodName=="Mojito"){
    price=110.00*quantity;
    return price;
}
else if(foodName=="Pasta Alfredo"){
    price=200.00*quantity;
    return price;
}
else if(foodName=="Pasta Red Sauce"){
    price=190.00*quantity;
    return price;
}
else if(foodName=="Lasagna"){
    price=280.00*quantity;
    return price;
}
else if(foodName=="Tandoori Roti"){
    price=30.00*quantity;
    return price;
}
else if(foodName=="Jeera Rice"){
    price=130.00*quantity;
    return price;
}
else if(foodName=="Curd Rice"){
    price=100.00*quantity;
    return price;
}
else if(foodName=="Lemon Rice"){
    price=90.00*quantity;
    return price;
}
else if(foodName=="Upma"){
    price=60.00*quantity;
    return price;
}
else if(foodName=="Poha"){
    price=50.00*quantity;
    return price;
}
else if(foodName=="Pav Bhaji"){
    price=140.00*quantity;
    return price;
}
else if(foodName=="Chole Bhature"){
    price=160.00*quantity;
    return price;
}
else if(foodName=="Rajma Chawal"){
    price=150.00*quantity;
    return price;
}
else if(foodName=="Dal Makhani"){
    price=180.00*quantity;
    return price;
}
else{
	System.out.println(foodName+"Not found");
}
return price;
}
}