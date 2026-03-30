class DoorExecutor {
    public static void main(String[] args) {
        Lock lock1 = new Lock();
        lock1.lockId = 201; lock1.material = "Steel"; lock1.keyType = "Manual"; lock1.price = 450.0; lock1.isSmartLock = false;
        Door door1 = new Door();
        door1.doorMaterial = "Teak"; door1.height = 7.0; door1.width = 3.0; door1.color = "Brown"; door1.lock = lock1;
        door1.getDoorDetails(); System.out.println("----------------");

        Lock lock2 = new Lock();
        lock2.lockId = 202; lock2.material = "Brass"; lock2.keyType = "Digital"; lock2.price = 2800.0; lock2.isSmartLock = true;
        Door door2 = new Door();
        door2.doorMaterial = "Oak"; door2.height = 7.1; door2.width = 3.1; door2.color = "Beige"; door2.lock = lock2;
        door2.getDoorDetails(); System.out.println("----------------");

        Lock lock3 = new Lock();
        lock3.lockId = 203; lock3.material = "Iron"; lock3.keyType = "Manual"; lock3.price = 350.0; lock3.isSmartLock = false;
        Door door3 = new Door();
        door3.doorMaterial = "Metal"; door3.height = 8.0; door3.width = 4.0; door3.color = "Grey"; door3.lock = lock3;
        door3.getDoorDetails(); System.out.println("----------------");

        Lock lock4 = new Lock();
        lock4.lockId = 204; lock4.material = "Zinc"; lock4.keyType = "Biometric"; lock4.price = 5500.0; lock4.isSmartLock = true;
        Door door4 = new Door();
        door4.doorMaterial = "Glass"; door4.height = 6.8; door4.width = 3.5; door4.color = "Clear"; door4.lock = lock4;
        door4.getDoorDetails(); System.out.println("----------------");

        Lock lock5 = new Lock();
        lock5.lockId = 205; lock5.material = "Chrome"; lock5.keyType = "Card"; lock5.price = 1600.0; lock5.isSmartLock = true;
        Door door5 = new Door();
        door5.doorMaterial = "Plywood"; door5.height = 6.5; door5.width = 2.8; door5.color = "White"; door5.lock = lock5;
        door5.getDoorDetails(); System.out.println("----------------");

        Lock lock6 = new Lock();
        lock6.lockId = 206; lock6.material = "Copper"; lock6.keyType = "Manual"; lock6.price = 850.0; lock6.isSmartLock = false;
        Door door6 = new Door();
        door6.doorMaterial = "Rosewood"; door6.height = 7.5; door6.width = 3.2; door6.color = "Red"; door6.lock = lock6;
        door6.getDoorDetails(); System.out.println("----------------");

        Lock lock7 = new Lock();
        lock7.lockId = 207; lock7.material = "Nickel"; lock7.keyType = "Digital"; lock7.price = 3100.0; lock7.isSmartLock = true;
        Door door7 = new Door();
        door7.doorMaterial = "Aluminum"; door7.height = 6.9; door7.width = 2.9; door7.color = "Silver"; door7.lock = lock7;
        door7.getDoorDetails(); System.out.println("----------------");

        Lock lock8 = new Lock();
        lock8.lockId = 208; lock8.material = "Titanium"; lock8.keyType = "FaceID"; lock8.price = 15000.0; lock8.isSmartLock = true;
        Door door8 = new Door();
        door8.doorMaterial = "Mahogany"; door8.height = 7.8; door8.width = 3.8; door8.color = "Maroon"; door8.lock = lock8;
        door8.getDoorDetails(); System.out.println("----------------");

        Lock lock9 = new Lock();
        lock9.lockId = 209; lock9.material = "Alloy"; lock9.keyType = "Manual"; lock9.price = 400.0; lock9.isSmartLock = false;
        Door door9 = new Door();
        door9.doorMaterial = "PVC"; door9.height = 6.1; door9.width = 2.5; door9.color = "Blue"; door9.lock = lock9;
        door9.getDoorDetails(); System.out.println("----------------");

        Lock lock10 = new Lock();
        lock10.lockId = 210; lock10.material = "Bronze"; lock10.keyType = "Keypad"; lock10.price = 2300.0; lock10.isSmartLock = true;
        Door door10 = new Door();
        door10.doorMaterial = "Pine"; door10.height = 7.2; door10.width = 3.0; door10.color = "Yellow"; door10.lock = lock10;
        door10.getDoorDetails(); System.out.println("----------------");

        Lock lock11 = new Lock();
        lock11.lockId = 211; lock11.material = "SteelX"; lock11.keyType = "Manual"; lock11.price = 600.0; lock11.isSmartLock = false;
        Door door11 = new Door();
        door11.doorMaterial = "Maple"; door11.height = 7.3; door11.width = 3.3; door11.color = "Tan"; door11.lock = lock11;
        door11.getDoorDetails(); System.out.println("----------------");

        Lock lock12 = new Lock();
        lock12.lockId = 212; lock12.material = "Satin"; lock12.keyType = "App"; lock12.price = 4200.0; lock12.isSmartLock = true;
        Door door12 = new Door();
        door12.doorMaterial = "Fiber"; door12.height = 7.4; door12.width = 3.4; door12.color = "Black"; door12.lock = lock12;
        door12.getDoorDetails(); System.out.println("----------------");

        Lock lock13 = new Lock();
        lock13.lockId = 213; lock13.material = "Mild"; lock13.keyType = "Manual"; lock13.price = 420.0; lock13.isSmartLock = false;
        Door door13 = new Door();
        door13.doorMaterial = "Bamboo"; door13.height = 6.6; door13.width = 2.7; door13.color = "Green"; door13.lock = lock13;
        door13.getDoorDetails(); System.out.println("----------------");

        Lock lock14 = new Lock();
        lock14.lockId = 214; lock14.material = "Poly"; lock14.keyType = "Manual"; lock14.price = 180.0; lock14.isSmartLock = false;
        Door door14 = new Door();
        door14.doorMaterial = "UPVC"; door14.height = 6.4; door14.width = 2.6; door14.color = "Cream"; door14.lock = lock14;
        door14.getDoorDetails(); System.out.println("----------------");

        Lock lock15 = new Lock();
        lock15.lockId = 215; lock15.material = "Antique"; lock15.keyType = "Manual"; lock15.price = 1200.0; lock15.isSmartLock = false;
        Door door15 = new Door();
        door15.doorMaterial = "Walnut"; door15.height = 7.6; door15.width = 3.6; door15.color = "Dark"; door15.lock = lock15;
        door15.getDoorDetails(); System.out.println("----------------");

        Lock lock16 = new Lock();
        lock16.lockId = 216; lock16.material = "Gold"; lock16.keyType = "Voice"; lock16.price = 22000.0; lock16.isSmartLock = true;
        Door door16 = new Door();
        door16.doorMaterial = "Cherry"; door16.height = 8.2; door16.width = 4.2; door16.color = "Gold"; door16.lock = lock16;
        door16.getDoorDetails(); System.out.println("----------------");

        Lock lock17 = new Lock();
        lock17.lockId = 217; lock17.material = "Heavy"; lock17.keyType = "Double"; lock17.price = 990.0; lock17.isSmartLock = false;
        Door door17 = new Door();
        door17.doorMaterial = "Iron"; door17.height = 9.2; door17.width = 5.2; door17.color = "Rust"; door17.lock = lock17;
        door17.getDoorDetails(); System.out.println("----------------");

        Lock lock18 = new Lock();
        lock18.lockId = 218; lock18.material = "Silver"; lock18.keyType = "Digital"; lock18.price = 3900.0; lock18.isSmartLock = true;
        Door door18 = new Door();
        door18.doorMaterial = "Cedar"; door18.height = 7.7; door18.width = 3.7; door18.color = "Pink"; door18.lock = lock18;
        door18.getDoorDetails(); System.out.println("----------------");

        Lock lock19 = new Lock();
        lock19.lockId = 219; lock19.material = "Carbon"; lock19.keyType = "NFC"; lock19.price = 7500.0; lock19.isSmartLock = true;
        Door door19 = new Door();
        door19.doorMaterial = "Comp"; door19.height = 7.15; door19.width = 3.15; door19.color = "Ash"; door19.lock = lock19;
        door19.getDoorDetails(); System.out.println("----------------");

        Lock lock20 = new Lock();
        lock20.lockId = 220; lock20.material = "Mag"; lock20.keyType = "Manual"; lock20.price = 1900.0; lock20.isSmartLock = false;
        Door door20 = new Door();
        door20.doorMaterial = "Birch"; door20.height = 6.95; door20.width = 2.95; door20.color = "Grey"; door20.lock = lock20;
        door20.getDoorDetails(); System.out.println("----------------");

        Lock lock21 = new Lock();
        lock21.lockId = 221; lock21.material = "Plat"; lock21.keyType = "Digital"; lock21.price = 8000.0; lock21.isSmartLock = true;
        Door door21 = new Door();
        door21.doorMaterial = "Teak2"; door21.height = 7.05; door21.width = 3.05; door21.color = "LightBrown"; door21.lock = lock21;
        door21.getDoorDetails(); System.out.println("----------------");

        Lock lock22 = new Lock();
        lock22.lockId = 222; lock22.material = "Forged"; lock22.keyType = "Manual"; lock22.price = 550.0; lock22.isSmartLock = false;
        Door door22 = new Door();
        door22.doorMaterial = "Ebony"; door22.height = 7.9; door22.width = 3.9; door22.color = "PitchBlack"; door22.lock = lock22;
        door22.getDoorDetails(); System.out.println("----------------");

        Lock lock23 = new Lock();
        lock23.lockId = 223; lock23.material = "Resin"; lock23.keyType = "Card"; lock23.price = 1150.0; lock23.isSmartLock = true;
        Door door23 = new Door();
        door23.doorMaterial = "Cedar2"; door23.height = 6.3; door23.width = 2.3; door23.color = "Peach"; door23.lock = lock23;
        door23.getDoorDetails(); System.out.println("----------------");

        Lock lock24 = new Lock();
        lock24.lockId = 224; lock24.material = "Cobalt"; lock24.keyType = "Biometric"; lock24.price = 6200.0; lock24.isSmartLock = true;
        Door door24 = new Door();
        door24.doorMaterial = "Granite"; door24.height = 8.1; door24.width = 4.1; door24.color = "Speckled"; door24.lock = lock24;
        door24.getDoorDetails(); System.out.println("----------------");

        Lock lock25 = new Lock();
        lock25.lockId = 225; lock25.material = "Stone"; lock25.keyType = "Manual"; lock25.price = 220.0; lock25.isSmartLock = false;
        Door door25 = new Door();
        door25.doorMaterial = "StoneDoor"; door25.height = 9.5; door25.width = 4.5; door25.color = "Sand"; door25.lock = lock25;
        door25.getDoorDetails(); System.out.println("----------------");

        Lock lock26 = new Lock();
        lock26.lockId = 226; lock26.material = "Pewter"; lock26.keyType = "Manual"; lock26.price = 770.0; lock26.isSmartLock = false;
        Door door26 = new Door();
        door26.doorMaterial = "Ashwood"; door26.height = 7.02; door26.width = 3.02; door26.color = "Pale"; door26.lock = lock26;
        door26.getDoorDetails(); System.out.println("----------------");

        Lock lock27 = new Lock();
        lock27.lockId = 227; lock27.material = "Manganese"; lock27.keyType = "Digital"; lock27.price = 4600.0; lock27.isSmartLock = true;
        Door door27 = new Door();
        door27.doorMaterial = "Laminate"; door27.height = 6.99; door27.width = 2.99; door27.color = "Pattern"; door27.lock = lock27;
        door27.getDoorDetails(); System.out.println("----------------");

        Lock lock28 = new Lock();
        lock28.lockId = 228; lock28.material = "GlassLock"; lock28.keyType = "Remote"; lock28.price = 5800.0; lock28.isSmartLock = true;
        Door door28 = new Door();
        door28.doorMaterial = "FrostGlass"; door28.height = 6.75; door28.width = 3.25; door28.color = "Opaque"; door28.lock = lock28;
        door28.getDoorDetails(); System.out.println("----------------");

        Lock lock29 = new Lock();
        lock29.lockId = 229; lock29.material = "WoodLock"; lock29.keyType = "Manual"; lock29.price = 150.0; lock29.isSmartLock = false;
        Door door29 = new Door();
        door29.doorMaterial = "MDF"; door29.height = 6.25; door29.width = 2.25; door29.color = "Natural"; door29.lock = lock29;
        door29.getDoorDetails(); System.out.println("----------------");
    }
}