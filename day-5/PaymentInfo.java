class PaymentInfo{
	static int myBalance = 10000;
    static int friendBalance = 2000;
	
public static void main(String[] args){

int debitAmount = 5000;
myBalance = myBalance-debitAmount;
friendBalance=friendBalance+debitAmount;

System.out.println("My Balance : " + myBalance);
System.out.println("Friend Balance : " + friendBalance);
}
}