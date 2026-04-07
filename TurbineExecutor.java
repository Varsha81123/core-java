class TurbineExecutor{

    public static void main(String[] args) {

        Turbine turbine = new Turbine();

        turbine.addTurbine("Steam Turbine");
        turbine.addTurbine("Gas Turbine");
        turbine.addTurbine("Wind Turbine");
        turbine.addTurbine("Hydraulic Turbine");
        turbine.addTurbine("Pelton Turbine");
        turbine.addTurbine("Francis Turbine");
        turbine.addTurbine("Kaplan Turbine");
        turbine.addTurbine("Impulse Turbine");
        turbine.addTurbine("Reaction Turbine");
        turbine.addTurbine("Micro Turbine");

        System.out.println("----------------");
        turbine.getTurbines();

        System.out.println("----------------");
        String name = turbine.getTurbineByName("Wind Turbine");
        System.out.println(name + " is available");

        System.out.println("----------------");
        boolean updated = turbine.updateTurbine("Wind Turbine", "Offshore Wind Turbine");
        System.out.println(updated);
        turbine.getTurbines();

        System.out.println("----------------");
        boolean deleted = turbine.deleteTurbine("Offshore Wind Turbine");
        System.out.println(deleted);

        System.out.println("----------------");
        turbine.getTurbines();
    }
}