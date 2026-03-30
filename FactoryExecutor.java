class FactoryExecutor {
    public static void main(String[] args) {
        Machine m1 = new Machine();
        m1.machineId = 501; m1.machineType = "Lathe"; m1.modelName = "LX-200"; m1.powerRating = 15.5; m1.isAutomatic = true;
        Factory f1 = new Factory();
        f1.factoryName = "Precision Industries"; f1.location = "Peenya"; f1.totalEmployees = 150; f1.areaSqFt = 5000.0; f1.machine = m1;
        f1.getFactoryDetails(); System.out.println("----------------");

        Machine m2 = new Machine();
        m2.machineId = 502; m2.machineType = "Drill Press"; m2.modelName = "DP-50"; m2.powerRating = 5.0; m2.isAutomatic = false;
        Factory f2 = new Factory();
        f2.factoryName = "Steel Works"; f2.location = "Whitefield"; f2.totalEmployees = 80; f2.areaSqFt = 3000.0; f2.machine = m2;
        f2.getFactoryDetails(); System.out.println("----------------");

        Machine m3 = new Machine();
        m3.machineId = 503; m3.machineType = "CNC Router"; m3.modelName = "CR-Alpha"; m3.powerRating = 22.0; m3.isAutomatic = true;
        Factory f3 = new Factory();
        f3.factoryName = "Modern Wood"; f3.location = "Electronic City"; f3.totalEmployees = 200; f3.areaSqFt = 12000.0; f3.machine = m3;
        f3.getFactoryDetails(); System.out.println("----------------");

        Machine m4 = new Machine();
        m4.machineId = 504; m4.machineType = "Milling"; m4.modelName = "Mill-X"; m4.powerRating = 18.2; m4.isAutomatic = true;
        Factory f4 = new Factory();
        f4.factoryName = "Iron Hub"; f4.location = "Mysore Road"; f4.totalEmployees = 120; f4.areaSqFt = 4500.0; f4.machine = m4;
        f4.getFactoryDetails(); System.out.println("----------------");

        Machine m5 = new Machine();
        m5.machineId = 505; m5.machineType = "Grinder"; m5.modelName = "G-99"; m5.powerRating = 3.5; m5.isAutomatic = false;
        Factory f5 = new Factory();
        f5.factoryName = "Sharp Tools"; f5.location = "Hoskote"; f5.totalEmployees = 45; f5.areaSqFt = 2000.0; f5.machine = m5;
        f5.getFactoryDetails(); System.out.println("----------------");

        Machine m6 = new Machine();
        m6.machineId = 506; m6.machineType = "3D Printer"; m6.modelName = "Proto-3"; m6.powerRating = 1.2; m6.isAutomatic = true;
        Factory f6 = new Factory();
        f6.factoryName = "Rapid Labs"; f6.location = "Koramangala"; f6.totalEmployees = 25; f6.areaSqFt = 1500.0; f6.machine = m6;
        f6.getFactoryDetails(); System.out.println("----------------");

        Machine m7 = new Machine();
        m7.machineId = 507; m7.machineType = "Laser Cutter"; m7.modelName = "Lase-900"; m7.powerRating = 45.0; m7.isAutomatic = true;
        Factory f7 = new Factory();
        f7.factoryName = "Beam Tech"; f7.location = "Hebbal"; f7.totalEmployees = 60; f7.areaSqFt = 4000.0; f7.machine = m7;
        f7.getFactoryDetails(); System.out.println("----------------");

        Machine m8 = new Machine();
        m8.machineId = 508; m8.machineType = "Injection Mold"; m8.modelName = "Plas-500"; m8.powerRating = 30.0; m8.isAutomatic = true;
        Factory f8 = new Factory();
        f8.factoryName = "Polymer Plus"; f8.location = "Jigani"; f8.totalEmployees = 300; f8.areaSqFt = 25000.0; f8.machine = m8;
        f8.getFactoryDetails(); System.out.println("----------------");

        Machine m9 = new Machine();
        m9.machineId = 509; m9.machineType = "Stamping"; m9.modelName = "Stamp-it"; m9.powerRating = 10.0; m9.isAutomatic = false;
        Factory f9 = new Factory();
        f9.factoryName = "Metal Press"; f9.location = "Bommasandra"; f9.totalEmployees = 110; f9.areaSqFt = 6000.0; f9.machine = m9;
        f9.getFactoryDetails(); System.out.println("----------------");

        Machine m10 = new Machine();
        m10.machineId = 510; m10.machineType = "Conveyor"; m10.modelName = "Belt-X1"; m10.powerRating = 8.8; m10.isAutomatic = true;
        Factory f10 = new Factory();
        f10.factoryName = "Logistics Hub"; f10.location = "Doddaballapur"; f10.totalEmployees = 400; f10.areaSqFt = 50000.0; f10.machine = m10;
        f10.getFactoryDetails(); System.out.println("----------------");

        Machine m11 = new Machine();
        m11.machineId = 511; m11.machineType = "Welding Robot"; m11.modelName = "WeldBot"; m11.powerRating = 12.5; m11.isAutomatic = true;
        Factory f11 = new Factory();
        f11.factoryName = "Auto Parts"; f11.location = "Bidadi"; f11.totalEmployees = 500; f11.areaSqFt = 75000.0; f11.machine = m11;
        f11.getFactoryDetails(); System.out.println("----------------");

        Machine m12 = new Machine();
        m12.machineId = 512; m12.machineType = "Bender"; m12.modelName = "Pipe-Max"; m12.powerRating = 7.2; m12.isAutomatic = false;
        Factory f12 = new Factory();
        f12.factoryName = "Tubular Systems"; f12.location = "Nelamangala"; f12.totalEmployees = 90; f12.areaSqFt = 5500.0; f12.machine = m12;
        f12.getFactoryDetails(); System.out.println("----------------");

        Machine m13 = new Machine();
        m13.machineId = 513; m13.machineType = "Compressor"; m13.modelName = "Air-60"; m13.powerRating = 20.0; m13.isAutomatic = true;
        Factory f13 = new Factory();
        f13.factoryName = "Pneumatics Ltd"; f13.location = "Yelahanka"; f13.totalEmployees = 70; f13.areaSqFt = 3500.0; f13.machine = m13;
        f13.getFactoryDetails(); System.out.println("----------------");

        Machine m14 = new Machine();
        m14.machineId = 514; m14.machineType = "Packaging"; m14.modelName = "Wrap-77"; m14.powerRating = 4.4; m14.isAutomatic = true;
        Factory f14 = new Factory();
        f14.factoryName = "Quick Pack"; f14.location = "Banashankari"; f14.totalEmployees = 130; f14.areaSqFt = 8000.0; f14.machine = m14;
        f14.getFactoryDetails(); System.out.println("----------------");

        Machine m15 = new Machine();
        m15.machineId = 515; m15.machineType = "Hydraulic Press"; m15.modelName = "HP-1000"; m15.powerRating = 100.0; m15.isAutomatic = true;
        Factory f15 = new Factory();
        f15.factoryName = "Heavy Forge"; f15.location = "Bannerghatta"; f15.totalEmployees = 350; f15.areaSqFt = 45000.0; f15.machine = m15;
        f15.getFactoryDetails(); System.out.println("----------------");

        Machine m16 = new Machine();
        m16.machineId = 516; m16.machineType = "Sander"; m16.modelName = "Smooth-it"; m16.powerRating = 2.5; m16.isAutomatic = false;
        Factory f16 = new Factory();
        f16.factoryName = "Fine Furniture"; f16.location = "Rajajinagar"; f16.totalEmployees = 55; f16.areaSqFt = 2800.0; f16.machine = m16;
        f16.getFactoryDetails(); System.out.println("----------------");

        Machine m17 = new Machine();
        m17.machineId = 517; m17.machineType = "Extruder"; m17.modelName = "EX-Tube"; m17.powerRating = 40.5; m17.isAutomatic = true;
        Factory f17 = new Factory();
        f17.factoryName = "Plastic Pipes"; f17.location = "Kamaksipalya"; f17.totalEmployees = 140; f17.areaSqFt = 10000.0; f17.machine = m17;
        f17.getFactoryDetails(); System.out.println("----------------");

        Machine m18 = new Machine();
        m18.machineId = 518; m18.machineType = "Assembler"; m18.modelName = "AS-10"; m18.powerRating = 9.0; m18.isAutomatic = true;
        Factory f18 = new Factory();
        f18.factoryName = "Gadget Core"; f18.location = "Indiranagar"; f18.totalEmployees = 100; f18.areaSqFt = 6500.0; f18.machine = m18;
        f18.getFactoryDetails(); System.out.println("----------------");

        Machine m19 = new Machine();
        m19.machineId = 519; m19.machineType = "Shredder"; m19.modelName = "Destroyer"; m19.powerRating = 12.0; m19.isAutomatic = true;
        Factory f19 = new Factory();
        f19.factoryName = "Recycle Pro"; f19.location = "Kengeri"; f19.totalEmployees = 40; f19.areaSqFt = 9000.0; f19.machine = m19;
        f19.getFactoryDetails(); System.out.println("----------------");

        Machine m20 = new Machine();
        m20.machineId = 520; m20.machineType = "Coater"; m20.modelName = "Paint-Jet"; m20.powerRating = 6.8; m20.isAutomatic = true;
        Factory f20 = new Factory();
        f20.factoryName = "Color Coats"; f20.location = "Malleshwaram"; f20.totalEmployees = 85; f20.areaSqFt = 4800.0; f20.machine = m20;
        f20.getFactoryDetails(); System.out.println("----------------");

        Machine m21 = new Machine();
        m21.machineId = 521; m21.machineType = "Polisher"; m21.modelName = "Shiny-V"; m21.powerRating = 3.2; m21.isAutomatic = false;
        Factory f21 = new Factory();
        f21.factoryName = "Gem Cutters"; f21.location = "Basavanagudi"; f21.totalEmployees = 30; f21.areaSqFt = 1200.0; f21.machine = m21;
        f21.getFactoryDetails(); System.out.println("----------------");

        Machine m22 = new Machine();
        m22.machineId = 522; m22.machineType = "Slitter"; m22.modelName = "S-Cutter"; m22.powerRating = 11.5; m22.isAutomatic = true;
        Factory f22 = new Factory();
        f22.factoryName = "Paper Mill"; f22.location = "Chikkaballapur"; f22.totalEmployees = 210; f22.areaSqFt = 18000.0; f22.machine = m22;
        f22.getFactoryDetails(); System.out.println("----------------");

        Machine m23 = new Machine();
        m23.machineId = 523; m23.machineType = "Oven"; m23.modelName = "Heat-2000"; m23.powerRating = 55.0; m23.isAutomatic = true;
        Factory f23 = new Factory();
        f23.factoryName = "Glass Fusion"; f23.location = "Malur"; f23.totalEmployees = 160; f23.areaSqFt = 13000.0; f23.machine = m23;
        f23.getFactoryDetails(); System.out.println("----------------");

        Machine m24 = new Machine();
        m24.machineId = 524; m24.machineType = "Chiller"; m24.modelName = "Ice-Box"; m24.powerRating = 28.0; m24.isAutomatic = true;
        Factory f24 = new Factory();
        f24.factoryName = "Frozen Foods"; f24.location = "Yeshwanthpur"; f24.totalEmployees = 180; f24.areaSqFt = 11000.0; f24.machine = m24;
        f24.getFactoryDetails(); System.out.println("----------------");

        Machine m25 = new Machine();
        m25.machineId = 525; m25.machineType = "Sealer"; m25.modelName = "Airtight-1"; m25.powerRating = 4.0; m25.isAutomatic = true;
        Factory f25 = new Factory();
        f25.factoryName = "Pharma Pack"; f25.location = "Kumbalgodu"; f25.totalEmployees = 220; f25.areaSqFt = 14000.0; f25.machine = m25;
        f25.getFactoryDetails(); System.out.println("----------------");

        Machine m26 = new Machine();
        m26.machineId = 526; m26.machineType = "Mixer"; m26.modelName = "Blend-Big"; m26.powerRating = 35.0; m26.isAutomatic = true;
        Factory f26 = new Factory();
        f26.factoryName = "Concrete Works"; f26.location = "Sarjapur"; f26.totalEmployees = 75; f26.areaSqFt = 20000.0; f26.machine = m26;
        f26.getFactoryDetails(); System.out.println("----------------");

        Machine m27 = new Machine();
        m27.machineId = 527; m27.machineType = "Spinner"; m27.modelName = "Tex-Spin"; m27.powerRating = 14.8; m27.isAutomatic = true;
        Factory f27 = new Factory();
        f27.factoryName = "City Textiles"; f27.location = "Cottonpet"; f27.totalEmployees = 250; f27.areaSqFt = 17000.0; f27.machine = m27;
        f27.getFactoryDetails(); System.out.println("----------------");

        Machine m28 = new Machine();
        m28.machineId = 528; m28.machineType = "Saw"; m28.modelName = "Rip-Saw"; m28.powerRating = 9.5; m28.isAutomatic = false;
        Factory f28 = new Factory();
        f28.factoryName = "Timber Yard"; f28.location = "Varthur"; f28.totalEmployees = 35; f28.areaSqFt = 4200.0; f28.machine = m28;
        f28.getFactoryDetails(); System.out.println("----------------");

        Machine m29 = new Machine();
        m29.machineId = 529; m29.machineType = "Forklift"; m29.modelName = "Lift-L"; m29.powerRating = 10.2; m29.isAutomatic = false;
        Factory f29 = new Factory();
        f29.factoryName = "Store House"; f29.location = "Kadugodi"; f29.totalEmployees = 50; f29.areaSqFt = 15000.0; f29.machine = m29;
        f29.getFactoryDetails(); System.out.println("----------------");
    }
}