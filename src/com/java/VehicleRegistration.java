package com.java;

import java.util.Scanner;

class InvalidLicenseNumberException extends Exception {
	InvalidLicenseNumberException(String message) {
		super(message);

	}

}

class InvalidAgeForRegistratonException extends Exception {
	InvalidAgeForRegistratonException(String message) {
		super(message);

	}

}

class DrivingTestNotQualifiedException extends Exception {
	DrivingTestNotQualifiedException(String message) {
		super(message);

	}

}

class InsufficientAmountException extends Exception {
	InsufficientAmountException(String message) {
		super(message);

	}

}

public class VehicleRegistration {

	int CustomerAge;
	String LicenseNumber;
	boolean isDriverTestQualified;
	float Amount;

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {
			System.out.println("Enter Your Age:");
			String age =sc.nextLine();
			
			if(age=="") {
				throw new InvalidAgeForRegistratonException("Invalid Age");
				
			}
			int CustomerAge = Integer.parseInt(age);
			if (CustomerAge<18 ) {
				throw new InvalidAgeForRegistratonException("Invalid Age");
			}

		} catch (InvalidAgeForRegistratonException e) {
			System.out.println(e.getMessage());
			return;

		}

		try {
			System.out.println("Enter License Number:");
			String LicenseNumber = sc.next();
			if (LicenseNumber.length() < 8) {
				throw new InvalidLicenseNumberException("Enter Valid License Number");

			}
		} catch (InvalidLicenseNumberException e) {
			System.out.println(e.getMessage());
			return;

		}

		try {
			System.out.println("Did you Qualified the Test(true/false):");
			boolean isDriverTestQualified = sc.nextBoolean();

			if (isDriverTestQualified == false) {
				throw new DrivingTestNotQualifiedException("Driving Test Not Qualified");
			}

		} catch (DrivingTestNotQualifiedException e) {
			System.out.println(e.getMessage());
			return;
		}

		try {
			System.out.println("Enter Amount:");
			float Amount = sc.nextFloat();
			if (Amount < 1500) {
				throw new InsufficientAmountException("Insufficent Amount");
			}

		} catch (InsufficientAmountException e) {
			System.out.println(e.getMessage());
			return;
		}
		System.out.println("Registration Successful");

	}

}
