class MortuaryOneExecutor {
    public static void main(String[] args) {

        Mortuary mortuary = new Mortuary();
        mortuary.mortuaryId = 1;
        mortuary.hospitalName = "City Hospital";
        mortuary.location = "Bengaluru";

        DeadBody body = new DeadBody();
        body.bodyId = 101;
        body.name = "Unknown";
        body.causeOfDeath = "Accident";

        mortuary.deadBody = body;

        mortuary.getMortuaryDetails();
    }
}