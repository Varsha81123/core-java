class Sample{

public static void main(){

System.out.println("Normal main");
}


public static void main(String[] args){

System.out.println("Main started");
Sample.main();
System.out.println("Main ended");
}
}