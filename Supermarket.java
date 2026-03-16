class Supermarket {

    public static String[] searchBrandByProduct(String productName) {

        if(productName.equals("Biscuit")){
            String brands[] = {"Oreo","Good Day","Marie Gold","Hide & Seek","Bourbon",
                               "50-50","Tiger","Milk Bikis","Dark Fantasy","Treat"};
            return brands;
        }

        if(productName.equals("Shampoo")){
            String brands[] = {"Clinic Plus","Head & Shoulders","Sunsilk","Pantene",
                               "Dove","Tresemme","Loreal","Himalaya","Chik","Meera"};
            return brands;
        }

        if(productName.equals("Soap")){
            String brands[] = {"Lux","Dove","Pears","Lifebuoy","Cinthol",
                               "Dettol","Medimix","Santoor","Mysore Sandal","Fiama"};
            return brands;
        }

        if(productName.equals("Toothpaste")){
            String brands[] = {"Colgate","Pepsodent","Closeup","Sensodyne","Meswak",
                               "Dabur Red","Oral B","Vicco","Promise","Anchor"};
            return brands;
        }

        if(productName.equals("Chocolate")){
            String brands[] = {"Dairy Milk","KitKat","5 Star","Perk","Munch",
                               "Snickers","Mars","Milkybar","Bounty","Ferrero"};
            return brands;
        }

        
        if(productName.equals("Rice")){
            String brands[] = {"India Gate","Daawat","Fortune","Kohinoor","Aashirvaad"};
            return brands;
        }

        if(productName.equals("Oil")){
            String brands[] = {"Fortune","Saffola","Dhara","Sunpure","Gold Winner"};
            return brands;
        }

        if(productName.equals("Salt")){
            String brands[] = {"Tata Salt","Aashirvaad","Catch","Captain Cook","Annapurna"};
            return brands;
        }

        if(productName.equals("Milk")){
            String brands[] = {"Nandini","Amul","Heritage","Mother Dairy","Arokya"};
            return brands;
        }

        if(productName.equals("Tea")){
            String brands[] = {"Tata Tea","Red Label","3 Roses","Brooke Bond","Society"};
            return brands;
        }

        
    }

    public static void main(String[] args) {

        String products[] = {
            "Biscuit","Shampoo","Soap","Toothpaste","Chocolate",
            "Rice","Oil","Salt","Milk","Tea"
            // Add up to 150 product names here
        };

        for(int i=0; i<products.length; i++){
            String brands[] = searchBrandByProduct(products[i]);

            if(brands != null){
                System.out.println("Brands for " + products[i] + " :");
                for(String brand : brands){
                    System.out.println(brand);
                }
                System.out.println("---------------------------");
            }
        }
    }
}