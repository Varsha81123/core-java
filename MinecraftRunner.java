class Minecraft{
 public static void logIn(String email,String password){
  System.out.println("Logged in to Minecraft using email");
 }

 public static void logIn(long phoneNumber,String password){
  System.out.println("Logged in to Minecraft using phone number");
 }
}

class MinecraftRunner{
 public static void main(String[] args){
  Minecraft.logIn("varsha.minecraft@gmail.com","BlockWorld55");
  Minecraft.logIn(9012345605L,"CraftGame88");
 }
}