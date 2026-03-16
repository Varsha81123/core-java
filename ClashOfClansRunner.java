class ClashOfClans{
 public static void logIn(String email,String password){
  System.out.println("Logged in to ClashOfClans using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to ClashOfClans using phone number");
 }
}

class ClashOfClansRunner{
 public static void main(String[] args){
  ClashOfClans.logIn("varsha.coc@gmail.com","VillageBuild66");
  ClashOfClans.logIn(9012345604L,"ClanWar33");
 }
}