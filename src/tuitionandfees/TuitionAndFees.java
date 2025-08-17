package tuitionandfees;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class TuitionAndFees {

    public static void main(String[] args) {
        
        //declaring constants
        final int Tuition = 38750;
        final int Over18 = 1215;
        final int LessThan12 = 1215;
        final int HealthService = 260;
        final int StudentService = 240;
        final int Technology6 = 160;
        final int TechnologyLessThan6 = 80;
        
        //input
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the Tuition and Fees Calculator:");
        System.out.println();
        System.out.println("How many credits are you taking this semester?");
        int Credit = input.nextInt();

        //instances
        if ((Credit >= 12) && (Credit <= 18)) {
            int TuitionPlusFees = (Tuition + HealthService + StudentService + Technology6);
            printFormattedTuition(TuitionPlusFees);
        } else if (Credit > 18) {
            int OverCredit = Credit - 18;
            int TuitionPlusFees = (Tuition + HealthService + StudentService + Technology6) + (OverCredit * Over18);
            printFormattedTuition(TuitionPlusFees);
        } else if ((Credit >= 9 && Credit <= 11)) {
            int TuitionPlusFees = (Credit * LessThan12) + (HealthService + StudentService + Technology6);
            printFormattedTuition(TuitionPlusFees);
        } else if ((Credit >= 6 && Credit < 9)) {
            int TuitionPlusFees = (Credit * LessThan12) + (StudentService + Technology6);
            printFormattedTuition(TuitionPlusFees);
        } else {
            int TuitionPlusFees = (Credit * 1215) + TechnologyLessThan6;
            printFormattedTuition(TuitionPlusFees);
        }
    }

    // Method to print formatted tuition and fees
    private static void printFormattedTuition(int tuitionPlusFees) {
        NumberFormat numberFormat = NumberFormat.getNumberInstance(Locale.US);
        String formattedTuition = numberFormat.format(tuitionPlusFees);
        System.out.println();
        System.out.printf("Your Tuition and Fees is: $%s%n", formattedTuition);
    }
}