class MortuaryTwoExecutor {
    public static void main(String[] args) {

        Mortuary mortuary = new Mortuary();
        mortuary.mortuaryId = 2;
        mortuary.hospitalName = "District Hospital";
        mortuary.location = "Mysuru";

        DeadBody body = new DeadBody();
        body.bodyId = 102;
        body.name = "Ravi";
        body.causeOfDeath = "Natural Causes";

        boolean created = mortuary.createDeadBody(body);
        System.out.println(created);

        mortuary.getMortuaryDetails();
    }
}