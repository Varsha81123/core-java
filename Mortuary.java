class Mortuary {

    int mortuaryId;
    String hospitalName;
    String location;
    DeadBody deadBody;

    public void getMortuaryDetails() {
        System.out.println("getMortuaryDetails invoked");
        System.out.println("the mortuary id is: " + mortuaryId);
        System.out.println("the hospital name is: " + hospitalName);
        System.out.println("the location is: " + location);
        deadBody.getDeadBodyDetails();
        System.out.println("getMortuaryDetails ended");
    }

    Mortuary(int mortuaryId, String hospitalName, String location, DeadBody deadBody) {
        this.mortuaryId = mortuaryId;
        this.hospitalName = hospitalName;
        this.location = location;
        this.deadBody = deadBody;
    }

    Mortuary() {

    }

    public boolean createDeadBody(DeadBody deadBody) {
        this.deadBody = deadBody;
        return true;
    }
}