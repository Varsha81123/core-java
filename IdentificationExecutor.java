class IdentificationExecutor {
    public static void main(String[] args) {
        GovernmentIdentification i1 = new GovernmentIdentification();
        i1.cardId = 9001; i1.cardType = "Aadhaar"; i1.issueDate = "12-Jan-2015"; i1.issuingAuthority = "UIDAI"; i1.isActive = true;
        Person p1 = new Person();
        p1.name = "Abhishek"; p1.age = 25; p1.gender = "Male"; p1.bloodGroup = "O+"; p1.idCard = i1;
        p1.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i2 = new GovernmentIdentification();
        i2.cardId = 9002; i2.cardType = "PAN"; i2.issueDate = "05-Mar-2018"; i2.issuingAuthority = "IncomeTax"; i2.isActive = true;
        Person p2 = new Person();
        p2.name = "Bhavana"; p2.age = 22; p2.gender = "Female"; p2.bloodGroup = "A+"; p2.idCard = i2;
        p2.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i3 = new GovernmentIdentification();
        i3.cardId = 9003; i3.cardType = "Passport"; i3.issueDate = "22-Jul-2020"; i3.issuingAuthority = "MinistryExt"; i3.isActive = true;
        Person p3 = new Person();
        p3.name = "Chetan"; p3.age = 30; p3.gender = "Male"; p3.bloodGroup = "B-"; p3.idCard = i3;
        p3.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i4 = new GovernmentIdentification();
        i4.cardId = 9004; i4.cardType = "VoterID"; i4.issueDate = "10-Oct-2012"; i4.issuingAuthority = "ElectionComm"; i4.isActive = true;
        Person p4 = new Person();
        p4.name = "Deepa"; p4.age = 35; p4.gender = "Female"; p4.bloodGroup = "AB+"; p4.idCard = i4;
        p4.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i5 = new GovernmentIdentification();
        i5.cardId = 9005; i5.cardType = "DL"; i5.issueDate = "15-Aug-2019"; i5.issuingAuthority = "RTO"; i5.isActive = false;
        Person p5 = new Person();
        p5.name = "Eshwar"; p5.age = 28; p5.gender = "Male"; p5.bloodGroup = "O-"; p5.idCard = i5;
        p5.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i6 = new GovernmentIdentification();
        i6.cardId = 9006; i6.cardType = "SSN"; i6.issueDate = "01-Jan-2021"; i6.issuingAuthority = "GovtOfUSA"; i6.isActive = true;
        Person p6 = new Person();
        p6.name = "Farhan"; p6.age = 40; p6.gender = "Male"; p6.bloodGroup = "A-"; p6.idCard = i6;
        p6.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i7 = new GovernmentIdentification();
        i7.cardId = 9007; i7.cardType = "Aadhaar"; i7.issueDate = "11-Nov-2016"; i7.issuingAuthority = "UIDAI"; i7.isActive = true;
        Person p7 = new Person();
        p7.name = "Gouri"; p7.age = 21; p7.gender = "Female"; p7.bloodGroup = "B+"; p7.idCard = i7;
        p7.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i8 = new GovernmentIdentification();
        i8.cardId = 9008; i8.cardType = "PAN"; i8.issueDate = "09-Sep-2017"; i8.issuingAuthority = "IncomeTax"; i8.isActive = true;
        Person p8 = new Person();
        p8.name = "Harish"; p8.age = 33; p8.gender = "Male"; p8.bloodGroup = "O+"; p8.idCard = i8;
        p8.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i9 = new GovernmentIdentification();
        i9.cardId = 9009; i9.cardType = "Passport"; i9.issueDate = "04-Feb-2022"; i9.issuingAuthority = "PassportSeva"; i9.isActive = true;
        Person p9 = new Person();
        p9.name = "Indira"; p9.age = 55; p9.gender = "Female"; p9.bloodGroup = "A+"; p9.idCard = i9;
        p9.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i10 = new GovernmentIdentification();
        i10.cardId = 9010; i10.cardType = "Aadhaar"; i10.issueDate = "25-Dec-2014"; i10.issuingAuthority = "UIDAI"; i10.isActive = true;
        Person p10 = new Person();
        p10.name = "Jatin"; p10.age = 29; p10.gender = "Male"; p10.bloodGroup = "B-"; p10.idCard = i10;
        p10.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i11 = new GovernmentIdentification();
        i11.cardId = 9011; i11.cardType = "VoterID"; i11.issueDate = "30-Apr-2010"; i11.issuingAuthority = "ElectionComm"; i11.isActive = true;
        Person p11 = new Person();
        p11.name = "Kavya"; p11.age = 31; p11.gender = "Female"; p11.bloodGroup = "AB-"; p11.idCard = i11;
        p11.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i12 = new GovernmentIdentification();
        i12.cardId = 9012; i12.cardType = "DL"; i12.issueDate = "14-May-2015"; i12.issuingAuthority = "KA-RTO"; i12.isActive = true;
        Person p12 = new Person();
        p12.name = "Lokesh"; p12.age = 27; p12.gender = "Male"; p12.bloodGroup = "O+"; p12.idCard = i12;
        p12.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i13 = new GovernmentIdentification();
        i13.cardId = 9013; i13.cardType = "Passport"; i13.issueDate = "19-Jun-2011"; i13.issuingAuthority = "IndianGovt"; i13.isActive = false;
        Person p13 = new Person();
        p13.name = "Manoj"; p13.age = 45; p13.gender = "Male"; p13.bloodGroup = "A+"; p13.idCard = i13;
        p13.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i14 = new GovernmentIdentification();
        i14.cardId = 9014; i14.cardType = "Aadhaar"; i14.issueDate = "08-Aug-2013"; i14.issuingAuthority = "UIDAI"; i14.isActive = true;
        Person p14 = new Person();
        p14.name = "Nandini"; p14.age = 23; p14.gender = "Female"; p14.bloodGroup = "B+"; p14.idCard = i14;
        p14.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i15 = new GovernmentIdentification();
        i15.cardId = 9015; i15.cardType = "PAN"; i15.issueDate = "27-Feb-2019"; i15.issuingAuthority = "ITDept"; i15.isActive = true;
        Person p15 = new Person();
        p15.name = "Omkar"; p15.age = 26; p15.gender = "Male"; p15.bloodGroup = "AB+"; p15.idCard = i15;
        p15.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i16 = new GovernmentIdentification();
        i16.cardId = 9016; i16.cardType = "DL"; i16.issueDate = "20-Dec-2020"; i16.issuingAuthority = "TN-RTO"; i16.isActive = true;
        Person p16 = new Person();
        p16.name = "Priya"; p16.age = 24; p16.gender = "Female"; p16.bloodGroup = "O-"; p16.idCard = i16;
        p16.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i17 = new GovernmentIdentification();
        i17.cardId = 9017; i17.cardType = "Aadhaar"; i17.issueDate = "01-Jul-2012"; i17.issuingAuthority = "UIDAI"; i17.isActive = true;
        Person p17 = new Person();
        p17.name = "Qasim"; p17.age = 37; p17.gender = "Male"; p17.bloodGroup = "A+"; p17.idCard = i17;
        p17.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i18 = new GovernmentIdentification();
        i18.cardId = 9018; i18.cardType = "Passport"; i18.issueDate = "15-May-2018"; i18.issuingAuthority = "RegionalOffice"; i18.isActive = true;
        Person p18 = new Person();
        p18.name = "Rashmi"; p18.age = 28; p18.gender = "Female"; p18.bloodGroup = "B-"; p18.idCard = i18;
        p18.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i19 = new GovernmentIdentification();
        i19.cardId = 9019; i19.cardType = "VoterID"; i19.issueDate = "10-Jan-2016"; i19.issuingAuthority = "ElectionComm"; i19.isActive = true;
        Person p19 = new Person();
        p19.name = "Suresh"; p19.age = 42; p19.gender = "Male"; p19.bloodGroup = "O+"; p19.idCard = i19;
        p19.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i20 = new GovernmentIdentification();
        i20.cardId = 9020; i20.cardType = "PAN"; i20.issueDate = "18-Sep-2015"; i20.issuingAuthority = "IncomeTax"; i20.isActive = false;
        Person p20 = new Person();
        p20.name = "Tanya"; p20.age = 30; p20.gender = "Female"; p20.bloodGroup = "A+"; p20.idCard = i20;
        p20.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i21 = new GovernmentIdentification();
        i21.cardId = 9021; i21.cardType = "Aadhaar"; i21.issueDate = "05-Mar-2017"; i21.issuingAuthority = "UIDAI"; i21.isActive = true;
        Person p21 = new Person();
        p21.name = "Uday"; p21.age = 19; p21.gender = "Male"; p21.bloodGroup = "B+"; p21.idCard = i21;
        p21.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i22 = new GovernmentIdentification();
        i22.cardId = 9022; i22.cardType = "DL"; i22.issueDate = "03-Nov-2021"; i22.issuingAuthority = "MH-RTO"; i22.isActive = true;
        Person p22 = new Person();
        p22.name = "Varsha"; p22.age = 20; p22.gender = "Female"; p22.bloodGroup = "O+"; p22.idCard = i22;
        p22.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i23 = new GovernmentIdentification();
        i23.cardId = 9023; i23.cardType = "Passport"; i23.issueDate = "29-Dec-2019"; i23.issuingAuthority = "Ministry"; i23.isActive = true;
        Person p23 = new Person();
        p23.name = "Waseem"; p23.age = 32; p23.gender = "Male"; p23.bloodGroup = "A-"; p23.idCard = i23;
        p23.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i24 = new GovernmentIdentification();
        i24.cardId = 9024; i24.cardType = "Aadhaar"; i24.issueDate = "17-Jul-2014"; i24.issuingAuthority = "UIDAI"; i24.isActive = true;
        Person p24 = new Person();
        p24.name = "Xenia"; p24.age = 26; p24.gender = "Female"; p24.bloodGroup = "B-"; p24.idCard = i24;
        p24.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i25 = new GovernmentIdentification();
        i25.cardId = 9025; i25.cardType = "VoterID"; i25.issueDate = "12-Feb-2011"; i25.issuingAuthority = "ElectionComm"; i25.isActive = true;
        Person p25 = new Person();
        p25.name = "Yash"; p25.age = 34; p25.gender = "Male"; p25.bloodGroup = "O-"; p25.idCard = i25;
        p25.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i26 = new GovernmentIdentification();
        i26.cardId = 9026; i26.cardType = "PAN"; i26.issueDate = "01-Jan-2020"; i26.issuingAuthority = "IncomeTax"; i26.isActive = true;
        Person p26 = new Person();
        p26.name = "Zoya"; p26.age = 23; p26.gender = "Female"; p26.bloodGroup = "AB+"; p26.idCard = i26;
        p26.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i27 = new GovernmentIdentification();
        i27.cardId = 9027; i27.cardType = "DL"; i27.issueDate = "19-Apr-2018"; i27.issuingAuthority = "KA-RTO"; i27.isActive = true;
        Person p27 = new Person();
        p27.name = "Arjun"; p27.age = 29; p27.gender = "Male"; p27.bloodGroup = "B+"; p27.idCard = i27;
        p27.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i28 = new GovernmentIdentification();
        i28.cardId = 9028; i28.cardType = "Aadhaar"; i28.issueDate = "07-Aug-2015"; i28.issuingAuthority = "UIDAI"; i28.isActive = true;
        Person p28 = new Person();
        p28.name = "Siri"; p28.age = 21; p28.gender = "Female"; p28.bloodGroup = "O+"; p28.idCard = i28;
        p28.getPersonDetails(); System.out.println("----------------");

        GovernmentIdentification i29 = new GovernmentIdentification();
        i29.cardId = 9029; i29.cardType = "Passport"; i29.issueDate = "21-Oct-2022"; i29.issuingAuthority = "PassportSeva"; i29.isActive = true;
        Person p29 = new Person();
        p29.name = "Rahul"; p29.age = 38; p29.gender = "Male"; p29.bloodGroup = "A+"; p29.idCard = i29;
        p29.getPersonDetails(); System.out.println("----------------");
    }
}