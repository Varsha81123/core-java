class Person {
    String name;
    int age;
    String gender;
    String bloodGroup;
    GovernmentIdentification idCard;

    public void getPersonDetails() {
        System.out.println("Person Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Blood Group: " + bloodGroup);
        idCard.getCardDetails();
    }
}