

import java.text.NumberFormat;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        //Mortgage Calculator
    
        final byte MONTHS_IN_YEAR = 12;
        final byte PERCENT = 100;

        Scanner scanner = new Scanner(System.in);

        //Get Principal var from user
        System.out.print("Principal: ");
        int principal = scanner.nextInt();

        //Get Annual Interest Rate
        System.out.print("Annual Interest Rate: ");
        float annualInterestRate = scanner.nextFloat();

        //Get the mortgage period in years
        System.out.print("Period in Years: ");
        byte years = scanner.nextByte();

        scanner.nextLine();

        //Doing the math...
        float monthlyInterest = ( (float) annualInterestRate / (float) PERCENT) / (float) MONTHS_IN_YEAR;
        int numberOfPayments = years * MONTHS_IN_YEAR;
        double mortgage = principal * ((monthlyInterest * Math.pow(1 + monthlyInterest, numberOfPayments)) / (Math.pow(1 + monthlyInterest, numberOfPayments) - 1));

        //Currency conversion
        String mortgageFormatted = NumberFormat.getCurrencyInstance().format(mortgage);

        //Display monthly payment
        System.out.println("Monthly Payment: " + mortgageFormatted);

  

    }
}
