class FreelancerExecutor {
    public static void main(String[] args) {
        Client c1 = new Client();
        c1.clientId = 1001; c1.companyName = "Alpha Soft"; c1.country = "USA"; c1.projectBudget = 5000.0; c1.isLongTerm = true;
        Freelancer f1 = new Freelancer();
        f1.name = "Arjun"; f1.skill = "Java"; f1.experienceYears = 5; f1.hourlyRate = 50.0; f1.client = c1;
        f1.getFreelancerDetails(); System.out.println("----------------");

        Client c2 = new Client();
        c2.clientId = 1002; c2.companyName = "Web Works"; c2.country = "UK"; c2.projectBudget = 2500.0; c2.isLongTerm = false;
        Freelancer f2 = new Freelancer();
        f2.name = "Sneha"; f2.skill = "Python"; f2.experienceYears = 3; f2.hourlyRate = 40.0; f2.client = c2;
        f2.getFreelancerDetails(); System.out.println("----------------");

        Client c3 = new Client();
        c3.clientId = 1003; c3.companyName = "Data Corp"; c3.country = "India"; c3.projectBudget = 1200.0; c3.isLongTerm = true;
        Freelancer f3 = new Freelancer();
        f3.name = "Rahul"; f3.skill = "SQL"; f3.experienceYears = 4; f3.hourlyRate = 25.0; f3.client = c3;
        f3.getFreelancerDetails(); System.out.println("----------------");

        Client c4 = new Client();
        c4.clientId = 1004; c4.companyName = "Sky Labs"; c4.country = "Canada"; c4.projectBudget = 8000.0; c4.isLongTerm = false;
        Freelancer f4 = new Freelancer();
        f4.name = "Maria"; f4.skill = "DevOps"; f4.experienceYears = 7; f4.hourlyRate = 85.0; f4.client = c4;
        f4.getFreelancerDetails(); System.out.println("----------------");

        Client c5 = new Client();
        c5.clientId = 1005; c5.companyName = "Cloud Inc"; c5.country = "Germany"; c5.projectBudget = 4500.0; c5.isLongTerm = true;
        Freelancer f5 = new Freelancer();
        f5.name = "Chris"; f5.skill = "AWS"; f5.experienceYears = 6; f5.hourlyRate = 60.0; f5.client = c5;
        f5.getFreelancerDetails(); System.out.println("----------------");

        Client c6 = new Client();
        c6.clientId = 1006; c6.companyName = "Blue Sky"; c6.country = "Australia"; c6.projectBudget = 3300.0; c6.isLongTerm = false;
        Freelancer f6 = new Freelancer();
        f6.name = "Anjali"; f6.skill = "React"; f6.experienceYears = 2; f6.hourlyRate = 35.0; f6.client = c6;
        f6.getFreelancerDetails(); System.out.println("----------------");

        Client c7 = new Client();
        c7.clientId = 1007; c7.companyName = "Future IT"; c7.country = "Japan"; c7.projectBudget = 15000.0; c7.isLongTerm = true;
        Freelancer f7 = new Freelancer();
        f7.name = "Kenji"; f7.skill = "AI"; f7.experienceYears = 8; f7.hourlyRate = 120.0; f7.client = c7;
        f7.getFreelancerDetails(); System.out.println("----------------");

        Client c8 = new Client();
        c8.clientId = 1008; c8.companyName = "Z-Tech"; c8.country = "France"; c8.projectBudget = 2100.0; c8.isLongTerm = true;
        Freelancer f8 = new Freelancer();
        f8.name = "Luc"; f8.skill = "Swift"; f8.experienceYears = 4; f8.hourlyRate = 55.0; f8.client = c8;
        f8.getFreelancerDetails(); System.out.println("----------------");

        Client c9 = new Client();
        c9.clientId = 1009; c9.companyName = "Global Net"; c9.country = "Brazil"; c9.projectBudget = 900.0; c9.isLongTerm = false;
        Freelancer f9 = new Freelancer();
        f9.name = "Pedro"; f9.skill = "PHP"; f9.experienceYears = 5; f9.hourlyRate = 22.0; f9.client = c9;
        f9.getFreelancerDetails(); System.out.println("----------------");

        Client c10 = new Client();
        c10.clientId = 1010; c10.companyName = "Desert Dev"; c10.country = "UAE"; c10.projectBudget = 9500.0; c10.isLongTerm = true;
        Freelancer f10 = new Freelancer();
        f10.name = "Zaid"; f10.skill = "Security"; f10.experienceYears = 6; f10.hourlyRate = 90.0; f10.client = c10;
        f10.getFreelancerDetails(); System.out.println("----------------");

        Client c11 = new Client();
        c11.clientId = 1011; c11.companyName = "Nordic"; c11.country = "Norway"; c11.projectBudget = 6700.0; c11.isLongTerm = true;
        Freelancer f11 = new Freelancer();
        f11.name = "Erik"; f11.skill = "Kotlin"; f11.experienceYears = 4; f11.hourlyRate = 70.0; f11.client = c11;
        f11.getFreelancerDetails(); System.out.println("----------------");

        Client c12 = new Client();
        c12.clientId = 1012; c12.companyName = "Dublin"; c12.country = "Ireland"; c12.projectBudget = 3800.0; c12.isLongTerm = false;
        Freelancer f12 = new Freelancer();
        f12.name = "Sean"; f12.skill = "NodeJS"; f12.experienceYears = 3; f12.hourlyRate = 48.0; f12.client = c12;
        f12.getFreelancerDetails(); System.out.println("----------------");

        Client c13 = new Client();
        c13.clientId = 1013; c13.companyName = "Roma Tech"; c13.country = "Italy"; c13.projectBudget = 2900.0; c13.isLongTerm = true;
        Freelancer f13 = new Freelancer();
        f13.name = "Luca"; f13.skill = "HTML"; f13.experienceYears = 2; f13.hourlyRate = 30.0; f13.client = c13;
        f13.getFreelancerDetails(); System.out.println("----------------");

        Client c14 = new Client();
        c14.clientId = 1014; c14.companyName = "Lion City"; c14.country = "Singapore"; c14.projectBudget = 11000.0; c14.isLongTerm = false;
        Freelancer f14 = new Freelancer();
        f14.name = "Lee"; f14.skill = "C++"; f14.experienceYears = 10; f14.hourlyRate = 110.0; f14.client = c14;
        f14.getFreelancerDetails(); System.out.println("----------------");

        Client c15 = new Client();
        c15.clientId = 1015; c15.companyName = "SecureNet"; c15.country = "Israel"; c15.projectBudget = 7200.0; c15.isLongTerm = true;
        Freelancer f15 = new Freelancer();
        f15.name = "Avi"; f15.skill = "Cyber"; f15.experienceYears = 5; f15.hourlyRate = 95.0; f15.client = c15;
        f15.getFreelancerDetails(); System.out.println("----------------");

        Client c16 = new Client();
        c16.clientId = 1016; c16.companyName = "Svenska"; c16.country = "Sweden"; c16.projectBudget = 5500.0; c16.isLongTerm = true;
        Freelancer f16 = new Freelancer();
        f16.name = "Bjorn"; f16.skill = "Unity"; f16.experienceYears = 6; f16.hourlyRate = 75.0; f16.client = c16;
        f16.getFreelancerDetails(); System.out.println("----------------");

        Client c17 = new Client();
        c17.clientId = 1017; c17.companyName = "Silk Road"; c17.country = "China"; c17.projectBudget = 4200.0; c17.isLongTerm = false;
        Freelancer f17 = new Freelancer();
        f17.name = "Wei"; f17.skill = "Go"; f17.experienceYears = 4; f17.hourlyRate = 55.0; f17.client = c17;
        f17.getFreelancerDetails(); System.out.println("----------------");

        Client c18 = new Client();
        c18.clientId = 1018; c18.companyName = "Aztec"; c18.country = "Mexico"; c18.projectBudget = 1800.0; c18.isLongTerm = true;
        Freelancer f18 = new Freelancer();
        f18.name = "Elena"; f18.skill = "UX"; f18.experienceYears = 3; f18.hourlyRate = 42.0; f18.client = c18;
        f18.getFreelancerDetails(); System.out.println("----------------");

        Client c19 = new Client();
        c19.clientId = 1019; c19.companyName = "Steppe"; c19.country = "Russia"; c19.projectBudget = 3100.0; c19.isLongTerm = true;
        Freelancer f19 = new Freelancer();
        f19.name = "Igor"; f19.skill = "R"; f19.experienceYears = 5; f19.hourlyRate = 58.0; f19.client = c19;
        f19.getFreelancerDetails(); System.out.println("----------------");

        Client c20 = new Client();
        c20.clientId = 1020; c20.companyName = "Madrid"; c20.country = "Spain"; c20.projectBudget = 2600.0; c20.isLongTerm = false;
        Freelancer f20 = new Freelancer();
        f20.name = "Carlos"; f20.skill = "Figma"; f20.experienceYears = 2; f20.hourlyRate = 38.0; f20.client = c20;
        f20.getFreelancerDetails(); System.out.println("----------------");

        Client c21 = new Client();
        c21.clientId = 1021; c21.companyName = "Vistula"; c21.country = "Poland"; c21.projectBudget = 8800.0; c21.isLongTerm = true;
        Freelancer f21 = new Freelancer();
        f21.name = "Pavel"; f21.skill = "Hadoop"; f21.experienceYears = 6; f21.hourlyRate = 78.0; f21.client = c21;
        f21.getFreelancerDetails(); System.out.println("----------------");

        Client c22 = new Client();
        c22.clientId = 1022; c22.companyName = "Bosphorus"; c22.country = "Turkey"; c22.projectBudget = 4200.0; c22.isLongTerm = true;
        Freelancer f22 = new Freelancer();
        f22.name = "Emre"; f22.skill = "Flutter"; f22.experienceYears = 3; f22.hourlyRate = 44.0; f22.client = c22;
        f22.getFreelancerDetails(); System.out.println("----------------");

        Client c23 = new Client();
        c23.clientId = 1023; c23.companyName = "Orange"; c23.country = "Netherlands"; c23.projectBudget = 5400.0; c23.isLongTerm = false;
        Freelancer f23 = new Freelancer();
        f23.name = "Hans"; f23.skill = "Ruby"; f23.experienceYears = 4; f23.hourlyRate = 65.0; f23.client = c23;
        f23.getFreelancerDetails(); System.out.println("----------------");

        Client c24 = new Client();
        c24.clientId = 1024; c24.companyName = "Alpine"; c24.country = "Switzerland"; c24.projectBudget = 13000.0; c24.isLongTerm = true;
        Freelancer f24 = new Freelancer();
        f24.name = "Heidi"; f24.skill = "Rust"; f24.experienceYears = 5; f24.hourlyRate = 130.0; f24.client = c24;
        f24.getFreelancerDetails(); System.out.println("----------------");

        Client c25 = new Client();
        c25.clientId = 1025; c25.companyName = "Vienna"; c25.country = "Austria"; c25.projectBudget = 2900.0; c25.isLongTerm = false;
        Freelancer f25 = new Freelancer();
        f25.name = "Klaus"; f25.skill = "Editor"; f25.experienceYears = 4; f25.hourlyRate = 40.0; f25.client = c25;
        f25.getFreelancerDetails(); System.out.println("----------------");

        Client c26 = new Client();
        c26.clientId = 1026; c26.companyName = "Kiwi"; c26.country = "NZ"; c26.projectBudget = 3700.0; c26.isLongTerm = true;
        Freelancer f26 = new Freelancer();
        f26.name = "Liam"; f26.skill = "IoT"; f26.experienceYears = 3; f26.hourlyRate = 55.0; f26.client = c26;
        f26.getFreelancerDetails(); System.out.println("----------------");

        Client c27 = new Client();
        c27.clientId = 1027; c27.companyName = "Seoul Tech"; c27.country = "S.Korea"; c27.projectBudget = 6100.0; c27.isLongTerm = true;
        Freelancer f27 = new Freelancer();
        f27.name = "Min"; f27.skill = "Vue"; f27.experienceYears = 4; f27.hourlyRate = 49.0; f27.client = c27;
        f27.getFreelancerDetails(); System.out.println("----------------");

        Client c28 = new Client();
        c28.clientId = 1028; c28.companyName = "Danish"; c28.country = "Denmark"; c28.projectBudget = 7700.0; c28.isLongTerm = false;
        Freelancer f28 = new Freelancer();
        f28.name = "Lars"; f28.skill = "Django"; f28.experienceYears = 6; f28.hourlyRate = 82.0; f28.client = c28;
        f28.getFreelancerDetails(); System.out.println("----------------");

        Client c29 = new Client();
        c29.clientId = 1029; c29.companyName = "Pure Logic"; c29.country = "Finland"; c29.projectBudget = 4000.0; c29.isLongTerm = true;
        Freelancer f29 = new Freelancer();
        f29.name = "Sami"; f29.skill = "Perl"; f29.experienceYears = 2; f29.hourlyRate = 45.0; f29.client = c29;
        f29.getFreelancerDetails(); System.out.println("----------------");
    }
}