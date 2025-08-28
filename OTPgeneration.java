package atmMachine;

import java.util.Random;
import java.util.Scanner;

public class OTPgeneration {
	static final long mobilenumber = 7673519090l;

	public static int otp(long inputMobileNumber) {
		if (inputMobileNumber == mobilenumber) {
			Random r = new Random();
			return r.nextInt(90000) + 10000;
		} else {
			System.out.println("Invalid mobilenumber");
			return -1;

		}
	}
}
