class IPL{
public static void main(String[] args)
{
	
	String rcb="Royal Challengers Bengaluru";
	String csk="Chennai Super Kings";
	String dc="Delhi Capitals";
	String gt="Gujarat Titans";
	String kkr="Kolkata Knight Riders";
	String lsg="Lucknow Super Giants";
	String mi="Mumbai Indians";
	String pk="Punjab Kings";
	String rr="Rajasthan Royals";
	String srh="Sunrisers Hyderabad";
	
String teamNames[]={rcb,csk,dc,gt,kkr,lsg,mi,pk,rr,srh};
 
 System.out.println("The IPL Teams are:\n");
 for(String teamName:teamNames)
 {
	 System.out.println(teamName);
 }
 
 /*System.out.println(
 teamNames[0]+"\n"+
 teamNames[1]+"\n"+
 teamNames[2]+"\n"+
 teamNames[3]+"\n"+
 teamNames[4]+"\n"+
 teamNames[5]+"\n"+
 teamNames[6]+"\n"+
 teamNames[7]+"\n"+
 teamNames[8]+"\n"+
 teamNames[9]+"\n");*/
}
}