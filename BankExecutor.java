class BankExecutor{
public static void main(String[] args){

Bank bank=new Bank();
bank.bankID=1;
bank.bankName="SBI";
bank.bankLocation="Bangalore";
bank.ifscCode="SBIN0001";

AccountHolder acc=new AccountHolder();
bank.accountHolder=acc;
acc.accountID=1;
acc.name="Ravi";
acc.accountType="Savings";
acc.balance=50000;
acc.branch="MG Road";
bank.getBankDetails();

Bank bank1=new Bank();
bank1.bankID=2;
bank1.bankName="HDFC";
bank1.bankLocation="Bangalore";
bank1.ifscCode="HDFC0002";

AccountHolder acc1=new AccountHolder();
bank1.accountHolder=acc1;
acc1.accountID=2;
acc1.name="Priya";
acc1.accountType="Current";
acc1.balance=75000;
acc1.branch="Indiranagar";
bank1.getBankDetails();

Bank bank2=new Bank();
bank2.bankID=3;
bank2.bankName="ICICI";
bank2.bankLocation="Bangalore";
bank2.ifscCode="ICIC0003";

AccountHolder acc2=new AccountHolder();
bank2.accountHolder=acc2;
acc2.accountID=3;
acc2.name="Kiran";
acc2.accountType="Savings";
acc2.balance=60000;
acc2.branch="BTM";
bank2.getBankDetails();

Bank bank3=new Bank();
bank3.bankID=4;
bank3.bankName="Axis";
bank3.bankLocation="Bangalore";
bank3.ifscCode="AXIS0004";

AccountHolder acc3=new AccountHolder();
bank3.accountHolder=acc3;
acc3.accountID=4;
acc3.name="Sneha";
acc3.accountType="Current";
acc3.balance=82000;
acc3.branch="Whitefield";
bank3.getBankDetails();

Bank bank4=new Bank();
bank4.bankID=5;
bank4.bankName="Canara";
bank4.bankLocation="Bangalore";
bank4.ifscCode="CNRB0005";

AccountHolder acc4=new AccountHolder();
bank4.accountHolder=acc4;
acc4.accountID=5;
acc4.name="Arjun";
acc4.accountType="Savings";
acc4.balance=54000;
acc4.branch="Yelahanka";
bank4.getBankDetails();

Bank bank5=new Bank();
bank5.bankID=6;
bank5.bankName="SBI";
bank5.bankLocation="Bangalore";
bank5.ifscCode="SBIN0006";

AccountHolder acc5=new AccountHolder();
bank5.accountHolder=acc5;
acc5.accountID=6;
acc5.name="Rahul";
acc5.accountType="Savings";
acc5.balance=52000;
acc5.branch="Rajajinagar";
bank5.getBankDetails();

Bank bank6=new Bank();
bank6.bankID=7;
bank6.bankName="HDFC";
bank6.bankLocation="Bangalore";
bank6.ifscCode="HDFC0007";

AccountHolder acc6=new AccountHolder();
bank6.accountHolder=acc6;
acc6.accountID=7;
acc6.name="Anita";
acc6.accountType="Current";
acc6.balance=88000;
acc6.branch="Jayanagar";
bank6.getBankDetails();

Bank bank7=new Bank();
bank7.bankID=8;
bank7.bankName="ICICI";
bank7.bankLocation="Bangalore";
bank7.ifscCode="ICIC0008";

AccountHolder acc7=new AccountHolder();
bank7.accountHolder=acc7;
acc7.accountID=8;
acc7.name="Vikram";
acc7.accountType="Savings";
acc7.balance=61000;
acc7.branch="BTM";
bank7.getBankDetails();

Bank bank8=new Bank();
bank8.bankID=9;
bank8.bankName="Axis";
bank8.bankLocation="Bangalore";
bank8.ifscCode="AXIS0009";

AccountHolder acc8=new AccountHolder();
bank8.accountHolder=acc8;
acc8.accountID=9;
acc8.name="Meena";
acc8.accountType="Current";
acc8.balance=79000;
acc8.branch="Whitefield";
bank8.getBankDetails();

Bank bank9=new Bank();
bank9.bankID=10;
bank9.bankName="Canara";
bank9.bankLocation="Bangalore";
bank9.ifscCode="CNRB0010";

AccountHolder acc9=new AccountHolder();
bank9.accountHolder=acc9;
acc9.accountID=10;
acc9.name="Suresh";
acc9.accountType="Savings";
acc9.balance=56000;
acc9.branch="Yelahanka";
bank9.getBankDetails();

Bank bank10=new Bank();
bank10.bankID=11;
bank10.bankName="SBI";
bank10.bankLocation="Bangalore";
bank10.ifscCode="SBIN0011";

AccountHolder acc10=new AccountHolder();
bank10.accountHolder=acc10;
acc10.accountID=11;
acc10.name="Divya";
acc10.accountType="Current";
acc10.balance=90000;
acc10.branch="Indiranagar";
bank10.getBankDetails();

Bank bank11=new Bank();
bank11.bankID=12;
bank11.bankName="HDFC";
bank11.bankLocation="Bangalore";
bank11.ifscCode="HDFC0012";

AccountHolder acc11=new AccountHolder();
bank11.accountHolder=acc11;
acc11.accountID=12;
acc11.name="Karthik";
acc11.accountType="Savings";
acc11.balance=64000;
acc11.branch="Marathahalli";
bank11.getBankDetails();

Bank bank12=new Bank();
bank12.bankID=13;
bank12.bankName="ICICI";
bank12.bankLocation="Bangalore";
bank12.ifscCode="ICIC0013";

AccountHolder acc12=new AccountHolder();
bank12.accountHolder=acc12;
acc12.accountID=13;
acc12.name="Pooja";
acc12.accountType="Current";
acc12.balance=87000;
acc12.branch="Hebbal";
bank12.getBankDetails();

Bank bank13=new Bank();
bank13.bankID=14;
bank13.bankName="Axis";
bank13.bankLocation="Bangalore";
bank13.ifscCode="AXIS0014";

AccountHolder acc13=new AccountHolder();
bank13.accountHolder=acc13;
acc13.accountID=14;
acc13.name="Ramesh";
acc13.accountType="Savings";
acc13.balance=58000;
acc13.branch="KR Puram";
bank13.getBankDetails();

Bank bank14=new Bank();
bank14.bankID=15;
bank14.bankName="Canara";
bank14.bankLocation="Bangalore";
bank14.ifscCode="CNRB0015";

AccountHolder acc14=new AccountHolder();
bank14.accountHolder=acc14;
acc14.accountID=15;
acc14.name="Lakshmi";
acc14.accountType="Current";
acc14.balance=91000;
acc14.branch="Banashankari";
bank14.getBankDetails();

Bank bank15=new Bank();
bank15.bankID=16;
bank15.bankName="SBI";
bank15.bankLocation="Bangalore";
bank15.ifscCode="SBIN0016";

AccountHolder acc15=new AccountHolder();
bank15.accountHolder=acc15;
acc15.accountID=16;
acc15.name="Harish";
acc15.accountType="Savings";
acc15.balance=60000;
acc15.branch="Electronic City";
bank15.getBankDetails();

Bank bank16=new Bank();
bank16.bankID=17;
bank16.bankName="HDFC";
bank16.bankLocation="Bangalore";
bank16.ifscCode="HDFC0017";

AccountHolder acc16=new AccountHolder();
bank16.accountHolder=acc16;
acc16.accountID=17;
acc16.name="Neha";
acc16.accountType="Current";
acc16.balance=88000;
acc16.branch="Malleshwaram";
bank16.getBankDetails();

Bank bank17=new Bank();
bank17.bankID=18;
bank17.bankName="ICICI";
bank17.bankLocation="Bangalore";
bank17.ifscCode="ICIC0018";

AccountHolder acc17=new AccountHolder();
bank17.accountHolder=acc17;
acc17.accountID=18;
acc17.name="Arvind";
acc17.accountType="Savings";
acc17.balance=62000;
acc17.branch="Basavanagudi";
bank17.getBankDetails();

Bank bank18=new Bank();
bank18.bankID=19;
bank18.bankName="Axis";
bank18.bankLocation="Bangalore";
bank18.ifscCode="AXIS0019";

AccountHolder acc18=new AccountHolder();
bank18.accountHolder=acc18;
acc18.accountID=19;
acc18.name="Kavya";
acc18.accountType="Current";
acc18.balance=93000;
acc18.branch="Ulsoor";
bank18.getBankDetails();

Bank bank19=new Bank();
bank19.bankID=20;
bank19.bankName="Canara";
bank19.bankLocation="Bangalore";
bank19.ifscCode="CNRB0020";

AccountHolder acc19=new AccountHolder();
bank19.accountHolder=acc19;
acc19.accountID=20;
acc19.name="Manoj";
acc19.accountType="Savings";
acc19.balance=57000;
acc19.branch="Domlur";
bank19.getBankDetails();

Bank bank20=new Bank();
bank20.bankID=21;
bank20.bankName="SBI";
bank20.bankLocation="Bangalore";
bank20.ifscCode="SBIN0021";

AccountHolder acc20=new AccountHolder();
bank20.accountHolder=acc20;
acc20.accountID=21;
acc20.name="Asha";
acc20.accountType="Current";
acc20.balance=95000;
acc20.branch="Kengeri";
bank20.getBankDetails();

Bank bank21=new Bank();
bank21.bankID=22;
bank21.bankName="HDFC";
bank21.bankLocation="Bangalore";
bank21.ifscCode="HDFC0022";

AccountHolder acc21=new AccountHolder();
bank21.accountHolder=acc21;
acc21.accountID=22;
acc21.name="Rohit";
acc21.accountType="Savings";
acc21.balance=61000;
acc21.branch="Peenya";
bank21.getBankDetails();

Bank bank22=new Bank();
bank22.bankID=23;
bank22.bankName="ICICI";
bank22.bankLocation="Bangalore";
bank22.ifscCode="ICIC0023";

AccountHolder acc22=new AccountHolder();
bank22.accountHolder=acc22;
acc22.accountID=23;
acc22.name="Deepa";
acc22.accountType="Current";
acc22.balance=89000;
acc22.branch="Yeshwanthpur";
bank22.getBankDetails();

Bank bank23=new Bank();
bank23.bankID=24;
bank23.bankName="Axis";
bank23.bankLocation="Bangalore";
bank23.ifscCode="AXIS0024";

AccountHolder acc23=new AccountHolder();
bank23.accountHolder=acc23;
acc23.accountID=24;
acc23.name="Sanjay";
acc23.accountType="Savings";
acc23.balance=63000;
acc23.branch="Hosur Road";
bank23.getBankDetails();

Bank bank24=new Bank();
bank24.bankID=25;
bank24.bankName="Canara";
bank24.bankLocation="Bangalore";
bank24.ifscCode="CNRB0025";

AccountHolder acc24=new AccountHolder();
bank24.accountHolder=acc24;
acc24.accountID=25;
acc24.name="Megha";
acc24.accountType="Current";
acc24.balance=92000;
acc24.branch="RR Nagar";
bank24.getBankDetails();

Bank bank25=new Bank();
bank25.bankID=26;
bank25.bankName="SBI";
bank25.bankLocation="Bangalore";
bank25.ifscCode="SBIN0026";

AccountHolder acc25=new AccountHolder();
bank25.accountHolder=acc25;
acc25.accountID=26;
acc25.name="Vivek";
acc25.accountType="Savings";
acc25.balance=59000;
acc25.branch="BTM 2nd Stage";
bank25.getBankDetails();

Bank bank26=new Bank();
bank26.bankID=27;
bank26.bankName="HDFC";
bank26.bankLocation="Bangalore";
bank26.ifscCode="HDFC0027";

AccountHolder acc26=new AccountHolder();
bank26.accountHolder=acc26;
acc26.accountID=27;
acc26.name="Shreya";
acc26.accountType="Current";
acc26.balance=94000;
acc26.branch="Sarjapur";
bank26.getBankDetails();

Bank bank27=new Bank();
bank27.bankID=28;
bank27.bankName="ICICI";
bank27.bankLocation="Bangalore";
bank27.ifscCode="ICIC0028";

AccountHolder acc27=new AccountHolder();
bank27.accountHolder=acc27;
acc27.accountID=28;
acc27.name="Nikhil";
acc27.accountType="Savings";
acc27.balance=65000;
acc27.branch="Bellandur";
bank27.getBankDetails();

Bank bank28=new Bank();
bank28.bankID=29;
bank28.bankName="Axis";
bank28.bankLocation="Bangalore";
bank28.ifscCode="AXIS0029";

AccountHolder acc28=new AccountHolder();
bank28.accountHolder=acc28;
acc28.accountID=29;
acc28.name="Pallavi";
acc28.accountType="Current";
acc28.balance=96000;
acc28.branch="Jalahalli";
bank28.getBankDetails();
}
}