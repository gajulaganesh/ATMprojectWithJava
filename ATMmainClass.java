package atmMachine;

import java.util.Scanner;

public class ATMmainClass {
	static {
		System.out.println("-------------Welcome to ATM----------");
	}

	public static void main(String[] args) throws InterruptedException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your ATM card");
		Thread.sleep(3000);
		System.out.println("Card is being Processed");
		Thread.sleep(3000);
		System.out.println("Generate Your Pin number");
		System.out.println("Enter your Account number");
		long accNum = sc.nextLong();
		System.out.println("Enter your mobileno");
		long mbno = sc.nextLong();
		PinGeneration pg = new PinGeneration();
		pg.setPinNumber(accNum, mbno);
		System.out.println("-----ATM SERVICES-----");
		System.out.println("1.withdraw");
		System.out.println("2.Deposit");
		System.out.println("3.Balance Enquiry");
		System.out.println("4.ATM Loans");
		ImplementationToATM ita = new ImplementationToATM();
		System.out.println("Select the option");
		int choice = sc.nextInt();
		switch (choice) {
		case 1:
			System.out.println("Enter the amount to withdraw");
			double wamount = sc.nextDouble();
			ita.withdraw(wamount);
			break;
		case 2:
			System.out.println("Enter the amount to deposit");
			double damount = sc.nextDouble();
			ita.deposite(damount);
			break;
		case 3:
			System.out.println("Your total Balance is ");
			ita.balanceEnquiry();
			break;
		case 4:
			System.out.println("Welcome to ATM Loans");
			System.out.println("1.Student Loan");
			System.out.println("2.GF Loan");
			ATMloanScheme alc = new ATMloanScheme();
			System.out.println("Select the option");
			int option = sc.nextInt();
			switch (option) {
			case 1:
				System.out.println("Enter your PanCardNumber");
				String panCardNum = sc.next();
				System.out.println("Enter your StudentId");
				int stdid = sc.nextInt();
				ATMloanScheme.studentLoan(panCardNum, stdid);
				break;
			case 2:
				System.out.println("Enter Your Number");
				long mobileno = sc.nextLong();
				System.out.println("Enter your GF number");
				long gfmobileno = sc.nextLong();
				ATMloanScheme.gfLoan(gfmobileno, gfmobileno);
			default:
				System.out.println("Invalid Loan Option");
			}
			break;
		default:
			System.out.println("Invalid Option Selected");

		}
		System.out.println("Thank you for Visiting");
	}
}
