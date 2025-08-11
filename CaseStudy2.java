package midterm;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SalesReport {
    private static final Scanner CONSOLE = new Scanner(System.in);

    public static String getFileName() {
        System.out.print("Enter filename: ");
        return CONSOLE.nextLine().trim();
    }

    public static double getTotalSales(String filename) throws FileNotFoundException {
        Scanner fin = new Scanner(new File(filename));
        double total = 0.0;
        for (int i = 0; i < 30; i++) {
            if (!fin.hasNextDouble()) {
                fin.close();
                throw new IllegalStateException("File must contain 30 double values (one per line).");
            }
            total += fin.nextDouble();
        }
        fin.close();
        return total;
    }

    public static void displayResults(double total, double average) {
        System.out.printf("Total sales = %.2f%n", total);
        System.out.printf("Average sales = %.2f%n", average);
    }

    public static void main(String[] args) {
        try {
            String filename = getFileName();
            double total = getTotalSales(filename);
            displayResults(total, total / 30.0);
        } catch (FileNotFoundException e) {
            System.out.println("File not found. Check the filename and try again.");
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}

