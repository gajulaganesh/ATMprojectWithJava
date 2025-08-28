package atmMachine;

import java.util.Scanner;

public class PinGeneration {
	Scanner sc=new Scanner(System.in);
	static final long accNum = 112233445566l;
	private int pin;

	public int getPin() {
		return this.pin;
	}

	public void setPin(int pinNo) {
		this.pin = pinNo;
	}
	public  void setPinNumber(long accountNumber,long mbNo) {
		if(Long.valueOf(accountNumber).equals(PinGeneration.accNum) &&Long.valueOf(mbNo).equals(OTPgeneration.mobilenumber)) {
			int otp=OTPgeneration.otp(mbNo);
			System.out.println("OTP is :"+otp);
			System.out.println("Enter the otp");
			int otp1=sc.nextInt();
			if(otp==otp1) {
				System.out.println("Enter pin Number");
				int pin=sc.nextInt();
				if(String.valueOf(pin).length()==4) {
					setPin(pin);
					System.out.println("Pin generated successfully your pin is :"+getPin());
				}
				else {
					System.out.println("Enter 4 digit pin");
				}
			}
		}
		else {
			System.out.println("Wrong mobile number or mobile number");
		}
	}
}
