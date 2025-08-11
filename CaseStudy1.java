package midterm;

import java.util.Scanner;

public class SalaryQualifier {
    public static void qualify() { System.out.println("You qualify for the credit card."); }
    public static void noQualify() { System.out.println("You do not qualify."); }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter annual salary: ");
        double salary = in.nextDouble();
        System.out.print("Enter credit rating (1-10): ");
        int rating = in.nextInt();

        if (salary >= 20000 && rating >= 7) qualify(); else noQualify();
        in.close();
    }
}
