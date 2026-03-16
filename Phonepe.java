class Phonepe {

 public static double searchInsurancePremium(String insuranceName) {
 System.out.println("searchInsurancePremium invoked");

    if (insuranceName.equals("HDFC Ergo"))
       return 8999.50;
    else if (insuranceName.equals("Star"))
       return 7999.00;
    else if (insuranceName.equals("Icici Lombard"))
       return 6999.00;
    else if (insuranceName.equals("Aqua"))
       return 9999.00;
    else if (insuranceName.equals("Jeevan"))
       return 5999.80;
    else {
       System.out.println("Insurance not found");
         return 0.0;
        }
    }
}