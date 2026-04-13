package com.pluralsight;
import java.util.*;
public class PayrollCalculator {
    static Scanner myScanner = new Scanner(System.in);
    static void main(){
        String name = stringScanner("What is your name: ");
        double hoursWorked = doubleScanner("How many hours did you worked: ");
        double payRate = doubleScanner("What is your pay rate: ");
        System.out.println(name+"'s gross pay is: "+ hoursWorked*payRate);
    }
    public static String stringScanner(String prompt){
        System.out.println(prompt);
        return myScanner.nextLine();
    }
    public static double doubleScanner(String prompt){
        System.out.println(prompt);
        return myScanner.nextDouble();
    }
}
