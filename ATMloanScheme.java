package atmMachine;

public class ATMloanScheme {

	static final String panCardNum = "ABC1150Q";
	static final int StudentId = 1027;
	static final long gfNumber = 6787687678l;

	public static void studentLoan(String panCardNo, int studentId) {
		if (panCardNo.equals(panCardNo) && Integer.valueOf(studentId).equals(StudentId)) {
			System.out.println("You are eligible for the Student loan");
			System.out.println("1. 10000-repay in 30 days  or 10500 in 35 days or Legal Action against to college");
			System.out.println("2.15000 -if you repay optio 1 on time");
			System.out.println("Choose the option");
			PinGeneration pg = new PinGeneration();
			int option = pg.sc.nextInt();
			switch (option) {
			case 1:
				System.out.println("Approved");
				break;
			case 2:
				System.out.println("Wait for 3 months and re-apply");
				break;
			default:
				System.out.println("Invalid option");
			}
		} else {
			System.out.println("Wrong panCardNumber");
		}
	}

	public static void gfLoan(long gfmobileno, long yourmobilenumber) {
		PinGeneration pg = new PinGeneration();
		if (gfmobileno == gfNumber && OTPgeneration.mobilenumber == yourmobilenumber) {
			int otp = OTPgeneration.otp(gfmobileno);
			System.out.println("generated OTP is" + otp);
			System.out.println("Enter the otp");
			int newotp = pg.sc.nextInt();
			if (otp == newotp) {
				System.out.println("You are eligible for gf loan");
				System.out.println("1. 10000-repay in 30 days  or 10500 in 35 days or Legal Action will be taken");
				System.out.println("2.15000 -if you repay optio 1 on time");
				System.out.println("Choose the option");
				int option = pg.sc.nextInt();
				switch (option) {
				case 1:
					System.out.println("Approved");
					break;
				case 2:
					System.out.println("Wait for 3 months and re-apply");
					break;
				default:
					System.out.println("Invalid option");
				}
			} else {
				System.out.println("Wrong OTP");
			}
		} else {
			System.err.println("Wrong mobile number of yours or your girlfriend");
		}
	}
}
