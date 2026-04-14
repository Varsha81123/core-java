class MortuaryThreeExecutor {
    public static void main(String[] args) {

        DeadBody body = new DeadBody();
        body.bodyId = 103;
        body.name = "Suresh";
        body.causeOfDeath = "Illness";

        Mortuary mortuary = new Mortuary(3, "General Hospital", "Chennai", body);

        mortuary.getMortuaryDetails();
    }
}