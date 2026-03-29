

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
        int years = scanner.nextInt();

        scanner.nextLine();

        //Doing the math...
        double r = ( (double) annualInterestRate / (double) PERCENT) / (double) MONTHS_IN_YEAR;
        int n = years * 12;
        double result = principal * ((r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1));

        //Currency conversion
        NumberFormat currency = NumberFormat.getCurrencyInstance(); //NumberFormat is an abstract class, so you cannot create an instance of it directly. Instead, you can use one of its static factory methods, such as getCurrencyInstance(), to get an instance of a concrete subclass that is configured to format numbers in a specific way.
        String monthlyPayment = currency.format(result);

        //Display monthly payment
        System.out.println("Monthly Payment: " + monthlyPayment);

  

    }
}
