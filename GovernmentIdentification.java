class GovernmentIdentification {
    int cardId;
    String cardType; 
    String issueDate;
    String issuingAuthority;
    boolean isActive;

    public void getCardDetails() {
        System.out.println("Card ID: " + cardId);
        System.out.println("Type: " + cardType);
        System.out.println("Issued On: " + issueDate);
        System.out.println("Authority: " + issuingAuthority);
        System.out.println("Status Active: " + isActive);
    }
}