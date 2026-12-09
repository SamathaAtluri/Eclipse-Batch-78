
package com.ExceptionHandling;

import java.util.Scanner;

class InvalidPatientExecption extends Exception {
    InvalidPatientExecption(String message) {
        super(message);
    }
}

class InvalidReasonException extends Exception {
    InvalidReasonException(String message) {
        super(message);
    }
}

class InvalidAmountException extends Exception {
    InvalidAmountException(String message) {
        super(message);
    }
}

public class HospitalPortal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
        	System.out.println("Enter Patient ID:");
            String id = sc.nextLine();
            if (id.isEmpty()) {
                throw new InvalidPatientExecption("Patient ID Invalid");
            }
        }
        catch (InvalidPatientExecption e) {
            System.out.println(e.getMessage());
           
        }
        

        try {

            System.out.println("Enter Reason:");
            String r = sc.nextLine();
            if (r.isEmpty()) {
                throw new InvalidReasonException("Patient must enter the reason for appointment");
            }
        }
        catch (InvalidReasonException e) {
            System.out.println(e.getMessage());
        }

        

        try {
        	System.out.println("Enter Amount to pay:");
            double a = sc.nextDouble();
            if (a <= 0) {
                throw new InvalidAmountException("Enter Valid Amount to Pay");
            }
        }
        catch (InvalidAmountException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Hospital Portal Completed");

        sc.close();
    }
}
