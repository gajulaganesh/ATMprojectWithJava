package atmMachine;

public class ImplementationToATM implements ATMmachine{
	long totalAmount=30000l;
 @Override
public void withdraw(double amount) {
	 String action="DEBITED";
  	if(amount<=totalAmount && amount%100==0) {
  		totalAmount-=amount;
  		displayBalanceStatus(action, amount);
  	}
  	else {
  		System.err.println("Insufficient funds");
  	}
}
 @Override
	public void deposite(double amount) {
	 String action="CREDITED";
       if(amount<=50000 && amount%100==0) {
    	   totalAmount+=amount;
    	   displayBalanceStatus(action, amount);
       }
       else {
    	   System.out.println("Enter the amount multiples of 100 and the deposit limit is 50000");
       }
	}
 @Override
	public void balanceEnquiry() {
		System.out.println("Total Balance is "+totalAmount);
		
	}
 public void displayBalanceStatus(String action,double amount) {
	 System.out.println("Account "+PinGeneration.accNum+" "+action+" with "+amount+"on "+ DateAndTime.sysDateTime()+
			 "Remaining Balance is "+totalAmount);
 }
}
